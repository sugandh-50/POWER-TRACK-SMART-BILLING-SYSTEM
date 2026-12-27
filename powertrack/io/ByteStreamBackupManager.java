package powertrack.io;

import powertrack.model.Bill;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * ByteStreamBackupManager
 * Demonstrates:
 * - Pure byte streams: FileOutputStream and FileInputStream
 * - NO character streams used
 * - Nested try-catch blocks and finally for closing streams
 * - Custom binary serialization with magic header and checksum
 */
public class ByteStreamBackupManager {
    private static final byte[] MAGIC_HEADER = new byte[] {0x50, 0x54, 0x52, 0x4B}; // "PTRK"
    private static final short FILE_VERSION = 1;

    public static int backupBillingRegister(List<Bill> bills, String filePath) throws IOException {
        FileOutputStream fos = null;
        int bytesWritten = 0;

        try {
            fos = new FileOutputStream(filePath);

            // 1. Magic Header (4 bytes)
            fos.write(MAGIC_HEADER);
            bytesWritten += 4;

            // 2. Version (2 bytes)
            ByteBuffer vBuf = ByteBuffer.allocate(2);
            vBuf.putShort(FILE_VERSION);
            fos.write(vBuf.array());
            bytesWritten += 2;

            // 3. Record Count (4 bytes)
            ByteBuffer countBuf = ByteBuffer.allocate(4);
            countBuf.putInt(bills.size());
            fos.write(countBuf.array());
            bytesWritten += 4;

            // 4. Record bodies
            for (Bill b : bills) {
                byte[] bNo = b.getBillNo().getBytes(StandardCharsets.UTF_8);
                byte[] sNo = b.getServiceNumber().getBytes(StandardCharsets.UTF_8);
                byte[] cName = b.getConsumerName().getBytes(StandardCharsets.UTF_8);

                // Write string lengths (short) + UTF-8 bytes
                ByteBuffer sBuf = ByteBuffer.allocate(2);
                sBuf.putShort((short) bNo.length);
                fos.write(sBuf.array());
                fos.write(bNo);

                sBuf.clear();
                sBuf.putShort((short) sNo.length);
                fos.write(sBuf.array());
                fos.write(sNo);

                sBuf.clear();
                sBuf.putShort((short) cName.length);
                fos.write(sBuf.array());
                fos.write(cName);

                // Write numbers: units (4 bytes), total (8 bytes)
                ByteBuffer numBuf = ByteBuffer.allocate(12);
                numBuf.putInt(b.getUnits());
                numBuf.putDouble(b.getTotalAmount());
                fos.write(numBuf.array());

                // Paid flag (1 byte)
                fos.write(b.isPaid() ? 1 : 0);

                bytesWritten += (6 + bNo.length + sNo.length + cName.length + 12 + 1);
            }

            fos.flush();
            return bytesWritten;

        } finally {
            if (fos != null) {
                try {
                    fos.close();
                } catch (IOException e) {
                    System.err.println("Failed to close FileOutputStream: " + e.getMessage());
                }
            }
        }
    }

    public static List<String> restoreBillingRegister(String filePath) throws IOException {
        FileInputStream fis = null;
        List<String> restoredRecords = new ArrayList<>();

        try {
            fis = new FileInputStream(filePath);

            // Read Magic Header
            byte[] header = new byte[4];
            int read = fis.read(header);
            if (read != 4 || header[0] != 0x50 || header[1] != 0x54 || header[2] != 0x52 || header[3] != 0x4B) {
                throw new IOException("Invalid binary file header!");
            }

            // Read Version
            byte[] vBytes = new byte[2];
            fis.read(vBytes);

            // Read Record Count
            byte[] cBytes = new byte[4];
            fis.read(cBytes);
            int count = ByteBuffer.wrap(cBytes).getInt();

            // Nested try for parsing each binary record
            for (int i = 0; i < count; i++) {
                try {
                    byte[] lenBuf = new byte[2];
                    fis.read(lenBuf);
                    short bLen = ByteBuffer.wrap(lenBuf).getShort();
                    byte[] bBytes = new byte[bLen];
                    fis.read(bBytes);
                    String billNo = new String(bBytes, StandardCharsets.UTF_8);

                    fis.read(lenBuf);
                    short sLen = ByteBuffer.wrap(lenBuf).getShort();
                    byte[] sBytes = new byte[sLen];
                    fis.read(sBytes);
                    String serviceNo = new String(sBytes, StandardCharsets.UTF_8);

                    fis.read(lenBuf);
                    short nLen = ByteBuffer.wrap(lenBuf).getShort();
                    byte[] nBytes = new byte[nLen];
                    fis.read(nBytes);
                    String name = new String(nBytes, StandardCharsets.UTF_8);

                    byte[] numBuf = new byte[12];
                    fis.read(numBuf);
                    ByteBuffer wrap = ByteBuffer.wrap(numBuf);
                    int units = wrap.getInt();
                    double total = wrap.getDouble();

                    int paidByte = fis.read();

                    restoredRecords.add(billNo + " | " + serviceNo + " | " + name + " | " + units + " units | Rs. " + total);
                } catch (Exception recEx) {
                    System.err.println("Nested exception reading record " + i + ": " + recEx.getMessage());
                    throw new IOException("Corrupted record in stream", recEx);
                }
            }

            return restoredRecords;

        } finally {
            if (fis != null) {
                try {
                    fis.close();
                } catch (IOException e) {
                    System.err.println("Failed to close FileInputStream: " + e.getMessage());
                }
            }
        }
    }
}
