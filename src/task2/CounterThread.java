package task2;

/**
 * Thread that increments a shared counter 100 times
 */
public class CounterThread implements Runnable {
    private final SharedCounter counter;
    private final String threadName;
    
    public CounterThread(SharedCounter counter, String threadName) {
        this.counter = counter;
        this.threadName = threadName;
    }
    
    @Override
    public void run() {
        System.out.println(threadName + " started incrementing...");
        for (int i = 0; i < 100; i++) {
            counter.increment();
        }
        System.out.println(threadName + " finished. Current count: " + counter.getCount());
    }
}
