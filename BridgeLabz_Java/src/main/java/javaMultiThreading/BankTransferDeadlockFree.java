package javaMultiThreading;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/*
 * Problem 1: Deadlock-Free Bank Transfers
 *
 * A bank has several accounts. Many threads transfer money between random
 * pairs of accounts at the same time. If one thread locks A then B while
 * another locks B then A, both wait forever (deadlock).
 *
 * Write a program that:
 *  - Creates 5 accounts, each with an opening balance of 1000.
 *  - Runs 1000 random transfers (amount 1 to 200) on a pool of 8 threads.
 *  - Avoids deadlock by always locking the account with the smaller id first.
 *  - Rejects a transfer if the source account does not have enough money.
 *  - Prints every account's balance and the total, which must still be 5000.
 */
public class BankTransferDeadlockFree {

    // One bank account, protected by its own lock
    static class BankAccount {
        private final int accountId;
        private long balance;
        private final ReentrantLock accountLock = new ReentrantLock();

        BankAccount(int accountId, long openingBalance) {
            this.accountId = accountId;
            this.balance = openingBalance;
        }

        // Reads the balance safely under the account's lock
        long getBalance() {
            accountLock.lock();
            try {
                return balance;
            } finally {
                accountLock.unlock();
            }
        }
    }

    // Moves money between two accounts; locks are always taken in id order
    static boolean transfer(BankAccount sourceAccount, BankAccount targetAccount, long transferAmount) {
        // Transferring to the same account is meaningless
        if (sourceAccount == targetAccount) {
            return false;
        }

        // Pick lock order by account id so every thread locks in the same order
        BankAccount firstToLock = sourceAccount.accountId < targetAccount.accountId ? sourceAccount : targetAccount;
        BankAccount secondToLock = (firstToLock == sourceAccount) ? targetAccount : sourceAccount;

        firstToLock.accountLock.lock();
        try {
            secondToLock.accountLock.lock();
            try {
                // Reject the transfer if there is not enough money
                if (sourceAccount.balance < transferAmount) {
                    return false;
                }
                sourceAccount.balance -= transferAmount;
                targetAccount.balance += transferAmount;
                return true;
            } finally {
                secondToLock.accountLock.unlock();
            }
        } finally {
            firstToLock.accountLock.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        int accountCount = 5;
        int totalTransfers = 1000;
        BankAccount[] bankAccounts = new BankAccount[accountCount];

        // Create the accounts with ids 1 to 5
        for (int accountIndex = 0; accountIndex < accountCount; accountIndex++) {
            bankAccounts[accountIndex] = new BankAccount(accountIndex + 1, 1000);
        }

        ExecutorService transferPool = Executors.newFixedThreadPool(8);
        AtomicInteger successfulTransfers = new AtomicInteger();
        AtomicInteger rejectedTransfers = new AtomicInteger();

        // Submit all transfer tasks to the thread pool
        for (int transferNumber = 0; transferNumber < totalTransfers; transferNumber++) {
            transferPool.submit(() -> {
                ThreadLocalRandom random = ThreadLocalRandom.current();
                BankAccount sourceAccount = bankAccounts[random.nextInt(accountCount)];
                BankAccount targetAccount = bankAccounts[random.nextInt(accountCount)];
                long transferAmount = random.nextLong(1, 201);

                // Count the outcome of each transfer
                if (transfer(sourceAccount, targetAccount, transferAmount)) {
                    successfulTransfers.incrementAndGet();
                } else {
                    rejectedTransfers.incrementAndGet();
                }
            });
        }

        // Stop accepting tasks and wait for the running ones to finish
        transferPool.shutdown();
        transferPool.awaitTermination(1, TimeUnit.MINUTES);

        // Print each balance and verify no money was created or lost
        long totalBalance = 0;
        for (BankAccount bankAccount : bankAccounts) {
            long accountBalance = bankAccount.getBalance();
            System.out.println("Account " + bankAccount.accountId + " balance: " + accountBalance);
            totalBalance += accountBalance;
        }
        System.out.println("Successful transfers: " + successfulTransfers.get());
        System.out.println("Rejected transfers: " + rejectedTransfers.get());
        System.out.println("Total balance (must be 5000): " + totalBalance);
    }
}