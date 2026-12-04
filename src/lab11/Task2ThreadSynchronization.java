package lab11;

/**
 * Lab Task 2: Thread Synchronization
 * Creates three threads that each increment a shared counter 100 times.
 * Uses the synchronized keyword to prevent race conditions so the final value is always 300.
 */
public class Task2ThreadSynchronization {

    static class SharedCounter {
        private int count = 0;

        // Synchronized method ensures mutual exclusion when incrementing count
        public synchronized void increment() {
            count++;
        }

        public synchronized int getCount() {
            return count;
        }
    }

    static class CounterWorker implements Runnable {
        private final SharedCounter counter;
        private final int increments;

        public CounterWorker(SharedCounter counter, int increments) {
            this.counter = counter;
            this.increments = increments;
        }

        @Override
        public void run() {
            for (int i = 0; i < increments; i++) {
                counter.increment();
            }
            System.out.println("[" + Thread.currentThread().getName()
                    + "] Completed " + increments + " increments.");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Lab Task 2: Thread Synchronization ===");

        SharedCounter sharedCounter = new SharedCounter();
        int incrementsPerThread = 100;

        Thread t1 = new Thread(new CounterWorker(sharedCounter, incrementsPerThread), "Worker-1");
        Thread t2 = new Thread(new CounterWorker(sharedCounter, incrementsPerThread), "Worker-2");
        Thread t3 = new Thread(new CounterWorker(sharedCounter, incrementsPerThread), "Worker-3");

        t1.start();
        t2.start();
        t3.start();

        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Main thread interrupted while waiting.");
        }

        System.out.println("Expected Final Counter Value: " + (3 * incrementsPerThread));
        System.out.println("Actual Final Counter Value:   " + sharedCounter.getCount());
    }
}
