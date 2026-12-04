package lab11;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Lab Task 3: Concurrent Data Structures
 * Simulates concurrent read and write access to a shared list using CopyOnWriteArrayList.
 * Demonstrates thread-safe iteration and modification without explicit synchronization.
 */
public class Task3ConcurrentDataStructures {

    static class ListWriter implements Runnable {
        private final List<String> sharedList;
        private final int itemsToAdd;

        public ListWriter(List<String> sharedList, int itemsToAdd) {
            this.sharedList = sharedList;
            this.itemsToAdd = itemsToAdd;
        }

        @Override
        public void run() {
            String name = Thread.currentThread().getName();
            for (int i = 1; i <= itemsToAdd; i++) {
                String item = name + "-Item-" + i;
                sharedList.add(item);
                System.out.println("[" + name + "] Added: " + item);
                try {
                    Thread.sleep(40);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }

    static class ListReader implements Runnable {
        private final List<String> sharedList;
        private final int readPasses;

        public ListReader(List<String> sharedList, int readPasses) {
            this.sharedList = sharedList;
            this.readPasses = readPasses;
        }

        @Override
        public void run() {
            String name = Thread.currentThread().getName();
            for (int pass = 1; pass <= readPasses; pass++) {
                // Safe iteration over snapshot without ConcurrentModificationException
                StringBuilder snapshot = new StringBuilder();
                for (String element : sharedList) {
                    if (snapshot.length() > 0) {
                        snapshot.append(", ");
                    }
                    snapshot.append(element);
                }
                System.out.println("[" + name + "] Pass " + pass
                        + " (size=" + sharedList.size() + "): [" + snapshot + "]");
                try {
                    Thread.sleep(60);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Lab Task 3: Concurrent Data Structures (CopyOnWriteArrayList) ===");

        CopyOnWriteArrayList<String> sharedList = new CopyOnWriteArrayList<>();

        Thread writer1 = new Thread(new ListWriter(sharedList, 5), "Writer-1");
        Thread writer2 = new Thread(new ListWriter(sharedList, 5), "Writer-2");
        Thread reader1 = new Thread(new ListReader(sharedList, 4), "Reader-1");
        Thread reader2 = new Thread(new ListReader(sharedList, 4), "Reader-2");

        writer1.start();
        writer2.start();
        reader1.start();
        reader2.start();

        try {
            writer1.join();
            writer2.join();
            reader1.join();
            reader2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Main thread interrupted while waiting.");
        }

        System.out.println("\nFinal List Size: " + sharedList.size());
        System.out.println("Final List Contents: " + sharedList);
    }
}
