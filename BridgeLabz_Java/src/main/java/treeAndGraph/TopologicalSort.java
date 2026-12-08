package treeAndGraph;

import java.util.*;

/*
 * Topological Sort (Task Ordering)
 *
 * There are V tasks numbered 0 to V-1 and E dependencies. A dependency "u v"
 * means task u must be completed before task v.
 * Using Kahn's algorithm (BFS with in-degrees):
 *   1. Display the in-degree of every task.
 *   2. Display a valid order in which all tasks can be completed
 *      (when several tasks are ready, pick the smallest number first).
 *   3. If the dependencies contain a cycle, display that no valid order exists.
 */
public class TopologicalSort {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of tasks: ");
        int v = sc.nextInt();
        System.out.print("Enter number of dependencies: ");
        int e = sc.nextInt();

        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < v; i++) graph.add(new ArrayList<>());
        int[] indegree = new int[v];                 // number of tasks that must come before

        System.out.println("Enter " + e + " dependencies (u v = u before v):");
        for (int i = 0; i < e; i++) {
            int a = sc.nextInt(), b = sc.nextInt();
            graph.get(a).add(b);
            indegree[b]++;
        }

        System.out.println("\nIn-degrees: " + Arrays.toString(indegree));

        // tasks with no remaining dependencies are ready (smallest number first)
        PriorityQueue<Integer> ready = new PriorityQueue<>();
        for (int i = 0; i < v; i++) if (indegree[i] == 0) ready.add(i);

        List<Integer> order = new ArrayList<>();
        while (!ready.isEmpty()) {
            int u = ready.poll();
            order.add(u);
            for (int next : graph.get(u)) {
                if (--indegree[next] == 0) ready.add(next);   // all of its dependencies are done
            }
        }

        if (order.size() < v) {
            System.out.println("Cycle detected - no valid order exists.");
        } else {
            System.out.println("Task order: " + order);
        }

        sc.close();
    }
}