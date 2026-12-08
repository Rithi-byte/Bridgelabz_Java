package heapsAndPriorityQueue;

import java.util.*;

/*
 * K Closest Points to the Origin
 *
 * Given N points on a 2D plane (x, y) and a number K, find the K points closest
 * to the origin (0, 0) using a PriorityQueue.
 * Display the points in order from closest to farthest along with their distance.
 */
public class KClosestPoints {

    // squared distance is enough for comparing, so we avoid sqrt here
    static long distSq(int[] p) {
        return (long) p[0] * p[0] + (long) p[1] * p[1];
    }

    static List<int[]> kClosest(int[][] points, int k) {
        // max heap by distance, so the farthest of the K points is on top
        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (a, b) -> Long.compare(distSq(b), distSq(a)));

        for (int[] p : points) {
            pq.offer(p);
            if (pq.size() > k) pq.poll();         // drop the farthest point
        }

        List<int[]> result = new ArrayList<>(pq);
        result.sort(Comparator.comparingLong(KClosestPoints::distSq)); // closest first
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of points: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Number of points must be positive.");
            sc.close();
            return;
        }

        int[][] points = new int[n][2];
        for (int i = 0; i < n; i++) {
            System.out.print("Point " + (i + 1) + " (x y): ");
            points[i][0] = sc.nextInt();
            points[i][1] = sc.nextInt();
        }

        System.out.print("Enter K: ");
        int k = sc.nextInt();
        if (k < 1 || k > n) {
            System.out.println("Invalid K. It must be between 1 and " + n + ".");
            sc.close();
            return;
        }

        System.out.println("\n" + k + " closest points to origin:");
        for (int[] p : kClosest(points, k)) {
            System.out.printf("  (%d, %d) -> distance %.2f%n", p[0], p[1], Math.sqrt(distSq(p)));
        }

        sc.close();
    }
}