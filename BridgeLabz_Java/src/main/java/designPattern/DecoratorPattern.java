package designPattern;

/*
 * 9. Decorator Pattern
 *
 * Add new behaviour to an object at runtime by wrapping it, without changing its class.
 *  1. Create Coffee interface with cost().
 *  2. Implement SimpleCoffee.
 *  3. Create abstract CoffeeDecorator.
 *  4. Create MilkDecorator and SugarDecorator.
 *  5. Wrap coffee object dynamically.
 */
public class DecoratorPattern {

    // Common type for plain and decorated coffee
    interface Coffee {
        double cost();
        String getDescription();
    }

    // The base object that decorators wrap
    static class SimpleCoffee implements Coffee {
        @Override
        public double cost() {
            return 50.0;
        }

        @Override
        public String getDescription() {
            return "Simple coffee";
        }
    }

    // Base decorator: holds the wrapped coffee and passes calls through
    static abstract class CoffeeDecorator implements Coffee {
        protected final Coffee wrappedCoffee;

        CoffeeDecorator(Coffee wrappedCoffee) {
            this.wrappedCoffee = wrappedCoffee;
        }

        @Override
        public double cost() {
            return wrappedCoffee.cost();
        }

        @Override
        public String getDescription() {
            return wrappedCoffee.getDescription();
        }
    }

    // Adds milk on top of whatever it wraps
    static class MilkDecorator extends CoffeeDecorator {
        MilkDecorator(Coffee wrappedCoffee) {
            super(wrappedCoffee);
        }

        @Override
        public double cost() {
            return wrappedCoffee.cost() + 15.0;
        }

        @Override
        public String getDescription() {
            return wrappedCoffee.getDescription() + ", milk";
        }
    }

    // Adds sugar on top of whatever it wraps
    static class SugarDecorator extends CoffeeDecorator {
        SugarDecorator(Coffee wrappedCoffee) {
            super(wrappedCoffee);
        }

        @Override
        public double cost() {
            return wrappedCoffee.cost() + 5.0;
        }

        @Override
        public String getDescription() {
            return wrappedCoffee.getDescription() + ", sugar";
        }
    }

    // Prints the description and price of any coffee
    private static void printOrder(Coffee orderedCoffee) {
        System.out.printf("%-40s Rs. %.2f%n", orderedCoffee.getDescription(), orderedCoffee.cost());
    }

    public static void main(String[] args) {
        printOrder(new SimpleCoffee());
        printOrder(new MilkDecorator(new SimpleCoffee()));
        printOrder(new SugarDecorator(new MilkDecorator(new SimpleCoffee())));
        // Decorators can be stacked more than once
        printOrder(new MilkDecorator(new MilkDecorator(new SugarDecorator(new SimpleCoffee()))));
    }
}