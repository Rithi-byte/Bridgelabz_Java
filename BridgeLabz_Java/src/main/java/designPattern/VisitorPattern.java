package designPattern;

/*
 * 23. Visitor Pattern
 *
 * Add a new operation to a group of classes without changing those classes.
 * Price rules live in a visitor, so new rules need no change to Book or Electronics.
 *  1. Create Item interface.
 *  2. Create Book and Electronics classes.
 *  3. Create Visitor interface.
 *  4. Implement PriceCalculatorVisitor.
 *  5. Accept visitor in items.
 */
public class VisitorPattern {

    // Every item lets a visitor in
    interface Item {
        double accept(Visitor itemVisitor);
    }

    // One visit method per item type
    interface Visitor {
        double visit(Book book);
        double visit(Electronics electronics);
    }

    static class Book implements Item {
        private final String bookTitle;
        private final double basePrice;

        Book(String bookTitle, double basePrice) {
            this.bookTitle = bookTitle;
            this.basePrice = basePrice;
        }

        // Double dispatch: calls the visit method meant for Book
        @Override
        public double accept(Visitor itemVisitor) {
            return itemVisitor.visit(this);
        }
    }

    static class Electronics implements Item {
        private final String productName;
        private final double basePrice;

        Electronics(String productName, double basePrice) {
            this.productName = productName;
            this.basePrice = basePrice;
        }

        // Double dispatch: calls the visit method meant for Electronics
        @Override
        public double accept(Visitor itemVisitor) {
            return itemVisitor.visit(this);
        }
    }

    // Price rules live here, not inside the item classes
    static class PriceCalculatorVisitor implements Visitor {

        // Books get a 5% discount
        @Override
        public double visit(Book book) {
            double finalPrice = book.basePrice * 0.95;
            System.out.printf("Book: %-20s base %8.2f -> final %8.2f (5%% off)%n",
                    book.bookTitle, book.basePrice, finalPrice);
            return finalPrice;
        }

        // Electronics get 18% GST added
        @Override
        public double visit(Electronics electronics) {
            double finalPrice = electronics.basePrice * 1.18;
            System.out.printf("Electronics: %-13s base %8.2f -> final %8.2f (+18%% GST)%n",
                    electronics.productName, electronics.basePrice, finalPrice);
            return finalPrice;
        }
    }

    public static void main(String[] args) {
        Item[] shoppingCart = {
                new Book("Clean Code", 650),
                new Book("Wings of Fire", 199),
                new Electronics("Headphones", 2000),
                new Electronics("Smartwatch", 4500)
        };

        Visitor priceCalculator = new PriceCalculatorVisitor();
        double cartTotal = 0;

        // Each item accepts the visitor, which applies the right price rule
        for (Item cartItem : shoppingCart) {
            cartTotal += cartItem.accept(priceCalculator);
        }
        System.out.printf("%nCart total: Rs. %.2f%n", cartTotal);
    }
}