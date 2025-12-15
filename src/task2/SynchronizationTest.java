package task2;

/**
 * Test cases for Lab Task 2: Thread Synchronization
 */
public class SynchronizationTest {
    
    private static int passed = 0;
    private static int failed = 0;
    
    public static void main(String[] args) {
        System.out.println("=== Running Test Cases for Lab Task 2 ===\n");
        
        testSynchronizedCounterSingleThread();
        testSynchronizedCounterMultipleThreads();
        testSynchronizedCounterConsistency();
        testUnsynchronizedCounterRaceCondition();
        testCounterReset();
        testGetCount();
        
        System.out.println("\n=== Test Results ===");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total: " + (passed + failed));
    }
    
    /**
     * Test 1: Verify synchronized counter increments correctly with single thread
     */
    private static void testSynchronizedCounterSingleThread() {
        System.out.println("Test 1: SharedCounter increments correctly (single thread)");
        
        SharedCounter counter = new SharedCounter();
        
        for (int i = 0; i < 100; i++) {
            counter.increment();
        }
        
        if (counter.getCount() == 100) {
            System.out.println("  ✓ PASSED: Counter value is 100 after 100 increments");
            passed++;
        } else {
            System.out.println("  ✗ FAILED: Expected 100, got " + counter.getCount());
            failed++;
        }
    }
    
    /**
     * Test 2: Verify synchronized counter works correctly with 3 threads
     */
    private static void testSynchronizedCounterMultipleThreads() {
        System.out.println("Test 2: SharedCounter works correctly with 3 threads (100 increments each)");
        
        SharedCounter counter = new SharedCounter();
        
        Thread t1 = new Thread(new CounterThread(counter, "T1"));
        Thread t2 = new Thread(new CounterThread(counter, "T2"));
        Thread t3 = new Thread(new CounterThread(counter, "T3"));
        
        t1.start();
        t2.start();
        t3.start();
        
        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            System.out.println("  ✗ FAILED: Interrupted - " + e.getMessage());
            failed++;
            return;
        }
        
        if (counter.getCount() == 300) {
            System.out.println("  ✓ PASSED: Counter value is 300 (3 threads × 100)");
            passed++;
        } else {
            System.out.println("  ✗ FAILED: Expected 300, got " + counter.getCount());
            failed++;
        }
    }
    
    /**
     * Test 3: Verify synchronized counter is consistent across multiple runs
     */
    private static void testSynchronizedCounterConsistency() {
        System.out.println("Test 3: SharedCounter is consistent across 10 runs");
        
        boolean allCorrect = true;
        
        for (int run = 0; run < 10; run++) {
            SharedCounter counter = new SharedCounter();
            
            Thread t1 = new Thread(() -> {
                for (int i = 0; i < 100; i++) counter.increment();
            });
            Thread t2 = new Thread(() -> {
                for (int i = 0; i < 100; i++) counter.increment();
            });
            Thread t3 = new Thread(() -> {
                for (int i = 0; i < 100; i++) counter.increment();
            });
            
            t1.start();
            t2.start();
            t3.start();
            
            try {
                t1.join();
                t2.join();
                t3.join();
            } catch (InterruptedException e) {
                allCorrect = false;
                break;
            }
            
            if (counter.getCount() != 300) {
                allCorrect = false;
                break;
            }
        }
        
        if (allCorrect) {
            System.out.println("  ✓ PASSED: All 10 runs produced correct result (300)");
            passed++;
        } else {
            System.out.println("  ✗ FAILED: Inconsistent results across runs");
            failed++;
        }
    }
    
    /**
     * Test 4: Demonstrate that unsynchronized counter can have race conditions
     */
    private static void testUnsynchronizedCounterRaceCondition() {
        System.out.println("Test 4: UnsynchronizedCounter may have race conditions");
        
        int incorrectCount = 0;
        
        // Run multiple times to increase chance of detecting race condition
        for (int run = 0; run < 100; run++) {
            UnsynchronizedCounter counter = new UnsynchronizedCounter();
            
            Thread t1 = new Thread(() -> {
                for (int i = 0; i < 1000; i++) counter.increment();
            });
            Thread t2 = new Thread(() -> {
                for (int i = 0; i < 1000; i++) counter.increment();
            });
            Thread t3 = new Thread(() -> {
                for (int i = 0; i < 1000; i++) counter.increment();
            });
            
            t1.start();
            t2.start();
            t3.start();
            
            try {
                t1.join();
                t2.join();
                t3.join();
            } catch (InterruptedException e) {
                continue;
            }
            
            if (counter.getCount() != 3000) {
                incorrectCount++;
            }
        }
        
        // It's likely (but not guaranteed) that race conditions will occur
        System.out.println("  ℹ INFO: Race conditions detected in " + incorrectCount + "/100 runs");
        System.out.println("  ✓ PASSED: Test completed (race conditions are non-deterministic)");
        passed++;
    }
    
    /**
     * Test 5: Verify counter reset functionality
     */
    private static void testCounterReset() {
        System.out.println("Test 5: Counter reset functionality");
        
        SharedCounter counter = new SharedCounter();
        
        for (int i = 0; i < 50; i++) {
            counter.increment();
        }
        
        counter.reset();
        
        if (counter.getCount() == 0) {
            System.out.println("  ✓ PASSED: Counter reset to 0");
            passed++;
        } else {
            System.out.println("  ✗ FAILED: Expected 0 after reset, got " + counter.getCount());
            failed++;
        }
    }
    
    /**
     * Test 6: Verify getCount returns correct value
     */
    private static void testGetCount() {
        System.out.println("Test 6: getCount returns correct value");
        
        SharedCounter counter = new SharedCounter();
        
        if (counter.getCount() != 0) {
            System.out.println("  ✗ FAILED: Initial count should be 0");
            failed++;
            return;
        }
        
        counter.increment();
        counter.increment();
        counter.increment();
        
        if (counter.getCount() == 3) {
            System.out.println("  ✓ PASSED: getCount returns correct value");
            passed++;
        } else {
            System.out.println("  ✗ FAILED: Expected 3, got " + counter.getCount());
            failed++;
        }
    }
}
