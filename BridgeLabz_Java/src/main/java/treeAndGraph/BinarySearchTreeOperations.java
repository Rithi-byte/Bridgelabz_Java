package treeAndGraph;

import java.util.Scanner;

/*
 * Binary Search Tree Operations
 *
 * Create a menu-driven program for a Binary Search Tree (BST) that supports:
 *   1. Insert one or more values (duplicates are ignored)
 *   2. Delete a value (handle leaf, one child and two children cases)
 *   3. Search for a value
 *   4. Display the inorder traversal (sorted order)
 *   5. Display the minimum and maximum values
 *   6. Display the height of the tree
 */
public class BinarySearchTreeOperations {

    static class Node {
        int data;
        Node left, right;
        Node(int data) { this.data = data; }
    }

    // smaller values go left, bigger values go right
    static Node insert(Node root, int x) {
        if (root == null) return new Node(x);
        if (x < root.data) root.left = insert(root.left, x);
        else if (x > root.data) root.right = insert(root.right, x);
        return root;                            // equal value = duplicate, ignore it
    }

    static boolean search(Node root, int x) {
        while (root != null) {
            if (x == root.data) return true;
            root = (x < root.data) ? root.left : root.right;
        }
        return false;
    }

    static Node delete(Node root, int x) {
        if (root == null) return null;
        if (x < root.data) root.left = delete(root.left, x);
        else if (x > root.data) root.right = delete(root.right, x);
        else {
            // zero or one child: replace the node with its child
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;
            // two children: copy the inorder successor (smallest value on the right), then delete it
            Node succ = root.right;
            while (succ.left != null) succ = succ.left;
            root.data = succ.data;
            root.right = delete(root.right, succ.data);
        }
        return root;
    }

    static void inorder(Node n, StringBuilder sb) {
        if (n == null) return;
        inorder(n.left, sb);
        sb.append(n.data).append(' ');
        inorder(n.right, sb);
    }

    // height = number of nodes on the longest root-to-leaf path
    static int height(Node n) {
        return n == null ? 0 : 1 + Math.max(height(n.left), height(n.right));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Node root = null;
        int choice;

        do {
            System.out.println("\n1. Insert  2. Delete  3. Search  4. Inorder  5. Min/Max  6. Height  0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("How many values? ");
                    int k = sc.nextInt();
                    System.out.print("Enter values: ");
                    for (int i = 0; i < k; i++) root = insert(root, sc.nextInt());
                    System.out.println("Inserted");
                    break;
                case 2:
                    System.out.print("Value to delete: ");
                    int d = sc.nextInt();
                    if (!search(root, d)) System.out.println(d + " not found");
                    else { root = delete(root, d); System.out.println(d + " deleted"); }
                    break;
                case 3:
                    System.out.print("Value to search: ");
                    int s = sc.nextInt();
                    System.out.println(search(root, s) ? s + " found" : s + " not found");
                    break;
                case 4:
                    StringBuilder sb = new StringBuilder();
                    inorder(root, sb);
                    System.out.println(root == null ? "Tree is empty" : "Inorder: " + sb.toString().trim());
                    break;
                case 5:
                    if (root == null) { System.out.println("Tree is empty"); break; }
                    Node min = root, max = root;
                    while (min.left != null) min = min.left;     // leftmost node = minimum
                    while (max.right != null) max = max.right;   // rightmost node = maximum
                    System.out.println("Min: " + min.data + ", Max: " + max.data);
                    break;
                case 6:
                    System.out.println("Height: " + height(root));
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 0);

        sc.close();
    }
}