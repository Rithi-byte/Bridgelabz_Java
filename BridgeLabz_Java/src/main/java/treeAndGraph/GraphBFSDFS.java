package treeAndGraph;

import java.util.*;

/*
 * Graph Traversal - BFS and DFS
 *
 * Read a graph with V vertices (numbered 0 to V-1) and E edges from the user.
 * The user chooses whether the graph is directed or undirected.
 *   1. Store the graph using an adjacency list.
 *   2. Display the adjacency list.
 *   3. Display the Breadth First Search (BFS) order from a source vertex.
 *   4. Display the Depth First Search (DFS) order from the same source.
 *   5. Display the vertices that cannot be reached from the source.
 */
public class GraphBFSDFS {

    static List<List<Integer>> graph = new ArrayList<>();

    static List<Integer> bfs(int src, int v) {
        List<Integer> order = new ArrayList<>();
        boolean[] visited = new boolean[v];
        Queue<Integer> q = new LinkedList<>();
        q.add(src);
        visited[src] = true;
        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);
            for (int next : graph.get(u)) {
                if (!visited[next]) {          // mark when added so it's never queued twice
                    visited[next] = true;
                    q.add(next);
                }
            }
        }
        return order;
    }

    static void dfs(int u, boolean[] visited, List<Integer> order) {
        visited[u] = true;
        order.add(u);
        for (int next : graph.get(u)) {
            if (!visited[next]) dfs(next, visited, order);   // go as deep as possible first
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int v = sc.nextInt();
        System.out.print("Enter number of edges: ");
        int e = sc.nextInt();
        System.out.print("Directed graph? (y/n): ");
        boolean directed = sc.next().equalsIgnoreCase("y");

        for (int i = 0; i < v; i++) graph.add(new ArrayList<>());

        System.out.println("Enter " + e + " edges (u v):");
        for (int i = 0; i < e; i++) {
            int a = sc.nextInt(), b = sc.nextInt();
            if (a < 0 || a >= v || b < 0 || b >= v) {
                System.out.println("Invalid edge " + a + " " + b + ", skipped");
                continue;
            }
            graph.get(a).add(b);
            if (!directed) graph.get(b).add(a);   // undirected edges go both ways
        }

        System.out.println("\nAdjacency list:");
        for (int i = 0; i < v; i++) System.out.println("  " + i + " -> " + graph.get(i));

        System.out.print("Enter source vertex: ");
        int src = sc.nextInt();
        if (src < 0 || src >= v) {
            System.out.println("Invalid source.");
            sc.close();
            return;
        }

        List<Integer> bfsOrder = bfs(src, v);
        List<Integer> dfsOrder = new ArrayList<>();
        dfs(src, new boolean[v], dfsOrder);

        System.out.println("BFS order : " + bfsOrder);
        System.out.println("DFS order : " + dfsOrder);

        List<Integer> unreachable = new ArrayList<>();
        for (int i = 0; i < v; i++) if (!bfsOrder.contains(i)) unreachable.add(i);
        System.out.println("Unreachable from " + src + " : " + (unreachable.isEmpty() ? "none" : unreachable));

        sc.close();
    }
}