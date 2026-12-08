package javaStacksQueueHashmap.stacksQueues;

import java.util.Scanner;
import java.util.Stack;

/*
 * Queue Using Stacks
 *
 * Implement a queue (FIFO) using only stack operations (push, pop, peek, isEmpty).
 * Support the following operations:
 *   1. enqueue(x) - add an element to the rear of the queue
 *   2. dequeue()  - remove and return the front element
 *   3. peek()     - return the front element without removing it
 *   4. empty()    - check whether the queue is empty
 *   5. size()     - return the number of elements in the queue
 *   6. display()  - display the queue from front to rear
 * Each operation should run in amortized O(1) time.
 */
public class QueueUsingStacks {

    Stack<Integer> input = new Stack<>();   // new elements are pushed here
    Stack<Integer> output = new Stack<>();  // the top of this stack is the front of the queue

    // Add an element at the rear: just push it onto the input stack
    public void enqueue(int x) {
        input.push(x);
    }

    // Move elements from input to output only when output is empty
    // (this reverses the order, so the oldest element ends up on top)
    private void transfer() {
        if (output.isEmpty()) {
            while (!input.isEmpty()) {
                output.push(input.pop());
            }
        }
    }

    // Remove the front element
    public int dequeue() {
        if (empty())
            return -1;          // queue is empty

        transfer();
        return output.pop();
    }

    // Look at the front element without removing it
    public int peek() {
        if (empty())
            return -1;

        transfer();
        return output.peek();
    }

    // The queue is empty only if both stacks are empty
    public boolean empty() {
        return input.isEmpty() && output.isEmpty();
    }

    // Total elements = elements in both stacks
    public int size() {
        return input.size() + output.size();
    }

    // Print from front to rear without changing either stack
    public void display() {
        if (empty()) {
            System.out.println("Queue is empty");
            return;
        }
        StringBuilder sb = new StringBuilder("Front -> ");

        // output stack: the top is the front, so read it from the top down
        for (int i = output.size() - 1; i >= 0; i--) sb.append(output.get(i)).append(" ");

        // input stack: the bottom is older, so read it from the bottom up
        for (int i = 0; i < input.size(); i++) sb.append(input.get(i)).append(" ");

        sb.append("<- Rear");
        System.out.println(sb);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        QueueUsingStacks q = new QueueUsingStacks();
        int choice;

        // keep showing the menu until the user chooses 0
        do {
            System.out.println("\n--- Queue Using Stacks ---");
            System.out.println("1. Enqueue");
            System.out.println("2. Dequeue");
            System.out.println("3. Peek");
            System.out.println("4. Is Empty");
            System.out.println("5. Size");
            System.out.println("6. Display");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value: ");
                    int x = sc.nextInt();
                    q.enqueue(x);
                    System.out.println(x + " enqueued");
                    break;
                case 2:
                    if (q.empty()) System.out.println("Queue is empty");
                    else System.out.println("Dequeued: " + q.dequeue());
                    break;
                case 3:
                    if (q.empty()) System.out.println("Queue is empty");
                    else System.out.println("Front element: " + q.peek());
                    break;
                case 4:
                    System.out.println("Is empty: " + q.empty());
                    break;
                case 5:
                    System.out.println("Size: " + q.size());
                    break;
                case 6:
                    q.display();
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