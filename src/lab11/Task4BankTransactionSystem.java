package lab11;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Lab Task 4: Simulation of Bank Transaction System
 * Simulates a shared bank account accessed concurrently by multiple client threads
 * performing random deposits and withdrawals.
 * Uses synchronized methods for atomic balance updates and AtomicInteger for
 * thread-safe transaction accounting and verification.
 */
public class Task4BankTransactionSystem {

    static class BankAccount {
        private int balance;
        private final AtomicInteger totalDeposited = new AtomicInteger(0);
        private final AtomicInteger totalWithdrawn = new AtomicInteger(0);
        private final AtomicInteger declinedWithdrawals = new AtomicInteger(0);

        public BankAccount(int initialBalance) {
            this.balance = initialBalance;
        }

        public synchronized void deposit(String clientName, int amount) {
            balance += amount;
            totalDeposited.addAndGet(amount);
            System.out.printf("[%s] Deposited: $%d | New Balance: $%d%n",
                    clientName, amount, balance);
        }

        public synchronized boolean withdraw(String clientName, int amount) {
            if (balance >= amount) {
                balance -= amount;
                totalWithdrawn.addAndGet(amount);
                System.out.printf("[%s] Withdrew:  $%d | New Balance: $%d%n",
                        clientName, amount, balance);
                return true;
            } else {
                declinedWithdrawals.incrementAndGet();
                System.out.printf("[%s] Declined withdrawal of $%d (Insufficient funds: $%d)%n",
                        clientName, amount, balance);
                return false;
            }
        }

        public synchronized int getBalance() {
            return balance;
        }

        public int getTotalDeposited() {
            return totalDeposited.get();
        }

        public int getTotalWithdrawn() {
            return totalWithdrawn.get();
        }

        public int getDeclinedWithdrawals() {
            return declinedWithdrawals.get();
        }
    }

    static class BankClient implements Runnable {
        private final BankAccount account;
        private final int transactionCount;
        private final Random random;

        public BankClient(BankAccount account, int transactionCount, long seed) {
            this.account = account;
            this.transactionCount = transactionCount;
            this.random = new Random(seed);
        }

        @Override
        public void run() {
            String clientName = Thread.currentThread().getName();
            for (int i = 0; i < transactionCount; i++) {
                boolean isDeposit = random.nextBoolean();
                int amount = (random.nextInt(10) + 1) * 50; // $50 to $500

                if (isDeposit) {
                    account.deposit(clientName, amount);
                } else {
                    account.withdraw(clientName, amount);
                }

                try {
                    Thread.sleep(random.nextInt(40) + 10);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Lab Task 4: Simulation of Bank Transaction System ===");

        int initialBalance = 1000;
        int transactionsPerClient = 5;
        BankAccount account = new BankAccount(initialBalance);

        System.out.println("Initial Account Balance: $" + initialBalance + "\n");

        Thread client1 = new Thread(new BankClient(account, transactionsPerClient, 101L), "Client-1");
        Thread client2 = new Thread(new BankClient(account, transactionsPerClient, 202L), "Client-2");
        Thread client3 = new Thread(new BankClient(account, transactionsPerClient, 303L), "Client-3");
        Thread client4 = new Thread(new BankClient(account, transactionsPerClient, 404L), "Client-4");

        client1.start();
        client2.start();
        client3.start();
        client4.start();

        try {
            client1.join();
            client2.join();
            client3.join();
            client4.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Main thread interrupted while waiting.");
        }

        int expectedBalance = initialBalance + account.getTotalDeposited() - account.getTotalWithdrawn();
        int actualBalance = account.getBalance();

        System.out.println("\n--- Transaction Summary ---");
        System.out.println("Initial Balance:      $" + initialBalance);
        System.out.println("Total Deposited:      $" + account.getTotalDeposited());
        System.out.println("Total Withdrawn:      $" + account.getTotalWithdrawn());
        System.out.println("Declined Withdrawals: " + account.getDeclinedWithdrawals());
        System.out.println("Expected Balance:     $" + expectedBalance);
        System.out.println("Actual Final Balance: $" + actualBalance);
        System.out.println("Balance Verified:     " + (expectedBalance == actualBalance ? "PASS" : "FAIL"));
    }
}
