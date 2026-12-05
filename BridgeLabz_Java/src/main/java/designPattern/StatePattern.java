package designPattern;

/*
 * 20. State Pattern
 *
 * Change an object's behaviour when its internal state changes.
 * The same ATM action behaves differently depending on the current state.
 *  1. Create State interface.
 *  2. Implement NoCardState, HasCardState, AuthorizedState.
 *  3. Create ATMContext.
 *  4. Change behavior based on state.
 */
public class StatePattern {

    // Every ATM state decides how it reacts to each action
    interface State {
        void insertCard();
        void ejectCard();
        void enterPin(int enteredPin);
        void withdrawCash(double withdrawalAmount);
    }

    // Waiting for a card
    static class NoCardState implements State {
        private final ATMContext atm;

        NoCardState(ATMContext atm) {
            this.atm = atm;
        }

        @Override
        public void insertCard() {
            System.out.println("Card inserted. Please enter your PIN.");
            atm.currentState = atm.hasCardState;
        }

        @Override
        public void ejectCard() {
            System.out.println("No card to eject.");
        }

        @Override
        public void enterPin(int enteredPin) {
            System.out.println("Insert a card first.");
        }

        @Override
        public void withdrawCash(double withdrawalAmount) {
            System.out.println("Insert a card first.");
        }
    }

    // Card is in, PIN not verified yet
    static class HasCardState implements State {
        private final ATMContext atm;

        HasCardState(ATMContext atm) {
            this.atm = atm;
        }

        @Override
        public void insertCard() {
            System.out.println("A card is already inserted.");
        }

        @Override
        public void ejectCard() {
            System.out.println("Card ejected.");
            atm.currentState = atm.noCardState;
        }

        // Correct PIN authorizes; wrong PIN ejects the card
        @Override
        public void enterPin(int enteredPin) {
            if (enteredPin == atm.correctPin) {
                System.out.println("PIN correct. You may withdraw cash.");
                atm.currentState = atm.authorizedState;
            } else {
                System.out.println("Wrong PIN. Card ejected.");
                atm.currentState = atm.noCardState;
            }
        }

        @Override
        public void withdrawCash(double withdrawalAmount) {
            System.out.println("Enter your PIN first.");
        }
    }

    // PIN verified: cash can be withdrawn
    static class AuthorizedState implements State {
        private final ATMContext atm;

        AuthorizedState(ATMContext atm) {
            this.atm = atm;
        }

        @Override
        public void insertCard() {
            System.out.println("A card is already inserted.");
        }

        @Override
        public void ejectCard() {
            System.out.println("Card ejected. Thank you!");
            atm.currentState = atm.noCardState;
        }

        @Override
        public void enterPin(int enteredPin) {
            System.out.println("PIN already verified.");
        }

        @Override
        public void withdrawCash(double withdrawalAmount) {
            if (withdrawalAmount <= 0) {
                System.out.println("Enter a valid amount.");
            } else if (withdrawalAmount > atm.accountBalance) {
                System.out.println("Insufficient balance. Available: Rs. " + atm.accountBalance);
            } else {
                atm.accountBalance -= withdrawalAmount;
                System.out.println("Dispensed Rs. " + withdrawalAmount + ". Remaining: Rs. " + atm.accountBalance);
            }
        }
    }

    // Holds the current state and passes every action to it
    static class ATMContext {
        private final State noCardState = new NoCardState(this);
        private final State hasCardState = new HasCardState(this);
        private final State authorizedState = new AuthorizedState(this);

        // The ATM starts without a card
        private State currentState = noCardState;
        private final int correctPin;
        private double accountBalance;

        ATMContext(int correctPin, double accountBalance) {
            this.correctPin = correctPin;
            this.accountBalance = accountBalance;
        }

        // Each action is handled by the current state
        void insertCard() {
            currentState.insertCard();
        }

        void ejectCard() {
            currentState.ejectCard();
        }

        void enterPin(int enteredPin) {
            currentState.enterPin(enteredPin);
        }

        void withdrawCash(double withdrawalAmount) {
            currentState.withdrawCash(withdrawalAmount);
        }
    }

    public static void main(String[] args) {
        ATMContext atm = new ATMContext(1234, 10000);

        // Actions in the wrong order are refused
        atm.withdrawCash(500);
        atm.insertCard();
        atm.withdrawCash(500);

        // Wrong PIN ejects the card
        atm.enterPin(1111);

        // Correct flow
        atm.insertCard();
        atm.enterPin(1234);
        atm.withdrawCash(2500);
        atm.withdrawCash(50000);
        atm.ejectCard();
    }
}