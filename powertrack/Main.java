package powertrack;

import powertrack.dao.ConsumerDAO;
import powertrack.ui.PowerTrackAWTFrame;

/**
 * PowerTrack Main Entry Point
 * Apex Nagar Section Office Electricity Billing System
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("   PowerTrack: Smart Electricity Billing System   ");
        System.out.println("          Apex Nagar Section Office               ");
        System.out.println("==================================================");

        // 1. Initialize SQLite Database Tables
        ConsumerDAO.initializeDatabase();
        System.out.println("[DB] SQLite database 'electricity.db' initialized successfully.");

        // 2. Launch AWT Desktop GUI Frame
        PowerTrackAWTFrame frame = new PowerTrackAWTFrame();
        frame.setVisible(true);
        System.out.println("[GUI] AWT Desktop Frame launched on Event Dispatch Thread.");
    }
}
