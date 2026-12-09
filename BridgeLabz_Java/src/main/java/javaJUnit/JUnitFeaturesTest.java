package javaJUnit;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.RepetitionInfo;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTimeout;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

/*
Advanced JUnit 5 Features
Write test cases using the Calculator and BankAccount classes to demonstrate advanced JUnit 5 features:
@RepeatedTest with RepetitionInfo, assertTimeout and @Timeout, @Disabled,
@Tag for grouping, assumptions using assumeTrue, assertAll for grouped assertions,
and @Nested test classes for testing an account in different states.
*/
@DisplayName("Advanced JUnit Features")
class JUnitFeaturesTest {

    private final Calculator calculator = new Calculator();

    // runs the same test 5 times; RepetitionInfo gives the current repetition number
    @RepeatedTest(value = 5, name = "Repetition {currentRepetition} of {totalRepetitions}")
    void repeatedAddition(RepetitionInfo info) {
        int n = info.getCurrentRepetition();
        assertEquals(n * 2, calculator.add(n, n));
    }

    @Test
    @DisplayName("Factorial of 20 finishes within 100 ms")
    void factorialFinishesQuickly() {
        // fails if the code inside takes longer than the given duration
        assertTimeout(Duration.ofMillis(100), () -> calculator.factorial(20));
    }

    @Test
    @DisplayName("100000 deposits finish within 1 second")
    @Timeout(value = 1, unit = TimeUnit.SECONDS)
    void manyDepositsWithinTimeout() {
        BankAccount account = new BankAccount("ACC1", 0);
        for (int i = 0; i < 100_000; i++) account.deposit(1);
        assertEquals(100_000, account.getBalance(), 0.001);
    }

    // @Disabled skips the test and shows the reason in the report
    @Test
    @Disabled("Interest calculation is not implemented yet")
    void interestCalculation() {
        fail("This test should not run");
    }

    @Test
    @Tag("environment")
    @DisplayName("Runs only on Windows")
    void runsOnlyOnWindows() {
        // if the assumption is false, the test is skipped instead of failed
        assumeTrue(System.getProperty("os.name").toLowerCase().contains("win"));
        assertEquals(4, calculator.multiply(2, 2));
    }

    @Test
    @DisplayName("Grouped calculator assertions")
    void groupedAssertions() {
        assertAll("calculator operations",
                () -> assertEquals(5, calculator.add(2, 3)),
                () -> assertEquals(-1, calculator.subtract(2, 3)),
                () -> assertEquals(6, calculator.multiply(2, 3)),
                () -> assertTrue(calculator.isEven(10)));
    }

    // @Nested groups related tests that share a setup
    @Nested
    @DisplayName("When the account is empty")
    class EmptyAccount {

        BankAccount account;

        @BeforeEach
        void createAccount() {
            account = new BankAccount("ACC0", 0);
        }

        @Test
        @DisplayName("balance is zero")
        void balanceIsZero() {
            assertEquals(0.0, account.getBalance(), 0.001);
        }

        @Test
        @DisplayName("withdraw throws IllegalStateException")
        void withdrawFails() {
            assertThrows(IllegalStateException.class, () -> account.withdraw(1));
        }

        // inner nested class runs the outer @BeforeEach first, then its own
        @Nested
        @DisplayName("after depositing 500")
        class AfterDeposit {

            @BeforeEach
            void depositMoney() {
                account.deposit(500);
            }

            @Test
            @DisplayName("balance is 500")
            void balanceIs500() {
                assertEquals(500, account.getBalance(), 0.001);
            }

            @Test
            @DisplayName("withdrawing 200 leaves 300")
            void canWithdraw200() {
                account.withdraw(200);
                assertEquals(300, account.getBalance(), 0.001);
            }
        }
    }
}