package task1;

/**
 * Runnable that prints squares of numbers from 1 to 10
 * Demonstrates thread creation using Runnable interface
 */
public class SquarePrinter implements Runnable {
    
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Square of " + i + " = " + (i * i) + " [Thread: " + Thread.currentThread().getName() + "]");
            try {
                Thread.sleep(100); // Small delay to observe concurrency
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("SquarePrinter interrupted");
            }
        }
    }
}
