package javaJUnit;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/*
Unit Tests for BankAccount with Lifecycle Methods
Write JUnit 5 test cases for the BankAccount class.
Use @BeforeAll, @BeforeEach, @AfterEach and @AfterAll to show the test lifecycle.
Test deposit, withdrawal, insufficient balance, invalid amounts, a negative initial balance and transfer between accounts.
Use assertAll to check both account balances after a transfer.
*/
@DisplayName("BankAccount Tests")
class BankAccountTest {

    private BankAccount account;

    // runs once before all tests; must be static
    @BeforeAll
    static void beforeAll() {
        System.out.println("Starting BankAccount tests");
    }

    // a fresh account with 1000 for every test
    @BeforeEach
    void setUp() {
        account = new BankAccount("ACC101", 1000);
    }

    // runs after every test, used for cleanup
    @AfterEach
    void tearDown() {
        account = null;
    }

    // runs once after all tests; must be static
    @AfterAll
    static void afterAll() {
        System.out.println("Finished BankAccount tests");
    }

    @Test
    @DisplayName("Deposit increases the balance")
    void testDeposit() {
        account.deposit(500);
        assertEquals(1500, account.getBalance(), 0.001);
    }

    @Test
    @DisplayName("Withdraw decreases the balance")
    void testWithdraw() {
        account.withdraw(300);
        assertEquals(700, account.getBalance(), 0.001);
    }

    @Test
    @DisplayName("Withdrawing more than the balance throws and keeps the balance unchanged")
    void testInsufficientBalance() {
        IllegalStateException ex = assertThrows(IllegalStateException.class, () -> account.withdraw(5000));
        assertEquals("Insufficient balance", ex.getMessage());
        assertEquals(1000, account.getBalance(), 0.001);
    }

    @Test
    @DisplayName("Zero or negative deposit is rejected")
    void testInvalidDeposit() {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(0));
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-100));
    }

    @Test
    @DisplayName("Negative initial balance is rejected")
    void testNegativeInitialBalance() {
        assertThrows(IllegalArgumentException.class, () -> new BankAccount("ACC999", -50));
    }

    @Test
    @DisplayName("Transfer moves money between accounts")
    void testTransfer() {
        BankAccount target = new BankAccount("ACC202", 200);
        account.transfer(target, 400);

        // assertAll runs every check and reports all failures together
        assertAll("balances after transfer",
                () -> assertEquals(600, account.getBalance(), 0.001),
                () -> assertEquals(600, target.getBalance(), 0.001),
                () -> assertEquals("ACC202", target.getAccountNumber()));
    }
}