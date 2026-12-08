package treeAndGraph;

import java.util.*;

/*
 * Dijkstra's Shortest Path Algorithm
 *
 * Read a weighted graph with V vertices and E edges (each edge: u v weight).
 * The user chooses whether the graph is directed or undirected.
 * Weights must not be negative.
 * Using Dijkstra's algorithm with a PriorityQueue, display for every vertex:
 *   1. The shortest distance from the source
 *   2. The path taken
 * If a vertex cannot be reached, display "unreachable".
 */
public class DijkstraShortestPath {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int v = sc.nextInt();
        System.out.print("Enter number of edges: ");
        int e = sc.nextInt();
        System.out.print("Directed graph? (y/n): ");
        boolean directed = sc.next().equalsIgnoreCase("y");

        // graph.get(u) holds {neighbour, weight} pairs
        List<List<int[]>> graph = new ArrayList<>();
        for (int i = 0; i < v; i++) graph.add(new ArrayList<>());

        System.out.println("Enter " + e + " edges (u v weight):");
        for (int i = 0; i < e; i++) {
            int a = sc.nextInt(), b = sc.nextInt(), w = sc.nextInt();
            if (w < 0) {
                System.out.println("Negative weight not allowed, edge skipped");
                continue;
            }
            graph.get(a).add(new int[]{b, w});
            if (!directed) graph.get(b).add(new int[]{a, w});
        }

        System.out.print("Enter source vertex: ");
        int src = sc.nextInt();

        int[] dist = new int[v];
        int[] parent = new int[v];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        dist[src] = 0;

        // min heap of {vertex, distance}: always process the closest vertex next
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(x -> x[1]));
        pq.add(new int[]{src, 0});

        while (!pq.isEmpty()) {
            int[] top = pq.poll();
            int u = top[0];
            if (top[1] > dist[u]) continue;            // old entry, a shorter path was already found
            for (int[] edge : graph.get(u)) {
                int next = edge[0], w = edge[1];
                if (dist[u] + w < dist[next]) {        // relax the edge
                    dist[next] = dist[u] + w;
                    parent[next] = u;
                    pq.add(new int[]{next, dist[next]});
                }
            }
        }

        System.out.println("\nVertex | Distance | Path");
        for (int i = 0; i < v; i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                System.out.printf("%-6d | %-8s | -%n", i, "unreachable");
                continue;
            }
            LinkedList<Integer> path = new LinkedList<>();
            for (int cur = i; cur != -1; cur = parent[cur]) path.addFirst(cur);
            System.out.printf("%-6d | %-8d | %s%n", i, dist[i], path);
        }

        sc.close();
    }
}