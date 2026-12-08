package javaLinkedList;

import java.util.HashMap;

/*
 *
 *
 * Problem Statement:
 *   Design a Least Recently Used (LRU) cache with a fixed capacity.
 *   Each node stores a Key and a Value. Implement:
 *     1. get(key)        -> return value (or -1) and mark it as recently used
 *     2. put(key, value) -> insert / update; if full, evict the LEAST
 *                           recently used entry
 *     3. Display the cache from most recent to least recent
 *     4. Both get and put must run in O(1) time
 *
  * ===================================================================
 */
public class LRUCache {

    // Node class : one key-value pair
    static class Node {
        int key, value;
        Node prev, next;
        Node(int key, int value) { this.key = key; this.value = value; }
    }

    private final int capacity;
    private final HashMap<Integer, Node> map = new HashMap<>(); // key -> node
    private final Node head = new Node(0, 0); // dummy (most recent side)
    private final Node tail = new Node(0, 0); // dummy (least recent side)

    public LRUCache(int capacity) {
        this.capacity = capacity;
        head.next = tail;  // empty list: head <-> tail
        tail.prev = head;
    }

    // unlink a node from wherever it is (O(1) thanks to prev pointer)
    private void remove(Node n) {
        n.prev.next = n.next;
        n.next.prev = n.prev;
    }

    // insert a node right after head (= most recently used)
    private void addToFront(Node n) {
        n.next = head.next;
        n.prev = head;
        head.next.prev = n;
        head.next = n;
    }

    // ---------- 1. get ----------
    public int get(int key) {
        Node n = map.get(key);
        if (n == null) return -1;   // cache miss
        remove(n);                  // move to front because it was just used
        addToFront(n);
        return n.value;
    }

    // ---------- 2. put ----------
    public void put(int key, int value) {
        Node n = map.get(key);
        if (n != null) {            // key exists -> update + move to front
            n.value = value;
            remove(n);
            addToFront(n);
            return;
        }
        if (map.size() == capacity) {   // full -> evict LRU (node before tail)
            Node lru = tail.prev;
            remove(lru);
            map.remove(lru.key);
            System.out.println("  evicted key " + lru.key);
        }
        Node node = new Node(key, value);
        addToFront(node);
        map.put(key, node);
    }

    // ---------- 3. display (MRU -> LRU) ----------
    public void display() {
        StringBuilder sb = new StringBuilder("  Cache [MRU -> LRU]: ");
        for (Node n = head.next; n != tail; n = n.next) {
            sb.append("(").append(n.key).append("=").append(n.value).append(") ");
        }
        System.out.println(sb.toString().trim());
    }

    // ---------- Driver code ----------
    public static void main(String[] args) {
        LRUCache cache = new LRUCache(3);

        cache.put(1, 100);
        cache.put(2, 200);
        cache.put(3, 300);
        cache.display();

        System.out.println("get(1) = " + cache.get(1)); // 1 becomes most recent
        cache.display();

        System.out.println("put(4, 400)");
        cache.put(4, 400);                               // evicts 2 (LRU)
        cache.display();

        System.out.println("get(2) = " + cache.get(2));  // -1, was evicted
        System.out.println("put(3, 333)");
        cache.put(3, 333);                               // update existing
        cache.display();
    }
}