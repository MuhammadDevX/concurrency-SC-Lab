package task1;

/**
 * Thread that prints numbers from 1 to 10
 * Demonstrates thread creation using Thread class
 */
public class NumberPrinter extends Thread {
    
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Number: " + i + " [Thread: " + Thread.currentThread().getName() + "]");
            try {
                Thread.sleep(100); // Small delay to observe concurrency
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("NumberPrinter interrupted");
            }
        }
    }
}
