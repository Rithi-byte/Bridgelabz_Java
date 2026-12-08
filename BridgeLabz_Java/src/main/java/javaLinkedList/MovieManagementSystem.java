package javaLinkedList;

/*
 * ===================================================================
 * QUESTION 2 : Doubly Linked List - Movie Management System
 * ===================================================================
 * Each node stores: Title, Director, Year, Rating.
 * Operations:
 *   1. Add a movie at the beginning, end, or a specific position
 *   2. Remove a movie by Title
 *   3. Search movies by Director or by Rating
 *   4. Display movies forward and in reverse
 *   5. Update a movie's rating by Title
 *
 *
 * ===================================================================
 */
public class MovieManagementSystem {

    // Node class : one movie with links in both directions
    static class Movie {
        String title;
        String director;
        int year;
        double rating;
        Movie prev, next;    // two pointers

        Movie(String title, String director, int year, double rating) {
            this.title = title;
            this.director = director;
            this.year = year;
            this.rating = rating;
        }

        @Override
        public String toString() {
            return String.format("%-15s | %-12s | %d | %.1f", title, director, year, rating);
        }
    }

    private Movie head, tail;  // keep both ends for O(1) add at either end
    private int size = 0;

    // ---------- 1a. Add at beginning ----------
    public void addAtBeginning(String t, String d, int y, double r) {
        Movie node = new Movie(t, d, y, r);
        if (head == null) {        // empty list
            head = tail = node;
        } else {
            node.next = head;      // new -> old head
            head.prev = node;      // old head <- new
            head = node;
        }
        size++;
    }

    // ---------- 1b. Add at end ----------
    public void addAtEnd(String t, String d, int y, double r) {
        Movie node = new Movie(t, d, y, r);
        if (tail == null) {
            head = tail = node;
        } else {
            tail.next = node;      // old tail -> new
            node.prev = tail;      // old tail <- new
            tail = node;
        }
        size++;
    }

    /*
     * ---------- 1c. Add at position (1-based) ----------
     * Insert between 'before' and 'after':
     *   before <-> node <-> after   (4 pointers change)
     */
    public void addAtPosition(int pos, String t, String d, int y, double r) {
        if (pos < 1 || pos > size + 1) {
            System.out.println("Invalid position " + pos);
            return;
        }
        if (pos == 1) { addAtBeginning(t, d, y, r); return; }
        if (pos == size + 1) { addAtEnd(t, d, y, r); return; }

        Movie before = head;
        for (int i = 1; i < pos - 1; i++) before = before.next;
        Movie after = before.next;

        Movie node = new Movie(t, d, y, r);
        node.prev = before;
        node.next = after;
        before.next = node;
        after.prev = node;
        size++;
    }

    // helper : find a movie by title (case-insensitive)
    private Movie findByTitle(String title) {
        for (Movie m = head; m != null; m = m.next) {
            if (m.title.equalsIgnoreCase(title)) return m;
        }
        return null;
    }

    /*
     * ---------- 2. Remove by title ----------
     * Fix the neighbours' pointers; handle head and tail separately.
     */
    public void removeByTitle(String title) {
        Movie m = findByTitle(title);
        if (m == null) {
            System.out.println("Movie '" + title + "' not found");
            return;
        }
        if (m.prev != null) m.prev.next = m.next; // left neighbour skips m
        else head = m.next;                       // m was head

        if (m.next != null) m.next.prev = m.prev; // right neighbour skips m
        else tail = m.prev;                       // m was tail

        size--;
        System.out.println("Removed: " + title);
    }

    // ---------- 3a. Search by director ----------
    public void searchByDirector(String director) {
        System.out.println("Movies by " + director + ":");
        boolean found = false;
        for (Movie m = head; m != null; m = m.next) {
            if (m.director.equalsIgnoreCase(director)) {
                System.out.println("  " + m);
                found = true;
            }
        }
        if (!found) System.out.println("  none");
    }

    // ---------- 3b. Search by minimum rating ----------
    public void searchByRating(double minRating) {
        System.out.println("Movies with rating >= " + minRating + ":");
        boolean found = false;
        for (Movie m = head; m != null; m = m.next) {
            if (m.rating >= minRating) {
                System.out.println("  " + m);
                found = true;
            }
        }
        if (!found) System.out.println("  none");
    }

    // ---------- 4a. Display forward (head -> tail) ----------
    public void displayForward() {
        System.out.println("--- Forward ---");
        for (Movie m = head; m != null; m = m.next) System.out.println(m);
    }

    // ---------- 4b. Display reverse (tail -> head using prev) ----------
    public void displayReverse() {
        System.out.println("--- Reverse ---");
        for (Movie m = tail; m != null; m = m.prev) System.out.println(m);
    }

    // ---------- 5. Update rating ----------
    public void updateRating(String title, double newRating) {
        Movie m = findByTitle(title);
        if (m == null) System.out.println("Movie '" + title + "' not found");
        else {
            m.rating = newRating;
            System.out.println("Updated rating of " + title + " to " + newRating);
        }
    }

    // ---------- Driver code ----------
    public static void main(String[] args) {
        MovieManagementSystem list = new MovieManagementSystem();
        list.addAtEnd("Inception", "Nolan", 2010, 8.8);
        list.addAtEnd("Interstellar", "Nolan", 2014, 8.6);
        list.addAtBeginning("Vikram", "Lokesh", 2022, 8.3);
        list.addAtPosition(2, "Jai Bhim", "Gnanavel", 2021, 8.9);

        list.displayForward();
        list.displayReverse();

        System.out.println();
        list.searchByDirector("Nolan");
        list.searchByRating(8.7);

        System.out.println();
        list.updateRating("Vikram", 8.5);
        list.removeByTitle("Inception");
        list.removeByTitle("Unknown");
        list.displayForward();
    }
}