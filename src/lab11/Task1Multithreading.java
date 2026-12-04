package lab11;

/**
 * Lab Task 1: Introduction to Multithreading
 * Demonstrates creating two concurrent threads:
 * - One thread extends Thread to print numbers from 1 to 10.
 * - One thread implements Runnable to print squares of numbers from 1 to 10.
 */
public class Task1Multithreading {

    // Thread 1 created by extending the Thread class
    static class NumberPrinterThread extends Thread {
        public NumberPrinterThread(String name) {
            super(name);
        }

        @Override
        public void run() {
            for (int i = 1; i <= 10; i++) {
                System.out.println("[" + getName() + "] Number: " + i);
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.err.println(getName() + " was interrupted.");
                    return;
                }
            }
        }
    }

    // Thread 2 created by implementing the Runnable interface
    static class SquarePrinterTask implements Runnable {
        @Override
        public void run() {
            String threadName = Thread.currentThread().getName();
            for (int i = 1; i <= 10; i++) {
                System.out.println("[" + threadName + "] Square of " + i + ": " + (i * i));
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.err.println(threadName + " was interrupted.");
                    return;
                }
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Lab Task 1: Introduction to Multithreading ===");

        Thread numberThread = new NumberPrinterThread("Number-Thread");
        Thread squareThread = new Thread(new SquarePrinterTask(), "Square-Thread");

        // Start both threads concurrently
        numberThread.start();
        squareThread.start();

        // Wait for both threads to finish before exiting main
        try {
            numberThread.join();
            squareThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Main thread interrupted while waiting.");
        }

        System.out.println("Both threads have finished execution.");
    }
}
