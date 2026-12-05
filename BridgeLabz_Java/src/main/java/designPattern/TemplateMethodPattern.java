package designPattern;

/*
 * 22. Template Method Pattern
 *
 * Fix the skeleton of an algorithm in a base class and let subclasses change
 * individual steps without changing the overall order.
 *  1. Create abstract OrderProcess class.
 *  2. Define template method.
 *  3. Create subclasses overriding steps.
 *  4. Execute template method.
 */
public class TemplateMethodPattern {

    // Defines the fixed order of steps; subclasses fill in the details
    static abstract class OrderProcess {

        // Template method: final so the order of steps cannot change
        final void processOrder() {
            selectProduct();
            makePayment();
            // Optional step controlled by a hook
            if (isGiftWrapRequired()) {
                System.out.println("Gift wrapping the product");
            }
            deliverOrder();
            System.out.println("Order complete\n");
        }

        abstract void selectProduct();

        abstract void makePayment();

        abstract void deliverOrder();

        // Hook: subclasses may override it, but do not have to
        boolean isGiftWrapRequired() {
            return false;
        }
    }

    static class OnlineOrder extends OrderProcess {
        @Override
        void selectProduct() {
            System.out.println("Customer adds a product to the online cart");
        }

        @Override
        void makePayment() {
            System.out.println("Customer pays online by UPI");
        }

        @Override
        void deliverOrder() {
            System.out.println("Product shipped to the customer's address");
        }

        // Online orders get gift wrap
        @Override
        boolean isGiftWrapRequired() {
            return true;
        }
    }

    static class StoreOrder extends OrderProcess {
        @Override
        void selectProduct() {
            System.out.println("Customer picks a product from the shelf");
        }

        @Override
        void makePayment() {
            System.out.println("Customer pays at the counter");
        }

        @Override
        void deliverOrder() {
            System.out.println("Customer takes the product home");
        }
    }

    public static void main(String[] args) {
        // Same template method, different steps
        System.out.println("--- Online order ---");
        new OnlineOrder().processOrder();

        System.out.println("--- Store order ---");
        new StoreOrder().processOrder();
    }
}