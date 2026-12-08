package javaLinkedList;

/*
 * ===================================================================
 * QUESTION 5 : Doubly Linked List - Library Management System
 * ===================================================================
 * Each node stores: Title, Author, Genre, Book ID, Availability.
 * Operations:
 *   1. Add a book at the beginning, end, or a specific position
 *   2. Remove a book by Book ID
 *   3. Search by Title or Author
 *   4. Update availability status
 *   5. Display forward and reverse
 *   6. Count total books
 *
 * ===================================================================
 */
public class LibraryManagementSystem {

    // Node class : one book
    static class Book {
        String title, author, genre;
        int bookId;
        boolean available;
        Book prev, next;

        Book(String title, String author, String genre, int bookId, boolean available) {
            this.title = title;
            this.author = author;
            this.genre = genre;
            this.bookId = bookId;
            this.available = available;
        }

        @Override
        public String toString() {
            return String.format("%-3d | %-22s | %-16s | %-9s | %s",
                    bookId, title, author, genre, available ? "Available" : "Issued");
        }
    }

    private Book head, tail;
    private int count = 0; // running count, so counting is O(1)

    // ---------- 1a. Add at beginning ----------
    public void addAtBeginning(String t, String a, String g, int id, boolean av) {
        Book b = new Book(t, a, g, id, av);
        if (head == null) head = tail = b;
        else { b.next = head; head.prev = b; head = b; }
        count++;
    }

    // ---------- 1b. Add at end ----------
    public void addAtEnd(String t, String a, String g, int id, boolean av) {
        Book b = new Book(t, a, g, id, av);
        if (tail == null) head = tail = b;
        else { tail.next = b; b.prev = tail; tail = b; }
        count++;
    }

    // ---------- 1c. Add at position (1-based) ----------
    public void addAtPosition(int pos, String t, String a, String g, int id, boolean av) {
        if (pos < 1 || pos > count + 1) { System.out.println("Invalid position"); return; }
        if (pos == 1) { addAtBeginning(t, a, g, id, av); return; }
        if (pos == count + 1) { addAtEnd(t, a, g, id, av); return; }

        Book cur = head;
        for (int i = 1; i < pos; i++) cur = cur.next; // node currently at 'pos'
        Book b = new Book(t, a, g, id, av);
        b.prev = cur.prev;     // insert b BEFORE cur
        b.next = cur;
        cur.prev.next = b;
        cur.prev = b;
        count++;
    }

    // helper : find by id
    private Book findById(int id) {
        for (Book b = head; b != null; b = b.next) if (b.bookId == id) return b;
        return null;
    }

    // ---------- 2. Remove by ID ----------
    public void removeById(int id) {
        Book b = findById(id);
        if (b == null) { System.out.println("Book " + id + " not found"); return; }

        if (b.prev != null) b.prev.next = b.next; else head = b.next;
        if (b.next != null) b.next.prev = b.prev; else tail = b.prev;
        count--;
        System.out.println("Removed: " + b.title);
    }

    // ---------- 3. Search by title OR author (partial match) ----------
    public void search(String keyword) {
        System.out.println("Search '" + keyword + "':");
        String k = keyword.toLowerCase();
        boolean found = false;
        for (Book b = head; b != null; b = b.next) {
            if (b.title.toLowerCase().contains(k) || b.author.toLowerCase().contains(k)) {
                System.out.println("  " + b);
                found = true;
            }
        }
        if (!found) System.out.println("  none");
    }

    // ---------- 4. Update availability ----------
    public void updateAvailability(int id, boolean available) {
        Book b = findById(id);
        if (b == null) System.out.println("Book " + id + " not found");
        else {
            b.available = available;
            System.out.println(b.title + " is now " + (available ? "Available" : "Issued"));
        }
    }

    // ---------- 5a. Display forward ----------
    public void displayForward() {
        System.out.println("--- Forward ---");
        for (Book b = head; b != null; b = b.next) System.out.println(b);
    }

    // ---------- 5b. Display reverse ----------
    public void displayReverse() {
        System.out.println("--- Reverse ---");
        for (Book b = tail; b != null; b = b.prev) System.out.println(b);
    }

    // ---------- 6. Count books ----------
    public int countBooks() {
        return count;
    }

    // ---------- Driver code ----------
    public static void main(String[] args) {
        LibraryManagementSystem lib = new LibraryManagementSystem();
        lib.addAtEnd("Clean Code", "Robert Martin", "Tech", 1, true);
        lib.addAtEnd("Wings of Fire", "APJ Abdul Kalam", "Biography", 2, true);
        lib.addAtBeginning("Ponniyin Selvan", "Kalki", "Fiction", 3, false);
        lib.addAtPosition(2, "Effective Java", "Joshua Bloch", "Tech", 4, true);

        lib.displayForward();
        lib.displayReverse();
        System.out.println("Total books: " + lib.countBooks());

        System.out.println();
        lib.search("java");
        lib.search("kalam");
        lib.updateAvailability(2, false);

        System.out.println();
        lib.removeById(3);
        lib.displayForward();
        System.out.println("Total books: " + lib.countBooks());
    }
}