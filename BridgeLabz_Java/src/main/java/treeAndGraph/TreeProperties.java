package treeAndGraph;

import java.util.*;

/*
 * Binary Tree Properties
 *
 * Build a binary tree from values entered in level order (-1 means no node) and display:
 *   1. Height of the tree (number of levels)
 *   2. Diameter (number of edges on the longest path between any two nodes)
 *   3. Total number of nodes
 *   4. Number of leaf nodes
 *   5. Sum of all node values
 *   6. Whether the tree is height-balanced
 *      (for every node, the heights of the left and right subtrees differ by at most 1)
 */
public class TreeProperties {

    static class Node {
        int data;
        Node left, right;
        Node(int data) { this.data = data; }
    }

    static int diameter = 0;
    static boolean balanced = true;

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

    // returns the height and also updates the diameter and balanced check
    static int height(Node n) {
        if (n == null) return 0;
        int l = height(n.left);
        int r = height(n.right);
        diameter = Math.max(diameter, l + r);       // longest path through this node, in edges
        if (Math.abs(l - r) > 1) balanced = false;
        return 1 + Math.max(l, r);
    }

    static int count(Node n) { return n == null ? 0 : 1 + count(n.left) + count(n.right); }

    static int leaves(Node n) {
        if (n == null) return 0;
        if (n.left == null && n.right == null) return 1;   // no children = leaf
        return leaves(n.left) + leaves(n.right);
    }

    static long sum(Node n) { return n == null ? 0 : n.data + sum(n.left) + sum(n.right); }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of values (level order, -1 = no node): ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter " + n + " values:");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();

        Node root = build(a);
        if (root == null) {
            System.out.println("Tree is empty.");
            sc.close();
            return;
        }

        int h = height(root);
        System.out.println("\nHeight      : " + h);
        System.out.println("Diameter    : " + diameter + " edges");
        System.out.println("Total nodes : " + count(root));
        System.out.println("Leaf nodes  : " + leaves(root));
        System.out.println("Sum         : " + sum(root));
        System.out.println("Balanced    : " + (balanced ? "Yes" : "No"));

        sc.close();
    }
}