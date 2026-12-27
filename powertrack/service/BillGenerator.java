package powertrack.service;

import powertrack.model.Bill;
import powertrack.model.Consumer;
import powertrack.exception.InvalidReadingException;
import powertrack.exception.LoadExceededException;

/**
 * Interface BillGenerator
 * Demonstrates:
 * - Interface contract
 * - Method overloading in interface declarations
 * - Declaring checked exceptions in throws clauses
 */
public interface BillGenerator {
    // Overload 1: Generate bill directly from calculated units
    Bill generateBill(Consumer consumer, String month, int units)
        throws LoadExceededException;

    // Overload 2: Generate bill from previous and current meter readings
    Bill generateBill(Consumer consumer, String month, int previousReading, int currentReading)
        throws InvalidReadingException, LoadExceededException;

    // Overload 3: Generate bill with meter fault override flag
    Bill generateBill(Consumer consumer, String month, int previousReading, int currentReading, boolean meterFaulty)
        throws InvalidReadingException, LoadExceededException;

    // Apply late payment surcharge
    double addSurcharge(double billAmount, int daysLate);

    // Record payment receipt
    boolean recordPayment(String billNo, double amount);
}
