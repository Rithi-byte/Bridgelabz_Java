package javaStacksQueueHashmap.stacksQueues;

import java.util.Scanner;
import java.util.Stack;

/*
 * Sort a Stack using Recursion
 *
 * Given a stack of integers, sort it so that the smallest element is at the bottom
 * and the largest element is at the top.
 * Solve it using:
 *   1. Recursion only (no loops, no extra data structure)
 *   2. A temporary stack (iterative approach)
 * Display the stack before and after sorting.
 */
public class SortStackRecursion {

    // 1. Recursion: take the top out, sort the rest, then put the top back in its place
    public static void sortStack(Stack<Integer> st) {

        if (st.isEmpty())           // base case: an empty stack is already sorted
            return;

        int top = st.pop();         // remove the top element

        sortStack(st);              // sort the remaining stack

        insertSorted(st, top);      // insert the removed element in the correct position
    }

    // Insert 'value' into a sorted stack so that it stays sorted
    public static void insertSorted(Stack<Integer> st, int value) {

        // the stack is empty, or the top is smaller or equal: value belongs on top
        if (st.isEmpty() || st.peek() <= value) {
            st.push(value);
            return;
        }

        int top = st.pop();         // the top is bigger, so move it out of the way

        insertSorted(st, value);    // insert value deeper in the stack

        st.push(top);               // put the bigger element back on top
    }

    // 2. Iterative: use a temporary stack that is always kept sorted
    public static Stack<Integer> sortUsingTempStack(Stack<Integer> st) {
        Stack<Integer> temp = new Stack<>();

        while (!st.isEmpty()) {
            int x = st.pop();

            // move bigger elements back to st so x can go in the right place
            while (!temp.isEmpty() && temp.peek() > x) {
                st.push(temp.pop());
            }
            temp.push(x);
        }
        return temp;                // smallest at the bottom, largest on top
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Stack is empty, nothing to sort.");
            sc.close();
            return;
        }

        Stack<Integer> st1 = new Stack<>();     // for the recursive sort
        Stack<Integer> st2 = new Stack<>();     // for the temporary-stack sort

        // push the elements in the order the user enters them
        System.out.println("Enter " + n + " elements (pushed in this order):");
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            st1.push(x);
            st2.push(x);
        }

        // Stack's toString prints from bottom to top
        System.out.println("\nOriginal stack (bottom -> top) : " + st1);
        System.out.println("Top element before sorting     : " + st1.peek());

        sortStack(st1);
        System.out.println("\nRecursive sort (bottom -> top) : " + st1);

        Stack<Integer> sorted = sortUsingTempStack(st2);
        System.out.println("Temp stack sort (bottom -> top): " + sorted);

        System.out.println("Top element after sorting      : " + st1.peek());

        sc.close();
    }
}