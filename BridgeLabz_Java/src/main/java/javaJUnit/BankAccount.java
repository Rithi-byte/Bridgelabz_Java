package javaJUnit;

import java.util.Scanner;

/*
Bank Account for Unit Testing
Create a BankAccount class with an account number and balance.
Support deposit, withdraw and transfer operations.
Throw an IllegalArgumentException for a negative initial balance or a non-positive amount,
and an IllegalStateException when the balance is insufficient.
*/
public class BankAccount {

    private final String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double initialBalance) {
        if (initialBalance < 0) throw new IllegalArgumentException("Initial balance cannot be negative");
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Deposit amount must be positive");
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Withdrawal amount must be positive");
        // balance is not changed if the withdrawal fails
        if (amount > balance) throw new IllegalStateException("Insufficient balance");
        balance -= amount;
    }

    // withdraw first, so nothing is deposited if the withdrawal fails
    public void transfer(BankAccount target, double amount) {
        withdraw(amount);
        target.deposit(amount);
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter account number: ");
        String accNo = sc.nextLine().trim();
        System.out.print("Enter initial balance: ");
        BankAccount account = new BankAccount(accNo, readAmount(sc, true));

        while (true) {
            System.out.println("\n1. Deposit  2. Withdraw  3. Balance  4. Exit");
            System.out.print("Choose: ");
            String choice = sc.nextLine().trim();
            if (choice.equals("4")) break;

            try {
                switch (choice) {
                    case "1" -> {
                        System.out.print("Amount: ");
                        account.deposit(readAmount(sc, false));
                        System.out.println("Deposited. Balance: " + account.getBalance());
                    }
                    case "2" -> {
                        System.out.print("Amount: ");
                        account.withdraw(readAmount(sc, false));
                        System.out.println("Withdrawn. Balance: " + account.getBalance());
                    }
                    case "3" -> System.out.println("Balance: " + account.getBalance());
                    default -> System.out.println("Invalid choice.");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        sc.close();
    }

    // keeps asking until a valid amount is entered (zero allowed only if allowZero is true)
    private static double readAmount(Scanner sc, boolean allowZero) {
        while (true) {
            try {
                double value = Double.parseDouble(sc.nextLine().trim());
                if (value > 0 || (allowZero && value == 0)) return value;
            } catch (NumberFormatException ignored) { }
            System.out.print("Enter a valid amount: ");
        }
    }
}