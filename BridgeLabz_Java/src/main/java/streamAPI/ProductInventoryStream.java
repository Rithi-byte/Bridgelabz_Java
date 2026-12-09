package streamAPI;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.stream.Collectors;

/*
Product Inventory Report Using Streams
Read the name, category, price and quantity of N products from the user.
Using streams, display:
the total inventory value, the products with low stock (quantity less than 5),
the number of products and the total value per category, the top 3 most expensive products,
and a map of product name to price using Collectors.toMap().
*/
class Product {
    private final String name;
    private final String category;
    private final double price;
    private final int quantity;

    Product(String name, String category, double price, int quantity) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    // value of all units of this product in stock
    public double getStockValue() { return price * quantity; }
}

public class ProductInventoryStream {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Product> products = new ArrayList<>();

        System.out.print("How many products? ");
        int n = readIntInRange(sc, 1, 1000);

        for (int i = 1; i <= n; i++) {
            System.out.print("Product " + i + " name: ");
            String name = readNonEmpty(sc);
            System.out.print("Product " + i + " category: ");
            String category = readNonEmpty(sc);
            System.out.print("Product " + i + " price: ");
            double price = readPositiveDouble(sc);
            System.out.print("Product " + i + " quantity: ");
            int qty = readIntInRange(sc, 0, 100000);
            products.add(new Product(name, category, price, qty));
        }

        // mapToDouble + sum adds up the stock value of every product
        double totalValue = products.stream().mapToDouble(Product::getStockValue).sum();

        List<String> lowStock = products.stream()
                .filter(p -> p.getQuantity() < 5)
                .map(Product::getName)
                .collect(Collectors.toList());

        Map<String, Long> countByCategory = products.stream()
                .collect(Collectors.groupingBy(Product::getCategory, TreeMap::new, Collectors.counting()));

        Map<String, Double> valueByCategory = products.stream()
                .collect(Collectors.groupingBy(Product::getCategory, TreeMap::new,
                        Collectors.summingDouble(Product::getStockValue)));

        // sort by price descending and keep only the first 3
        List<Product> top3 = products.stream()
                .sorted(Comparator.comparingDouble(Product::getPrice).reversed())
                .limit(3)
                .collect(Collectors.toList());

        // toMap(key, value, merge for duplicate keys, map type that keeps insertion order)
        Map<String, Double> priceMap = products.stream()
                .collect(Collectors.toMap(Product::getName, Product::getPrice, (a, b) -> a, LinkedHashMap::new));

        System.out.printf("%nTotal inventory value: %.2f%n", totalValue);
        System.out.println("Low stock (< 5): " + lowStock);
        System.out.println("By category:");
        countByCategory.forEach((cat, count) ->
                System.out.printf(" %s -> %d products, value %.2f%n", cat, count, valueByCategory.get(cat)));
        System.out.println("Top 3 most expensive:");
        top3.forEach(p -> System.out.printf(" %s -> %.2f%n", p.getName(), p.getPrice()));
        System.out.println("Price map: " + priceMap);
        sc.close();
    }

    // keeps asking until a non-empty value is entered
    private static String readNonEmpty(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            if (!line.isEmpty()) return line;
            System.out.print("Value cannot be empty: ");
        }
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