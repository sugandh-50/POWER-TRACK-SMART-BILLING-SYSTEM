package powertrack.threads;

/**
 * BatchReadingThread: Extends Thread
 * Demonstrates:
 * - Thread subclassing
 * - Thread life cycle inspection (getState())
 * - Setting thread priority (Thread.NORM_PRIORITY)
 * - Inter-thread notify()
 */
public class BatchReadingThread extends Thread {
    private final BillingSharedState sharedState;
    private final boolean useSync;

    public BatchReadingThread(BillingSharedState sharedState, boolean useSync) {
        super("BatchReadingThread");
        this.sharedState = sharedState;
        this.useSync = useSync;
        this.setPriority(Thread.NORM_PRIORITY); // Priority 5
    }

    @Override
    public void run() {
        System.out.println(getName() + " | priority " + getPriority() + " | state: " + getState());

        try {
            // Simulate reading batch from database/file
            Thread.sleep(50);

            if (useSync) {
                sharedState.incrementSynchronized(20, 24800.0);
            } else {
                sharedState.incrementUnsynchronized(20, 24800.0);
            }

            // Notify waiting BillPrinterTask
            sharedState.produceBatch();

        } catch (InterruptedException e) {
            System.err.println(getName() + " interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();
        }

        System.out.println(getName() + " | finished | state: " + getState());
    }
}
