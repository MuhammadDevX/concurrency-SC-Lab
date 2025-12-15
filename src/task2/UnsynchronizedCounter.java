package task2;

/**
 * Unsynchronized counter class to demonstrate race conditions
 * This class intentionally lacks synchronization to show the problem
 */
public class UnsynchronizedCounter {
    private int count = 0;
    
    /**
     * Non-synchronized increment - prone to race conditions!
     */
    public void increment() {
        count++;  // This is NOT atomic: read -> increment -> write
    }
    
    public int getCount() {
        return count;
    }
    
    public void reset() {
        count = 0;
    }
}
