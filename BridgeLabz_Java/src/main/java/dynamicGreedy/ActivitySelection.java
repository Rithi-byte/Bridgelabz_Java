package dynamicGreedy;

import java.util.*;

/*
 * Activity Selection Problem (Greedy)
 *
 * Given N activities, each with a name, start time and end time, select the
 * maximum number of activities that can be done by one person, who can work on
 * only one activity at a time.
 * An activity can start at the same time the previous one ends.
 *   1. Use the greedy strategy: always pick the activity that finishes earliest.
 *   2. Display the selected activities and their count.
 */
public class ActivitySelection {

    static class Activity {
        String name;
        int start, end;
        Activity(String name, int start, int end) {
            this.name = name;
            this.start = start;
            this.end = end;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of activities: ");
        int n = sc.nextInt();
        List<Activity> list = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            System.out.print("Activity " + i + " (name start end): ");
            String name = sc.next();
            int s = sc.nextInt(), e = sc.nextInt();
            if (e < s) {
                System.out.println("End time cannot be before start time, skipped");
                continue;
            }
            list.add(new Activity(name, s, e));
        }

        // greedy choice: the activity that ends first leaves the most time for the rest
        list.sort(Comparator.comparingInt(a -> a.end));

        List<Activity> selected = new ArrayList<>();
        int lastEnd = Integer.MIN_VALUE;
        for (Activity a : list) {
            if (a.start >= lastEnd) {              // doesn't overlap the last chosen activity
                selected.add(a);
                lastEnd = a.end;
            }
        }

        System.out.println("\nSelected activities:");
        for (Activity a : selected) System.out.println("  " + a.name + " (" + a.start + " - " + a.end + ")");
        System.out.println("Maximum activities: " + selected.size());

        sc.close();
    }
}