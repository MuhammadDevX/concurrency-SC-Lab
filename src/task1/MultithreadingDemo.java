package task1;

/**
 * Lab Task 1: Introduction to Multithreading
 * 
 * Objective: To create and execute multiple threads in Java.
 * 
 * This program demonstrates:
 * - Thread creation using Thread class (NumberPrinter)
 * - Thread creation using Runnable interface (SquarePrinter)
 * - Concurrent execution of multiple threads
 */
public class MultithreadingDemo {
    
    public static void main(String[] args) {
        System.out.println("=== Lab Task 1: Introduction to Multithreading ===\n");
        System.out.println("Starting concurrent execution of two threads...\n");
        
        // Thread 1: Using Thread class - prints numbers 1 to 10
        NumberPrinter numberThread = new NumberPrinter();
        numberThread.setName("NumberThread");
        
        // Thread 2: Using Runnable interface - prints squares of numbers 1 to 10
        SquarePrinter squareRunnable = new SquarePrinter();
        Thread squareThread = new Thread(squareRunnable, "SquareThread");
        
        // Start both threads - they will run concurrently
        numberThread.start();
        squareThread.start();
        
        // Wait for both threads to complete
        try {
            numberThread.join();
            squareThread.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }
        
        System.out.println("\n=== Both threads have completed execution ===");
    }
}
