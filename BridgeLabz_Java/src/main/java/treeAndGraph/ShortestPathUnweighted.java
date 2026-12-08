package treeAndGraph;

import java.util.*;

/*
 * Shortest Path in an Unweighted Graph
 *
 * Read an undirected, unweighted graph with V vertices and E edges.
 * Using BFS from a source vertex:
 *   1. Display the shortest distance (number of edges) from the source to every vertex.
 *   2. Read a destination vertex and display the shortest path from the source to it.
 * If a vertex cannot be reached, display "unreachable".
 */
public class ShortestPathUnweighted {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int v = sc.nextInt();
        System.out.print("Enter number of edges: ");
        int e = sc.nextInt();

        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < v; i++) graph.add(new ArrayList<>());
        System.out.println("Enter " + e + " edges (u v):");
        for (int i = 0; i < e; i++) {
            int a = sc.nextInt(), b = sc.nextInt();
            graph.get(a).add(b);
            graph.get(b).add(a);
        }

        System.out.print("Enter source: ");
        int src = sc.nextInt();
        System.out.print("Enter destination: ");
        int dest = sc.nextInt();

        int[] dist = new int[v];
        int[] parent = new int[v];
        Arrays.fill(dist, -1);                 // -1 = not reached yet
        Arrays.fill(parent, -1);

        // BFS reaches vertices in order of distance, so the first visit is the shortest
        Queue<Integer> q = new LinkedList<>();
        q.add(src);
        dist[src] = 0;
        while (!q.isEmpty()) {
            int u = q.poll();
            for (int next : graph.get(u)) {
                if (dist[next] == -1) {
                    dist[next] = dist[u] + 1;
                    parent[next] = u;          // remember how we got here
                    q.add(next);
                }
            }
        }

        System.out.println("\nDistances from " + src + ":");
        for (int i = 0; i < v; i++) {
            System.out.println("  to " + i + " : " + (dist[i] == -1 ? "unreachable" : dist[i]));
        }

        if (dist[dest] == -1) {
            System.out.println("No path from " + src + " to " + dest);
        } else {
            // follow the parents back from dest, then reverse
            LinkedList<Integer> path = new LinkedList<>();
            for (int cur = dest; cur != -1; cur = parent[cur]) path.addFirst(cur);
            System.out.println("Shortest path " + src + " -> " + dest + " : " + path + " (" + dist[dest] + " edges)");
        }

        sc.close();
    }
}