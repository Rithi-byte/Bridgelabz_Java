package treeAndGraph;

import java.util.*;

/*
 * Detect a Cycle in a Graph
 *
 * Read a graph with V vertices and E edges from the user and check whether it
 * contains a cycle.
 *   1. For an undirected graph, use DFS and track the parent of each vertex.
 *   2. For a directed graph, use DFS and track the vertices in the current
 *      recursion path.
 * The graph may have more than one connected component.
 */
public class DetectCycleInGraph {

    static List<List<Integer>> graph = new ArrayList<>();

    // undirected: a visited neighbour that isn't the parent means a cycle
    static boolean undirectedCycle(int u, int parent, boolean[] visited) {
        visited[u] = true;
        for (int v : graph.get(u)) {
            if (!visited[v]) {
                if (undirectedCycle(v, u, visited)) return true;
            } else if (v != parent) {
                return true;
            }
        }
        return false;
    }

    // directed: state 0 = not visited, 1 = in current path, 2 = finished
    static boolean directedCycle(int u, int[] state) {
        state[u] = 1;
        for (int v : graph.get(u)) {
            if (state[v] == 1) return true;                    // back edge to the current path
            if (state[v] == 0 && directedCycle(v, state)) return true;
        }
        state[u] = 2;
        return false;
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
            graph.get(a).add(b);
            if (!directed) graph.get(b).add(a);
        }

        boolean cycle = false;
        if (directed) {
            int[] state = new int[v];
            for (int i = 0; i < v && !cycle; i++) {
                if (state[i] == 0) cycle = directedCycle(i, state);   // start a DFS from each unvisited vertex
            }
        } else {
            boolean[] visited = new boolean[v];
            for (int i = 0; i < v && !cycle; i++) {
                if (!visited[i]) cycle = undirectedCycle(i, -1, visited);
            }
        }

        System.out.println("\n" + (directed ? "Directed" : "Undirected") + " graph: "
                + (cycle ? "Cycle detected" : "No cycle"));

        sc.close();
    }
}