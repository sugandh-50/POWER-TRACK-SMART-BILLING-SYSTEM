package powertrack.dao;

import powertrack.model.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * ConsumerDAO: JDBC with SQLite
 * Demonstrates:
 * - PreparedStatement for SQL injection prevention
 * - CRUD operations: Insert, Select, Update, Delete
 * - Closing ResultSet, PreparedStatement, Connection in finally block
 */
public class ConsumerDAO {
    private static final String DB_URL = "jdbc:sqlite:electricity.db";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    public static void initializeDatabase() {
        Connection conn = null;
        Statement stmt = null;
        try {
            conn = getConnection();
            stmt = conn.createStatement();

            // Create consumers table
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS consumers (" +
                "service_no TEXT PRIMARY KEY, " +
                "name TEXT NOT NULL, " +
                "address TEXT NOT NULL, " +
                "category TEXT NOT NULL, " +
                "sanctioned_load REAL NOT NULL, " +
                "extra_param TEXT" +
                ")");

            // Create readings table
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS readings (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "service_no TEXT NOT NULL, " +
                "month TEXT NOT NULL, " +
                "previous_reading INTEGER NOT NULL, " +
                "current_reading INTEGER NOT NULL, " +
                "units INTEGER NOT NULL, " +
                "status TEXT" +
                ")");

            // Create bills table
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS bills (" +
                "bill_no TEXT PRIMARY KEY, " +
                "service_no TEXT NOT NULL, " +
                "month TEXT NOT NULL, " +
                "units INTEGER NOT NULL, " +
                "energy_charge REAL NOT NULL, " +
                "fixed_charge REAL NOT NULL, " +
                "duty REAL NOT NULL, " +
                "total_amount REAL NOT NULL, " +
                "due_date TEXT NOT NULL, " +
                "paid INTEGER NOT NULL" +
                ")");

        } catch (SQLException e) {
            System.err.println("Database initialization error: " + e.getMessage());
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }

    public boolean insertConsumer(Consumer consumer) throws SQLException {
        String sql = "INSERT INTO consumers (service_no, name, address, category, sanctioned_load, extra_param) VALUES (?, ?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, consumer.getServiceNumber());
            pstmt.setString(2, consumer.getName());
            pstmt.setString(3, consumer.getAddress());
            pstmt.setString(4, consumer.getCategory());
            pstmt.setDouble(5, consumer.getSanctionedLoad());

            String extra = "";
            if (consumer instanceof CommercialConsumer) {
                extra = ((CommercialConsumer) consumer).getBusinessType();
            }
            pstmt.setString(6, extra);

            return pstmt.executeUpdate() > 0;

        } finally {
            if (pstmt != null) try { pstmt.close(); } catch (SQLException e) {}
            if (conn != null) try { conn.close(); } catch (SQLException e) {}
        }
    }

    public Consumer findByServiceNumber(String serviceNo) throws SQLException {
        String sql = "SELECT * FROM consumers WHERE service_no = ?";
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, serviceNo);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                String name = rs.getString("name");
                String addr = rs.getString("address");
                String cat = rs.getString("category");
                double load = rs.getDouble("sanctioned_load");

                if ("Domestic".equalsIgnoreCase(cat)) {
                    return new DomesticConsumer(serviceNo, name, addr, load);
                } else if ("Agricultural".equalsIgnoreCase(cat)) {
                    return new AgriculturalConsumer(serviceNo, name, addr, load);
                } else if ("Industrial".equalsIgnoreCase(cat)) {
                    return new IndustrialConsumer(serviceNo, name, addr, load, load * 0.9, 0.92);
                } else {
                    String extra = rs.getString("extra_param");
                    return new CommercialConsumer(serviceNo, name, addr, load, extra);
                }
            }
            return null;
        } finally {
            if (rs != null) try { rs.close(); } catch (SQLException e) {}
            if (pstmt != null) try { pstmt.close(); } catch (SQLException e) {}
            if (conn != null) try { conn.close(); } catch (SQLException e) {}
        }
    }
}
