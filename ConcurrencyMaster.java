class SharedCounter {
    private int count = 0;

    // Remove 'synchronized' to see race conditions (count < 2000)!
    public synchronized void increment() {
        count++;
    }

    public int getCount() { return count; }
}

public class ConcurrencyMaster {
    public static void main(String[] args) throws InterruptedException {
        SharedCounter counter = new SharedCounter();

        // Using Runnable (preferred way)
        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
            // Non-deterministic ordering: either Worker-1 or Worker-2 may print first
            System.out.println(Thread.currentThread().getName() + " finished!");
        };

        Thread t1 = new Thread(task, "Worker-1");
        Thread t2 = new Thread(task, "Worker-2");

        t1.start(); // Creates new thread!
        t2.start(); // Creates new thread!

        // join() makes main thread wait until t1 and t2 finish
        t1.join();
        t2.join();

        System.out.println("Final Safe Count: " + counter.getCount()); // Always 2000
    }
}