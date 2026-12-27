package powertrack.threads;

/**
 * Shared Billing State Resource
 * Demonstrates:
 * - Thread synchronization race conditions
 * - synchronized methods / blocks
 * - Inter-thread communication: wait() and notify()
 */
public class BillingSharedState {
    private int processedConsumers = 0;
    private double totalRevenue = 0.0;
    private boolean dataReady = false;

    // Unsynchronized increment: susceptible to lost updates and race condition!
    public void incrementUnsynchronized(int count, double revenue) {
        int tempCount = this.processedConsumers;
        double tempRev = this.totalRevenue;
        try {
            Thread.sleep(1); // Introduce realistic context-switch delay
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        this.processedConsumers = tempCount + count;
        this.totalRevenue = tempRev + revenue;
    }

    // Synchronized increment: thread-safe atomic update
    public synchronized void incrementSynchronized(int count, double revenue) {
        this.processedConsumers += count;
        this.totalRevenue += revenue;
    }

    // Inter-thread communication: producer calls notify()
    public synchronized void produceBatch() {
        this.dataReady = true;
        System.out.println("BatchReadingThread | update complete, notify() called");
        notifyAll();
    }

    // Inter-thread communication: consumer calls wait()
    public synchronized void waitForData() throws InterruptedException {
        while (!dataReady) {
            System.out.println("BillPrinterTask | waiting for data | state: WAITING");
            wait();
        }
        System.out.println("BillPrinterTask | resumed | state: RUNNABLE");
        dataReady = false; // Reset for next batch
    }

    public int getProcessedConsumers() { return processedConsumers; }
    public double getTotalRevenue() { return totalRevenue; }
    public void reset() {
        this.processedConsumers = 0;
        this.totalRevenue = 0.0;
        this.dataReady = false;
    }
}
