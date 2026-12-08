package javaStacksQueueHashmap.stacksQueues;


import java.util.*;

/*
 * Stack Using Queues
 *
 * Implement a stack (LIFO) using only queue operations (add, poll, peek, size, isEmpty).
 * Implement it in two ways:
 *   1. Using two queues
 *   2. Using a single queue
 * Support the operations push, pop, top, size and isEmpty.
 */
public class StackUsingQueues {

    // Both versions share these operations
    interface MyStack {
        void push(int x);
        int pop();
        int top();
        int size();
        boolean isEmpty();
    }

    // 1. Two queues: push is costly, pop is O(1)
    static class TwoQueueStack implements MyStack {
        private Queue<Integer> q1 = new LinkedList<>(); // front of q1 is always the stack top
        private Queue<Integer> q2 = new LinkedList<>();

        public void push(int x) {
            q2.add(x);                                  // put the new element first in q2
            while (!q1.isEmpty()) q2.add(q1.poll());    // move all the old elements behind it
            Queue<Integer> temp = q1; q1 = q2; q2 = temp; // swap so q1 is the main queue again
        }
        public int pop()  { return q1.isEmpty() ? -1 : q1.poll(); }
        public int top()  { return q1.isEmpty() ? -1 : q1.peek(); }
        public int size() { return q1.size(); }
        public boolean isEmpty() { return q1.isEmpty(); }
    }

    // 2. One queue: after adding, rotate the older elements behind the new one
    static class OneQueueStack implements MyStack {
        private final Queue<Integer> q = new LinkedList<>();

        public void push(int x) {
            q.add(x);
            for (int i = 0; i < q.size() - 1; i++) q.add(q.poll()); // rotate size-1 times
        }
        public int pop()  { return q.isEmpty() ? -1 : q.poll(); }
        public int top()  { return q.isEmpty() ? -1 : q.peek(); }
        public int size() { return q.size(); }
        public boolean isEmpty() { return q.isEmpty(); }
    }

    // The same set of operations for both versions
    static void demo(String name, MyStack s) {
        System.out.println("--- " + name + " ---");
        s.push(10); s.push(20); s.push(30);
        System.out.println("  top  -> " + s.top());
        System.out.println("  pop  -> " + s.pop());
        s.push(40);
        System.out.println("  pop  -> " + s.pop());
        System.out.println("  pop  -> " + s.pop());
        System.out.println("  top  -> " + s.top());
        System.out.println("  size -> " + s.size());
        System.out.println("  pop  -> " + s.pop());
        System.out.println("  isEmpty -> " + s.isEmpty());
        System.out.println("  pop on empty -> " + s.pop() + "\n");
    }

    public static void main(String[] args) {
        demo("Two Queues", new TwoQueueStack());
        demo("One Queue", new OneQueueStack());
    }
}