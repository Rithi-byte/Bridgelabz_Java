package lambdaExpression;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.function.BiFunction;
import java.util.function.Function;

/*
Shopping Bill with Discount Strategies Using Lambdas
Read N items with their price and quantity from the user.
Use a BiFunction to calculate each item's total from price and quantity.
Store the coupon strategies NONE, FLAT100, SAVE10 and BIG50 as Function lambdas in a map.
Apply the coupon entered by the user and then 18% GST using andThen(), and print the final bill.
BIG50 gives 50% off only when the subtotal is at least 2000.
*/
public class DiscountStrategyLambda {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // BiFunction takes two inputs (price, quantity) and returns one result
        BiFunction<Double, Integer, Double> itemTotal = (price, qty) -> price * qty;

        // each coupon code is a different strategy implemented as a lambda
        Map<String, Function<Double, Double>> coupons = new LinkedHashMap<>();
        coupons.put("NONE", amount -> amount);
        coupons.put("FLAT100", amount -> Math.max(0, amount - 100));
        coupons.put("SAVE10", amount -> amount * 0.90);
        coupons.put("BIG50", amount -> amount >= 2000 ? amount * 0.50 : amount);

        Function<Double, Double> addGst = amount -> amount * 1.18;

        System.out.print("How many items? ");
        int n = readIntInRange(sc, 1, 100);

        double subtotal = 0;
        for (int i = 1; i <= n; i++) {
            System.out.print("Item " + i + " price: ");
            double price = readPositiveDouble(sc);
            System.out.print("Item " + i + " quantity: ");
            int qty = readIntInRange(sc, 1, 1000);
            subtotal += itemTotal.apply(price, qty);
        }

        System.out.print("Enter coupon " + coupons.keySet() + ": ");
        String code = sc.nextLine().trim().toUpperCase();
        while (!coupons.containsKey(code)) {
            System.out.print("Invalid coupon. Enter one of " + coupons.keySet() + ": ");
            code = sc.nextLine().trim().toUpperCase();
        }

        // andThen chains the discount first and GST second
        Function<Double, Double> billing = coupons.get(code).andThen(addGst);
        double afterDiscount = coupons.get(code).apply(subtotal);

        System.out.printf("Subtotal       : %.2f%n", subtotal);
        System.out.printf("After %-8s : %.2f%n", code, afterDiscount);
        System.out.printf("Final (+18%% GST): %.2f%n", billing.apply(subtotal));
        sc.close();
    }

    // keeps asking until a positive decimal number is entered
    private static double readPositiveDouble(Scanner sc) {
        while (true) {
            try {
                double value = Double.parseDouble(sc.nextLine().trim());
                if (value > 0) return value;
            } catch (NumberFormatException ignored) { }
            System.out.print("Enter a positive number: ");
        }
    }

    // keeps asking until a number within the range is entered
    private static int readIntInRange(Scanner sc, int min, int max) {
        while (true) {
            String line = sc.nextLine().trim();
            if (line.matches("-?\\d{1,9}")) {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) return value;
            }
            System.out.print("Enter a number between " + min + " and " + max + ": ");
        }
    }
}