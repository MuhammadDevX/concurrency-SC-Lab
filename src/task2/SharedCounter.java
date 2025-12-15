package task2;

/**
 * Shared counter class with synchronized access
 * Demonstrates thread-safe operations using the synchronized keyword
 */
public class SharedCounter {
    private int count = 0;
    
    /**
     * Synchronized method to increment the counter
     * Only one thread can execute this method at a time
     */
    public synchronized void increment() {
        count++;
    }
    
    /**
     * Get the current counter value
     * @return current count
     */
    public synchronized int getCount() {
        return count;
    }
    
    /**
     * Reset counter to zero
     */
    public synchronized void reset() {
        count = 0;
    }
}
