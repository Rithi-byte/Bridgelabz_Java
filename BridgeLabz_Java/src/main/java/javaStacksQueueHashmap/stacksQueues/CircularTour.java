package javaStacksQueueHashmap.stacksQueues;

import java.util.Scanner;

/*
 * Circular Tour (Gas Station Problem)
 *
 * There are N petrol pumps arranged in a circle. For each pump you are given:
 *   1. The amount of petrol that pump provides.
 *   2. The distance from that pump to the next pump.
 * A truck with an empty tank uses 1 unit of petrol per unit of distance.
 * Find the index of the first petrol pump from which the truck can complete
 * the full circle and return to the same pump.
 * If no such pump exists, return -1.
 * Solve it using:
 *   1. Brute Force approach
 *   2. Greedy approach in O(n) time
 */
public class CircularTour {

    // 1. Brute force: try every pump as the starting point
    public static int tourBruteForce(int[] petrol, int[] distance) {
        int n = petrol.length;

        for (int start = 0; start < n; start++) {
            int tank = 0;
            boolean completed = true;

            // drive through all n pumps going around the circle
            for (int k = 0; k < n; k++) {
                int i = (start + k) % n;               // % n wraps back to pump 0
                tank += petrol[i] - distance[i];       // fill up, then drive to the next pump
                if (tank < 0) {                        // ran out of petrol on the way
                    completed = false;
                    break;
                }
            }
            if (completed) return start;
        }
        return -1;                                     // no starting pump works
    }

    // 2. Greedy: a single pass
    public static int tour(int[] petrol, int[] distance) {

        int n = petrol.length;

        int start = 0;          // current candidate starting pump
        int balance = 0;        // petrol left in the tank since 'start'
        int totalSurplus = 0;   // total petrol minus total distance for the whole circle

        for (int i = 0; i < n; i++) {

            int surplus = petrol[i] - distance[i];     // gain or loss at pump i

            balance += surplus;
            totalSurplus += surplus;

            // tank went negative, so no pump from 'start' to i can be the answer
            if (balance < 0) {
                start = i + 1;  // try starting from the next pump
                balance = 0;    // begin again with an empty tank
            }
        }

        // the circle is impossible if total petrol is less than total distance
        if (totalSurplus < 0)
            return -1;

        return start;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // read the number of pumps and make sure it is positive
        System.out.print("Enter number of petrol pumps: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Number of pumps must be positive.");
            sc.close();
            return;
        }

        int[] petrol = new int[n];
        int[] distance = new int[n];

        // read the petrol and distance for each pump
        for (int i = 0; i < n; i++) {
            System.out.print("Pump " + i + " -> petrol: ");
            petrol[i] = sc.nextInt();
            System.out.print("Pump " + i + " -> distance to next pump: ");
            distance[i] = sc.nextInt();
        }

        int brute = tourBruteForce(petrol, distance);
        int greedy = tour(petrol, distance);

        System.out.println("\nBrute force start : " + brute);
        System.out.println("Greedy start      : " + greedy);

        // print a readable result
        if (greedy == -1)
            System.out.println("The truck cannot complete the circular tour.");
        else
            System.out.println("Start from pump " + greedy + " to complete the tour.");

        sc.close();
    }
}