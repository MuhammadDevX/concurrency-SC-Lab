package task2;

/**
 * Demonstrates race condition with unsynchronized counter
 * Run this multiple times to see inconsistent results
 */
public class RaceConditionDemo {
    
    public static void main(String[] args) {
        System.out.println("=== Race Condition Demonstration ===\n");
        System.out.println("Using UNSYNCHRONIZED counter - results may be inconsistent!\n");
        
        UnsynchronizedCounter counter = new UnsynchronizedCounter();
        
        // Create threads using lambda expressions
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 100; i++) {
                counter.increment();
            }
        }, "Thread-1");
        
        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 100; i++) {
                counter.increment();
            }
        }, "Thread-2");
        
        Thread thread3 = new Thread(() -> {
            for (int i = 0; i < 100; i++) {
                counter.increment();
            }
        }, "Thread-3");
        
        // Start all threads
        thread1.start();
        thread2.start();
        thread3.start();
        
        // Wait for completion
        try {
            thread1.join();
            thread2.join();
            thread3.join();
        } catch (InterruptedException e) {
            System.out.println("Interrupted");
        }
        
        System.out.println("Expected: 300");
        System.out.println("Actual: " + counter.getCount());
        System.out.println("\nNote: Run multiple times - you may see different results due to race conditions!");
    }
}
