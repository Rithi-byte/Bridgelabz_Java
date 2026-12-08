package heapsAndPriorityQueue;

import java.util.PriorityQueue;
import java.util.Scanner;

/*
 * Connect Ropes with Minimum Cost
 *
 * Given N ropes of different lengths, connect them into one rope.
 * The cost of connecting two ropes is equal to the sum of their lengths.
 * Find the minimum total cost to connect all the ropes, and display every
 * connection step with its cost.
 */
public class ConnectRopesMinCost {

    static long minCost(int[] ropes) {
        PriorityQueue<Long> pq = new PriorityQueue<>();
        for (int r : ropes) pq.offer((long) r);

        long total = 0;
        int step = 1;
        // always join the two shortest ropes
        while (pq.size() > 1) {
            long a = pq.poll(), b = pq.poll();
            long joined = a + b;
            total += joined;
            System.out.println("  Step " + step++ + ": " + a + " + " + b + " = " + joined
                    + "  (total cost " + total + ")");
            pq.offer(joined);                 // the joined rope goes back into the heap
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of ropes: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Number of ropes must be positive.");
            sc.close();
            return;
        }

        int[] ropes = new int[n];
        System.out.println("Enter " + n + " rope lengths:");
        for (int i = 0; i < n; i++) {
            ropes[i] = sc.nextInt();
            if (ropes[i] <= 0) {
                System.out.println("Rope length must be positive.");
                sc.close();
                return;
            }
        }

        if (n == 1) {
            System.out.println("Only one rope, so the cost is 0");
        } else {
            System.out.println("\nConnecting ropes:");
            System.out.println("Minimum total cost: " + minCost(ropes));
        }

        sc.close();
    }
}