package task2;

/**
 * Lab Task 2: Thread Synchronization
 * 
 * Objective: To implement thread synchronization to avoid race conditions.
 * 
 * This program demonstrates:
 * - Race conditions and why synchronization is needed
 * - Using the synchronized keyword to manage thread safety
 * - Shared resources accessed by multiple threads
 * 
 * Three threads each increment a shared counter 100 times.
 * With proper synchronization, the final value should always be 300.
 */
public class SynchronizationDemo {
    
    public static void main(String[] args) {
        System.out.println("=== Lab Task 2: Thread Synchronization ===\n");
        
        // Create shared counter
        SharedCounter counter = new SharedCounter();
        
        // Create three threads that will access the shared counter
        Thread thread1 = new Thread(new CounterThread(counter, "Thread-1"));
        Thread thread2 = new Thread(new CounterThread(counter, "Thread-2"));
        Thread thread3 = new Thread(new CounterThread(counter, "Thread-3"));
        
        System.out.println("Starting three threads to increment shared counter...\n");
        
        // Start all threads
        thread1.start();
        thread2.start();
        thread3.start();
        
        // Wait for all threads to complete
        try {
            thread1.join();
            thread2.join();
            thread3.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
        
        // Display final result
        System.out.println("\n=== Results ===");
        System.out.println("Expected final count: 300 (3 threads × 100 increments each)");
        System.out.println("Actual final count: " + counter.getCount());
        
        if (counter.getCount() == 300) {
            System.out.println("✓ SUCCESS: Synchronization worked correctly!");
        } else {
            System.out.println("✗ FAILURE: Race condition occurred!");
        }
    }
}
