package dynamicGreedy;

import java.util.*;

/*
 * Fractional Knapsack Problem (Greedy)
 *
 * Given N items, each with a value and a weight, and a knapsack with capacity W,
 * maximize the total value in the knapsack. Items CAN be broken into fractions.
 *   1. Use the greedy strategy: take items in decreasing order of value/weight ratio.
 *   2. Display how much of each item is taken (full or fraction) and the total value.
 */
public class FractionalKnapsack {

    static class Item {
        int id;
        double value, weight;
        Item(int id, double value, double weight) {
            this.id = id;
            this.value = value;
            this.weight = weight;
        }
        double ratio() { return value / weight; }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();
        List<Item> items = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            System.out.print("Item " + i + " (value weight): ");
            double v = sc.nextDouble(), w = sc.nextDouble();
            if (w <= 0) {
                System.out.println("Weight must be positive, skipped");
                continue;
            }
            items.add(new Item(i, v, w));
        }
        System.out.print("Enter knapsack capacity: ");
        double capacity = sc.nextDouble();

        // best value per unit of weight first
        items.sort((a, b) -> Double.compare(b.ratio(), a.ratio()));

        double total = 0, remaining = capacity;
        System.out.println("\nItem | Ratio  | Taken");
        for (Item it : items) {
            if (remaining <= 0) break;
            double take = Math.min(it.weight, remaining);       // the whole item, or as much as fits
            total += take * it.ratio();
            remaining -= take;
            String taken = take == it.weight ? "full (" + it.weight + ")"
                    : String.format("%.2f of %.2f", take, it.weight);
            System.out.printf("%-4d | %-6.2f | %s%n", it.id, it.ratio(), taken);
        }

        System.out.printf("%nMaximum value: %.2f%n", total);

        sc.close();
    }
}