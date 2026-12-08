package javaStacksQueueHashmap.stacksQueues;

import java.util.*;

/*
 * Min Stack
 *
 * Design a stack that supports the following operations, each in O(1) time:
 *   1. push(x)  - push an element onto the stack
 *   2. pop()    - remove the top element
 *   3. top()    - get the top element
 *   4. getMin() - get the minimum element currently in the stack
 * Handle operations on an empty stack gracefully.
 */
public class MinStack {

    private final Deque<Integer> stack = new ArrayDeque<>();    // every element
    private final Deque<Integer> minStack = new ArrayDeque<>(); // top is always the current minimum

    public void push(int x) {
        stack.push(x);
        // push onto minStack when x is a new minimum (<= keeps duplicates of the minimum)
        if (minStack.isEmpty() || x <= minStack.peek()) minStack.push(x);
    }

    public int pop() {
        if (stack.isEmpty()) { System.out.println("  Stack is empty"); return -1; }
        int x = stack.pop();
        if (x == minStack.peek()) minStack.pop(); // the minimum is leaving the stack
        return x;
    }

    public int top() {
        return stack.isEmpty() ? -1 : stack.peek();
    }

    public int getMin() {
        return minStack.isEmpty() ? -1 : minStack.peek();
    }

    public static void main(String[] args) {
        MinStack s = new MinStack();
        int[] values = {5, 3, 7, 3, 2};
        for (int v : values) {
            s.push(v);
            System.out.println("push " + v + " -> min = " + s.getMin());
        }
        System.out.println();
        for (int i = 0; i < 6; i++) {  // the sixth pop runs on an empty stack
            int popped = s.pop();
            if (popped != -1)
                System.out.println("pop " + popped + " -> min = " + s.getMin() + ", top = " + s.top());
        }
    }
}