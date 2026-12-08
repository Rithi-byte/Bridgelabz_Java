package heapsAndPriorityQueue;

import java.util.Arrays;
import java.util.Scanner;

/*
 * Min Heap Implementation using an Array
 *
 * Implement a Min Heap from scratch (without using PriorityQueue) with a fixed
 * capacity entered by the user. Support the following operations:
 *   1. Insert an element
 *   2. Extract (remove and return) the minimum element
 *   3. Peek at the minimum element
 *   4. Display the heap array
 *   5. Display the current size
 * Handle insertion into a full heap and removal from an empty heap.
 */
public class CustomMinHeap {

    private final int[] heap;
    private int size = 0;

    public CustomMinHeap(int capacity) {
        heap = new int[capacity];
    }

    // index helpers for a heap stored in an array
    private int parent(int i) { return (i - 1) / 2; }
    private int left(int i)   { return 2 * i + 1; }
    private int right(int i)  { return 2 * i + 2; }

    private void swap(int i, int j) {
        int t = heap[i]; heap[i] = heap[j]; heap[j] = t;
    }

    // 1. Insert: put the value at the end, then move it up
    public boolean insert(int x) {
        if (size == heap.length) return false;    // heap is full
        heap[size] = x;
        heapifyUp(size);
        size++;
        return true;
    }

    // swap with the parent while the parent is bigger
    private void heapifyUp(int i) {
        while (i > 0 && heap[parent(i)] > heap[i]) {
            swap(i, parent(i));
            i = parent(i);
        }
    }

    // 2. Extract min: take the root, move the last element to the root, then move it down
    public int extractMin() {
        int min = heap[0];
        heap[0] = heap[--size];
        heapifyDown(0);
        return min;
    }

    // swap with the smaller child while a child is smaller
    private void heapifyDown(int i) {
        while (true) {
            int smallest = i;
            if (left(i) < size && heap[left(i)] < heap[smallest]) smallest = left(i);
            if (right(i) < size && heap[right(i)] < heap[smallest]) smallest = right(i);
            if (smallest == i) break;             // heap order is restored
            swap(i, smallest);
            i = smallest;
        }
    }

    // 3. Peek: the minimum is always at index 0
    public int peek() { return heap[0]; }

    public boolean isEmpty() { return size == 0; }

    public int size() { return size; }

    // 4. Show only the used part of the array
    public void display() {
        System.out.println("Heap array: " + Arrays.toString(Arrays.copyOf(heap, size)));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter heap capacity: ");
        int cap = sc.nextInt();
        if (cap <= 0) {
            System.out.println("Capacity must be positive.");
            sc.close();
            return;
        }

        CustomMinHeap h = new CustomMinHeap(cap);
        int choice;

        do {
            System.out.println("\n1. Insert  2. Extract Min  3. Peek  4. Display  5. Size  0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value: ");
                    int x = sc.nextInt();
                    System.out.println(h.insert(x) ? x + " inserted" : "Heap is full!");
                    break;
                case 2:
                    if (h.isEmpty()) System.out.println("Heap is empty!");
                    else System.out.println("Extracted min: " + h.extractMin());
                    break;
                case 3:
                    if (h.isEmpty()) System.out.println("Heap is empty!");
                    else System.out.println("Minimum: " + h.peek());
                    break;
                case 4:
                    h.display();
                    break;
                case 5:
                    System.out.println("Size: " + h.size());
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