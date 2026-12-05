package designPattern;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/*
 * 10. Facade Pattern
 *
 * Give one simple interface to a set of complex subsystems.
 *  1. Create AccountService, BalanceService, TransactionService.
 *  2. Create BankFacade class.
 *  3. BankFacade calls internal services.
 *  4. Client calls only facade method.
 */
public class FacadePattern {

    // Subsystem 1: checks whether an account exists
    static class AccountService {
        private final Set<String> validAccountNumbers = new HashSet<>(Arrays.asList("ACC1001", "ACC1002"));

        boolean isValidAccount(String accountNumber) {
            return validAccountNumbers.contains(accountNumber);
        }
    }

    // Subsystem 2: stores and changes balances
    static class BalanceService {
        private final Map<String, Double> balanceByAccount = new HashMap<>();

        BalanceService() {
            balanceByAccount.put("ACC1001", 5000.0);
            balanceByAccount.put("ACC1002", 1000.0);
        }

        double getBalance(String accountNumber) {
            return balanceByAccount.getOrDefault(accountNumber, 0.0);
        }

        void debit(String accountNumber, double amount) {
            balanceByAccount.put(accountNumber, getBalance(accountNumber) - amount);
        }

        void credit(String accountNumber, double amount) {
            balanceByAccount.put(accountNumber, getBalance(accountNumber) + amount);
        }
    }

    // Subsystem 3: records completed transactions
    static class TransactionService {
        private final List<String> transactionHistory = new ArrayList<>();

        void recordTransaction(String fromAccount, String toAccount, double amount) {
            transactionHistory.add(fromAccount + " -> " + toAccount + " : Rs. " + amount);
        }

        List<String> getTransactionHistory() {
            return transactionHistory;
        }
    }

    // Single simple entry point that hides the three services
    static class BankFacade {
        private final AccountService accountService = new AccountService();
        private final BalanceService balanceService = new BalanceService();
        private final TransactionService transactionService = new TransactionService();

        // One call does validation, balance check, debit, credit and recording
        boolean transferMoney(String fromAccount, String toAccount, double amount) {
            if (!accountService.isValidAccount(fromAccount) || !accountService.isValidAccount(toAccount)) {
                System.out.println("Transfer failed: invalid account number");
                return false;
            }
            if (amount <= 0) {
                System.out.println("Transfer failed: amount must be positive");
                return false;
            }
            if (balanceService.getBalance(fromAccount) < amount) {
                System.out.println("Transfer failed: insufficient balance in " + fromAccount);
                return false;
            }
            balanceService.debit(fromAccount, amount);
            balanceService.credit(toAccount, amount);
            transactionService.recordTransaction(fromAccount, toAccount, amount);
            System.out.println("Transferred Rs. " + amount + " from " + fromAccount + " to " + toAccount);
            return true;
        }

        void showBalance(String accountNumber) {
            System.out.println(accountNumber + " balance: Rs. " + balanceService.getBalance(accountNumber));
        }

        void showTransactionHistory() {
            System.out.println("Transaction history: " + transactionService.getTransactionHistory());
        }
    }

    public static void main(String[] args) {
        // The client talks only to the facade
        BankFacade bank = new BankFacade();

        bank.showBalance("ACC1001");
        bank.showBalance("ACC1002");
        bank.transferMoney("ACC1001", "ACC1002", 1500);
        bank.transferMoney("ACC1002", "ACC1001", 10000);
        bank.transferMoney("ACC1001", "ACC9999", 100);
        bank.showBalance("ACC1001");
        bank.showBalance("ACC1002");
        bank.showTransactionHistory();
    }
}