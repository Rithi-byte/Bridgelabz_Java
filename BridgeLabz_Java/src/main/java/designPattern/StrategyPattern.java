package designPattern;

/*
 * 21. Strategy Pattern
 *
 * Define a family of algorithms, put each in its own class, and choose one at runtime.
 *  1. Create PaymentStrategy interface.
 *  2. Implement CashPayment, CardPayment, UPIPayment.
 *  3. Create PaymentContext.
 *  4. Select strategy at runtime.
 */
public class StrategyPattern {

    // Each payment method is an interchangeable strategy
    interface PaymentStrategy {
        void pay(double amount);
    }

    static class CashPayment implements PaymentStrategy {
        @Override
        public void pay(double amount) {
            System.out.println("Paid Rs. " + amount + " in cash");
        }
    }

    static class CardPayment implements PaymentStrategy {
        private final String cardNumber;
        private final String cardHolderName;

        CardPayment(String cardNumber, String cardHolderName) {
            this.cardNumber = cardNumber;
            this.cardHolderName = cardHolderName;
        }

        // Shows only the last 4 digits
        @Override
        public void pay(double amount) {
            String maskedCardNumber = "XXXX-XXXX-XXXX-" + cardNumber.substring(cardNumber.length() - 4);
            System.out.println("Paid Rs. " + amount + " by card " + maskedCardNumber + " (" + cardHolderName + ")");
        }
    }

    static class UPIPayment implements PaymentStrategy {
        private final String upiId;

        UPIPayment(String upiId) {
            this.upiId = upiId;
        }

        @Override
        public void pay(double amount) {
            System.out.println("Paid Rs. " + amount + " via UPI from " + upiId);
        }
    }

    // Uses whichever strategy is currently set
    static class PaymentContext {
        private PaymentStrategy paymentStrategy;

        // The strategy can be swapped at runtime
        void setPaymentStrategy(PaymentStrategy paymentStrategy) {
            this.paymentStrategy = paymentStrategy;
        }

        void checkout(double billAmount) {
            if (paymentStrategy == null) {
                System.out.println("Please choose a payment method first");
                return;
            }
            paymentStrategy.pay(billAmount);
        }
    }

    public static void main(String[] args) {
        PaymentContext shoppingCart = new PaymentContext();

        // No strategy chosen yet
        shoppingCart.checkout(500);

        // Switch strategies without changing PaymentContext
        shoppingCart.setPaymentStrategy(new CashPayment());
        shoppingCart.checkout(500);

        shoppingCart.setPaymentStrategy(new CardPayment("4111111111111111", "Rithika S"));
        shoppingCart.checkout(1299.50);

        shoppingCart.setPaymentStrategy(new UPIPayment("rithika@okbank"));
        shoppingCart.checkout(250);
    }
}