package treeAndGraph;

import java.util.*;

/*
 * Binary Tree Traversals
 *
 * Build a binary tree from values entered in level order, where -1 means no node.
 * Example: 1 2 3 4 5 -1 6
 * Display the following traversals:
 *   1. Inorder   (Left, Root, Right)
 *   2. Preorder  (Root, Left, Right)
 *   3. Postorder (Left, Right, Root)
 *   4. Level order, with each level on its own line
 */
public class BinaryTreeTraversals {

    static class Node {
        int data;
        Node left, right;
        Node(int data) { this.data = data; }
    }

    // build the tree level by level using a queue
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

    static void inorder(Node n, StringBuilder sb) {
        if (n == null) return;
        inorder(n.left, sb);
        sb.append(n.data).append(' ');
        inorder(n.right, sb);
    }

    static void preorder(Node n, StringBuilder sb) {
        if (n == null) return;
        sb.append(n.data).append(' ');
        preorder(n.left, sb);
        preorder(n.right, sb);
    }

    static void postorder(Node n, StringBuilder sb) {
        if (n == null) return;
        postorder(n.left, sb);
        postorder(n.right, sb);
        sb.append(n.data).append(' ');
    }

    static void levelOrder(Node root) {
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        int level = 0;
        while (!q.isEmpty()) {
            int size = q.size();                 // number of nodes in this level
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < size; i++) {
                Node cur = q.poll();
                sb.append(cur.data).append(' ');
                if (cur.left != null) q.add(cur.left);
                if (cur.right != null) q.add(cur.right);
            }
            System.out.println("  Level " + level++ + ": " + sb.toString().trim());
        }
    }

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

        StringBuilder in = new StringBuilder(), pre = new StringBuilder(), post = new StringBuilder();
        inorder(root, in);
        preorder(root, pre);
        postorder(root, post);

        System.out.println("\nInorder   : " + in.toString().trim());
        System.out.println("Preorder  : " + pre.toString().trim());
        System.out.println("Postorder : " + post.toString().trim());
        System.out.println("Level order:");
        levelOrder(root);

        sc.close();
    }
}