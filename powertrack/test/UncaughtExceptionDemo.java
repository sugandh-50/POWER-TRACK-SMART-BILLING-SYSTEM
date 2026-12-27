package powertrack.test;

/**
 * UncaughtExceptionDemo
 * Demonstrates the requirement:
 * "show one uncaught exception in a small test class and explain the output in your report"
 *
 * When executed, the JVM terminates the thread with:
 * Exception in thread "main" java.lang.ArithmeticException: / by zero
 *     at powertrack.test.UncaughtExceptionDemo.computeFaultyTariffFactor(UncaughtExceptionDemo.java:18)
 *     at powertrack.test.UncaughtExceptionDemo.main(UncaughtExceptionDemo.java:12)
 */
public class UncaughtExceptionDemo {
    public static void main(String[] args) {
        System.out.println("----- UNCAUGHT EXCEPTION DEMONSTRATION -----");
        System.out.println("Calling computeFaultyTariffFactor with zero divisor without try-catch...");

        // Deliberate uncaught exception:
        double factor = computeFaultyTariffFactor(500, 0);
        System.out.println("Result: " + factor); // Never reached!
    }

    public static double computeFaultyTariffFactor(int totalUnits, int meterReaderCount) {
        // Integer division by zero triggers ArithmeticException
        int unitsPerReader = totalUnits / meterReaderCount;
        return (double) unitsPerReader * 1.5;
    }
}
