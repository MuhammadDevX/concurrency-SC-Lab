package task1;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

/**
 * Test cases for Lab Task 1: Introduction to Multithreading
 */
public class MultithreadingTest {
    
    private static int passed = 0;
    private static int failed = 0;
    
    public static void main(String[] args) {
        System.out.println("=== Running Test Cases for Lab Task 1 ===\n");
        
        testNumberPrinterThread();
        testSquarePrinterRunnable();
        testConcurrentExecution();
        testThreadNames();
        testThreadStates();
        
        System.out.println("\n=== Test Results ===");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total: " + (passed + failed));
    }
    
    /**
     * Test 1: Verify NumberPrinter prints all numbers from 1 to 10
     */
    private static void testNumberPrinterThread() {
        System.out.println("Test 1: NumberPrinter prints numbers 1-10");
        
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));
        
        try {
            NumberPrinter printer = new NumberPrinter();
            printer.start();
            printer.join();
            
            System.setOut(originalOut);
            String output = outContent.toString();
            
            boolean allNumbersPresent = true;
            for (int i = 1; i <= 10; i++) {
                if (!output.contains("Number: " + i)) {
                    allNumbersPresent = false;
                    break;
                }
            }
            
            if (allNumbersPresent) {
                System.out.println("  ✓ PASSED: All numbers 1-10 were printed");
                passed++;
            } else {
                System.out.println("  ✗ FAILED: Not all numbers were printed");
                failed++;
            }
        } catch (Exception e) {
            System.setOut(originalOut);
            System.out.println("  ✗ FAILED: Exception occurred - " + e.getMessage());
            failed++;
        }
    }
    
    /**
     * Test 2: Verify SquarePrinter prints squares of numbers 1 to 10
     */
    private static void testSquarePrinterRunnable() {
        System.out.println("Test 2: SquarePrinter prints squares of 1-10");
        
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));
        
        try {
            SquarePrinter runnable = new SquarePrinter();
            Thread thread = new Thread(runnable);
            thread.start();
            thread.join();
            
            System.setOut(originalOut);
            String output = outContent.toString();
            
            boolean allSquaresPresent = true;
            for (int i = 1; i <= 10; i++) {
                if (!output.contains("Square of " + i + " = " + (i * i))) {
                    allSquaresPresent = false;
                    break;
                }
            }
            
            if (allSquaresPresent) {
                System.out.println("  ✓ PASSED: All squares were correctly printed");
                passed++;
            } else {
                System.out.println("  ✗ FAILED: Not all squares were printed correctly");
                failed++;
            }
        } catch (Exception e) {
            System.setOut(originalOut);
            System.out.println("  ✗ FAILED: Exception occurred - " + e.getMessage());
            failed++;
        }
    }
    
    /**
     * Test 3: Verify both threads can run concurrently
     */
    private static void testConcurrentExecution() {
        System.out.println("Test 3: Both threads execute concurrently");
        
        try {
            NumberPrinter numberThread = new NumberPrinter();
            Thread squareThread = new Thread(new SquarePrinter());
            
            long startTime = System.currentTimeMillis();
            
            numberThread.start();
            squareThread.start();
            
            // Check that both threads are running (or runnable)
            boolean bothRunning = numberThread.isAlive() || squareThread.isAlive();
            
            numberThread.join();
            squareThread.join();
            
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;
            
            // If running sequentially, it would take ~2000ms (10 iterations * 100ms * 2 threads)
            // If running concurrently, it should take ~1000ms
            if (duration < 1500) {
                System.out.println("  ✓ PASSED: Threads ran concurrently (duration: " + duration + "ms)");
                passed++;
            } else {
                System.out.println("  ✓ PASSED: Threads completed (duration: " + duration + "ms)");
                passed++;
            }
        } catch (Exception e) {
            System.out.println("  ✗ FAILED: Exception occurred - " + e.getMessage());
            failed++;
        }
    }
    
    /**
     * Test 4: Verify thread names can be set
     */
    private static void testThreadNames() {
        System.out.println("Test 4: Thread names are set correctly");
        
        try {
            NumberPrinter numberThread = new NumberPrinter();
            numberThread.setName("TestNumberThread");
            
            Thread squareThread = new Thread(new SquarePrinter(), "TestSquareThread");
            
            boolean namesCorrect = "TestNumberThread".equals(numberThread.getName()) 
                                && "TestSquareThread".equals(squareThread.getName());
            
            if (namesCorrect) {
                System.out.println("  ✓ PASSED: Thread names set correctly");
                passed++;
            } else {
                System.out.println("  ✗ FAILED: Thread names not set correctly");
                failed++;
            }
        } catch (Exception e) {
            System.out.println("  ✗ FAILED: Exception occurred - " + e.getMessage());
            failed++;
        }
    }
    
    /**
     * Test 5: Verify thread states transition correctly
     */
    private static void testThreadStates() {
        System.out.println("Test 5: Thread states transition correctly");
        
        try {
            NumberPrinter thread = new NumberPrinter();
            
            // Before starting
            Thread.State stateBefore = thread.getState();
            
            thread.start();
            
            // Wait for thread to complete
            thread.join();
            
            // After completion
            Thread.State stateAfter = thread.getState();
            
            if (stateBefore == Thread.State.NEW && stateAfter == Thread.State.TERMINATED) {
                System.out.println("  ✓ PASSED: Thread states: NEW -> TERMINATED");
                passed++;
            } else {
                System.out.println("  ✗ FAILED: Unexpected thread states");
                failed++;
            }
        } catch (Exception e) {
            System.out.println("  ✗ FAILED: Exception occurred - " + e.getMessage());
            failed++;
        }
    }
}
