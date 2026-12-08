package javaLinkedList;

import java.util.Comparator;

/*
 * ===================================================================
 * QUESTION 4 : Singly Linked List - Inventory Management System
 * ===================================================================
 * Each node stores: Item Name, Item ID, Quantity, Price.
 * Operations:
 *   1. Add an item at the beginning, end, or a specific position
 *   2. Remove an item by Item ID
 *   3. Update quantity by Item ID
 *   4. Search by Item ID or Item Name
 *   5. Total inventory value = sum of (price * quantity)
 *   6. Sort by Name or Price, ascending or descending (MERGE SORT)
 *
 * ===================================================================
 */
public class InventoryManagementSystem {

    // Node class : one inventory item
    static class Item {
        String name;
        int id;
        int quantity;
        double price;
        Item next;

        Item(String name, int id, int quantity, double price) {
            this.name = name;
            this.id = id;
            this.quantity = quantity;
            this.price = price;
        }

        @Override
        public String toString() {
            return String.format("%-4d | %-10s | qty %-4d | Rs %.2f", id, name, quantity, price);
        }
    }

    private Item head;

    // ---------- 1a. Add at beginning ----------
    public void addAtBeginning(String name, int id, int qty, double price) {
        Item node = new Item(name, id, qty, price);
        node.next = head;
        head = node;
    }

    // ---------- 1b. Add at end ----------
    public void addAtEnd(String name, int id, int qty, double price) {
        Item node = new Item(name, id, qty, price);
        if (head == null) { head = node; return; }
        Item t = head;
        while (t.next != null) t = t.next;
        t.next = node;
    }

    // ---------- 1c. Add at position (1-based) ----------
    public void addAtPosition(int pos, String name, int id, int qty, double price) {
        if (pos < 1) { System.out.println("Invalid position"); return; }
        if (pos == 1) { addAtBeginning(name, id, qty, price); return; }
        Item t = head;
        for (int i = 1; i < pos - 1 && t != null; i++) t = t.next;
        if (t == null) { System.out.println("Position out of range"); return; }
        Item node = new Item(name, id, qty, price);
        node.next = t.next;
        t.next = node;
    }

    // ---------- 2. Remove by ID ----------
    public void removeById(int id) {
        if (head == null) return;
        if (head.id == id) { head = head.next; System.out.println("Removed item " + id); return; }
        Item prev = head;
        while (prev.next != null && prev.next.id != id) prev = prev.next;
        if (prev.next == null) System.out.println("Item " + id + " not found");
        else { prev.next = prev.next.next; System.out.println("Removed item " + id); }
    }

    // ---------- 3. Update quantity ----------
    public void updateQuantity(int id, int newQty) {
        Item it = searchById(id);
        if (it == null) System.out.println("Item " + id + " not found");
        else { it.quantity = newQty; System.out.println("Updated qty of " + it.name + " to " + newQty); }
    }

    // ---------- 4a. Search by ID ----------
    public Item searchById(int id) {
        for (Item t = head; t != null; t = t.next) if (t.id == id) return t;
        return null;
    }

    // ---------- 4b. Search by name ----------
    public Item searchByName(String name) {
        for (Item t = head; t != null; t = t.next) if (t.name.equalsIgnoreCase(name)) return t;
        return null;
    }

    // ---------- 5. Total inventory value ----------
    public double totalValue() {
        double total = 0;
        for (Item t = head; t != null; t = t.next) {
            total += t.price * t.quantity; // value of this item
        }
        return total;
    }

    /*
     * ---------- 6. Sort (merge sort on the linked list) ----------
     * sortBy    : "name" or "price"
     * ascending : true = A->Z / low->high, false = reverse
     */
    public void sort(String sortBy, boolean ascending) {
        Comparator<Item> cmp = sortBy.equalsIgnoreCase("name")
                ? Comparator.comparing((Item i) -> i.name.toLowerCase())
                : Comparator.comparingDouble((Item i) -> i.price);
        if (!ascending) cmp = cmp.reversed();
        head = mergeSort(head, cmp);
        System.out.println("Sorted by " + sortBy + (ascending ? " (asc)" : " (desc)"));
    }

    // recursively split the list into halves, sort each, then merge
    private Item mergeSort(Item h, Comparator<Item> cmp) {
        if (h == null || h.next == null) return h; // 0 or 1 node = already sorted

        Item mid = getMiddle(h);
        Item rightHalf = mid.next;
        mid.next = null;                            // cut the list in two

        Item left = mergeSort(h, cmp);
        Item right = mergeSort(rightHalf, cmp);
        return merge(left, right, cmp);
    }

    // slow/fast pointer: slow moves 1, fast moves 2 -> slow ends at middle
    private Item getMiddle(Item h) {
        Item slow = h, fast = h.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    // merge two sorted lists using a dummy node
    private Item merge(Item a, Item b, Comparator<Item> cmp) {
        Item dummy = new Item("", 0, 0, 0);
        Item tail = dummy;
        while (a != null && b != null) {
            if (cmp.compare(a, b) <= 0) { tail.next = a; a = a.next; }
            else { tail.next = b; b = b.next; }
            tail = tail.next;
        }
        tail.next = (a != null) ? a : b; // attach leftover part
        return dummy.next;
    }

    // ---------- Display ----------
    public void display() {
        for (Item t = head; t != null; t = t.next) System.out.println("  " + t);
    }

    // ---------- Driver code ----------
    public static void main(String[] args) {
        InventoryManagementSystem inv = new InventoryManagementSystem();
        inv.addAtEnd("Mouse", 1, 50, 499.0);
        inv.addAtEnd("Keyboard", 2, 30, 899.0);
        inv.addAtBeginning("Monitor", 3, 10, 7999.0);
        inv.addAtPosition(2, "Cable", 4, 200, 99.0);

        System.out.println("--- Inventory ---");
        inv.display();
        System.out.printf("Total value: Rs %.2f%n", inv.totalValue());

        System.out.println();
        inv.updateQuantity(1, 60);
        System.out.println("Search 'keyboard': " + inv.searchByName("keyboard"));
        System.out.println("Search id 3      : " + inv.searchById(3));

        System.out.println();
        inv.sort("price", true);
        inv.display();
        inv.sort("name", false);
        inv.display();

        System.out.println();
        inv.removeById(4);
        inv.display();
        System.out.printf("Total value: Rs %.2f%n", inv.totalValue());
    }
}