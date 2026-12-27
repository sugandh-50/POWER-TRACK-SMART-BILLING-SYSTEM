# PowerTrack: The Smart Electricity Billing and Consumption Watch System
Apex Nagar Section Office - Electricity Distribution Company

## Project Structure
- `powertrack/model/`: Consumer, DomesticConsumer, CommercialConsumer, IndustrialConsumer (final), AgriculturalConsumer, Bill
- `powertrack/service/`: BillGenerator (interface)
- `powertrack/dao/`: ConsumerDAO (JDBC with SQLite)
- `powertrack/threads/`: BillingSharedState, BatchReadingThread, BillPrinterTask
- `powertrack/io/`: ByteStreamBackupManager (FileOutputStream & FileInputStream)
- `powertrack/exception/`: PowerTrackException, InvalidReadingException, ConsumerNotFoundException, LoadExceededException
- `powertrack/test/`: UncaughtExceptionDemo
- `powertrack/Main.java`: Main application entry point

## How to Compile and Run
1. Ensure Java JDK 11+ and SQLite JDBC driver (sqlite-jdbc.jar) are available.
2. Compile all packages:
   ```bash
   javac -cp ".:sqlite-jdbc.jar" powertrack/**/*.java powertrack/*.java
   ```
3. Run the application:
   ```bash
   java -cp ".:sqlite-jdbc.jar" powertrack.Main
   ```
4. Run the uncaught exception demonstration:
   ```bash
   java powertrack.test.UncaughtExceptionDemo
   ```
