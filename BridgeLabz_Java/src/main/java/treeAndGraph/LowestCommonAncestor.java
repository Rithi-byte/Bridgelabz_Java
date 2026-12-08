package treeAndGraph;

import java.util.*;

/*
 * Lowest Common Ancestor in a Binary Tree
 *
 * Build a binary tree with unique values from input entered in level order
 * (-1 means no node). For each query of two node values, display:
 *   1. The path from the root to each node
 *   2. The Lowest Common Ancestor (LCA) of the two nodes
 *   3. The distance (number of edges) between the two nodes
 * If either value is not in the tree, display a suitable message.
 */
public class LowestCommonAncestor {

    static class Node {
        int data;
        Node left, right;
        Node(int data) { this.data = data; }
    }

    static Node build(int[] a) {
        if (a.length == 0 || a[0] == -1) return null;
        Node root = new Node(a[0]);
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        int i = 1;
        while (!q.isEmpty() && i < a.length) {
            Node cur = q.poll();
            if (i < a.length && a[i] != -1) { cur.left = new Node(a[i]); q.add(cur.left); }
            i++;
            if (i < a.length && a[i] != -1) { cur.right = new Node(a[i]); q.add(cur.right); }
            i++;
        }
        return root;
    }

    // fill 'path' with the nodes from the root to target; return false if target is not found
    static boolean findPath(Node root, int target, List<Integer> path) {
        if (root == null) return false;
        path.add(root.data);
        if (root.data == target) return true;
        if (findPath(root.left, target, path) || findPath(root.right, target, path)) return true;
        path.remove(path.size() - 1);         // not on this branch, so backtrack
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of values (level order, -1 = no node): ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter " + n + " values:");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        Node root = build(a);

        System.out.print("Number of queries: ");
        int q = sc.nextInt();
        for (int t = 1; t <= q; t++) {
            System.out.print("\nQuery " + t + " - enter two node values: ");
            int x = sc.nextInt(), y = sc.nextInt();

            List<Integer> px = new ArrayList<>(), py = new ArrayList<>();
            if (!findPath(root, x, px) || !findPath(root, y, py)) {
                System.out.println("One or both values are not in the tree.");
                continue;
            }

            // the LCA is the last node shared by both paths
            int i = 0;
            while (i < px.size() && i < py.size() && px.get(i).equals(py.get(i))) i++;
            int lca = px.get(i - 1);
            int distance = (px.size() - i) + (py.size() - i);

            System.out.println("Path to " + x + " : " + px);
            System.out.println("Path to " + y + " : " + py);
            System.out.println("LCA      : " + lca);
            System.out.println("Distance : " + distance + " edges");
        }

        sc.close();
    }
}