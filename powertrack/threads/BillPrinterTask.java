package powertrack.threads;

/**
 * BillPrinterTask: Implements Runnable
 * Demonstrates:
 * - Runnable interface
 * - Thread.currentThread().getState()
 * - Calling wait() on shared monitor
 */
public class BillPrinterTask implements Runnable {
    private final BillingSharedState sharedState;

    public BillPrinterTask(BillingSharedState sharedState) {
        this.sharedState = sharedState;
    }

    @Override
    public void run() {
        Thread current = Thread.currentThread();
        System.out.println(current.getName() + " | priority " + current.getPriority() + " | state: " + current.getState());

        try {
            // Wait for BatchReadingThread to notify
            sharedState.waitForData();

            // Simulate printing bills
            Thread.sleep(30);

        } catch (InterruptedException e) {
            System.err.println("BillPrinterTask interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();
        }

        System.out.println(current.getName() + " | finished | state: " + current.getState());
    }
}
