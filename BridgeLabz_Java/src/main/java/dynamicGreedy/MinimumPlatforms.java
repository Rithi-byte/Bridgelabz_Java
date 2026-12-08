package dynamicGreedy;

import java.util.*;

/*
 * Minimum Number of Railway Platforms (Greedy)
 *
 * Given the arrival and departure times of N trains at a station (in 24-hour
 * HHMM format, for example 930 for 9:30), find the minimum number of platforms
 * needed so that no train has to wait.
 * A train that arrives at the same time another departs needs a separate platform.
 *   1. Sort the arrival and departure times separately.
 *   2. Walk through both lists with two pointers, tracking platforms in use.
 *   3. Display the minimum platforms required and the time when that peak occurs.
 */
public class MinimumPlatforms {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of trains: ");
        int n = sc.nextInt();
        int[] arr = new int[n], dep = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Train " + (i + 1) + " (arrival departure): ");
            arr[i] = sc.nextInt();
            dep[i] = sc.nextInt();
            if (dep[i] < arr[i]) {
                System.out.println("Departure cannot be before arrival.");
                sc.close();
                return;
            }
        }

        Arrays.sort(arr);
        Arrays.sort(dep);

        int i = 0, j = 0, inUse = 0, maxPlatforms = 0, peakTime = 0;
        while (i < n) {
            if (arr[i] <= dep[j]) {        // a train arrives before (or as) the next one leaves
                inUse++;
                if (inUse > maxPlatforms) {
                    maxPlatforms = inUse;
                    peakTime = arr[i];
                }
                i++;
            } else {                       // a train leaves and frees a platform
                inUse--;
                j++;
            }
        }

        System.out.println("\nMinimum platforms required: " + maxPlatforms);
        System.out.printf("Peak first reached at: %02d:%02d%n", peakTime / 100, peakTime % 100);

        sc.close();
    }
}