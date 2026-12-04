import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

class BankAccount {
    private int balance;

    public BankAccount(int initialBalance) {
        this.balance = initialBalance;
    }

    public synchronized boolean deposit(int amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    public synchronized boolean withdraw(int amount) {
        if (amount <= 0 || balance < amount) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public synchronized int getBalance() {
        return balance;
    }
}

public class LabTask4 {
    public static void main(String[] args) throws InterruptedException {
        int initialBalance = 1000;
        BankAccount account = new BankAccount(initialBalance);
        AtomicInteger totalDeposited = new AtomicInteger(0);
        AtomicInteger totalWithdrawn = new AtomicInteger(0);

        int clientCount = 4;
        int transactionsPerClient = 10;
        Thread[] clients = new Thread[clientCount];

        for (int c = 0; c < clientCount; c++) {
            clients[c] = new Thread(() -> {
                String clientName = Thread.currentThread().getName();
                ThreadLocalRandom random = ThreadLocalRandom.current();

                for (int t = 0; t < transactionsPerClient; t++) {
                    int amount = random.nextInt(50, 251);
                    boolean isDeposit = random.nextBoolean();

                    if (isDeposit) {
                        if (account.deposit(amount)) {
                            totalDeposited.addAndGet(amount);
                            System.out.println(clientName + " deposited $" + amount + " | Balance: $" + account.getBalance());
                        }
                    } else {
                        if (account.withdraw(amount)) {
                            totalWithdrawn.addAndGet(amount);
                            System.out.println(clientName + " withdrew $" + amount + " | Balance: $" + account.getBalance());
                        } else {
                            System.out.println(clientName + " failed withdrawal of $" + amount + " (Insufficient funds) | Balance: $" + account.getBalance());
                        }
                    }
                }
            }, "Client-" + (c + 1));

            clients[c].start();
        }

        for (Thread client : clients) {
            client.join();
        }

        int expectedBalance = initialBalance + totalDeposited.get() - totalWithdrawn.get();
        System.out.println("\nSummary ");
        System.out.println("Initial Balance:  $" + initialBalance);
        System.out.println("Total Deposited:  $" + totalDeposited.get());
        System.out.println("Total Withdrawn:  $" + totalWithdrawn.get());
        System.out.println("Expected Balance: $" + expectedBalance);
        System.out.println("Actual Balance:   $" + account.getBalance());
    }
}