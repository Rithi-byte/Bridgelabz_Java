package javaLinkedList;

/*
 * ===================================================================
 * QUESTION 3 : Circular Linked List - Task Scheduler
 * ===================================================================
 * Each node stores: Task ID, Task Name, Priority, Due Date.
 * Operations:
 *   1. Add a task at the beginning, end, or a specific position
 *   2. Remove a task by Task ID
 *   3. View the current task and move to the next one
 *   4. Display all tasks starting from head
 *   5. Search tasks by priority
 *
 *
 * ===================================================================
 */
public class TaskScheduler {

    // Node class : one task
    static class Task {
        int id;
        String name;
        int priority;      // 1 = highest
        String dueDate;    // e.g. "2026-12-10"
        Task next;

        Task(int id, String name, int priority, String dueDate) {
            this.id = id;
            this.name = name;
            this.priority = priority;
            this.dueDate = dueDate;
        }

        @Override
        public String toString() {
            return "[" + id + "] " + name + " (P" + priority + ", due " + dueDate + ")";
        }
    }

    private Task tail;     // tail.next == head (so we only store tail)
    private Task current;  // task currently being "viewed"
    private int size = 0;

    // head is always the node after tail
    private Task head() {
        return tail == null ? null : tail.next;
    }

    // ---------- 1a. Add at beginning ----------
    public void addAtBeginning(int id, String name, int p, String due) {
        Task node = new Task(id, name, p, due);
        if (tail == null) {        // first node points to itself
            node.next = node;
            tail = node;
            current = node;
        } else {
            node.next = tail.next; // new -> old head
            tail.next = node;      // tail -> new (new becomes head)
        }
        size++;
    }

    // ---------- 1b. Add at end ----------
    public void addAtEnd(int id, String name, int p, String due) {
        addAtBeginning(id, name, p, due); // insert after tail...
        tail = tail.next;                 // ...then move tail forward
    }

    // ---------- 1c. Add at position (1-based) ----------
    public void addAtPosition(int pos, int id, String name, int p, String due) {
        if (pos < 1 || pos > size + 1) {
            System.out.println("Invalid position " + pos);
            return;
        }
        if (pos == 1) { addAtBeginning(id, name, p, due); return; }
        if (pos == size + 1) { addAtEnd(id, name, p, due); return; }

        Task before = head();
        for (int i = 1; i < pos - 1; i++) before = before.next;
        Task node = new Task(id, name, p, due);
        node.next = before.next;
        before.next = node;
        size++;
    }

    /*
     * ---------- 2. Remove by Task ID ----------
     * Start from tail so that 'prev' is always the node before 'cur'.
     * Loop exactly 'size' times so we never go round forever.
     */
    public void removeById(int id) {
        if (tail == null) { System.out.println("No tasks"); return; }

        Task prev = tail;
        Task cur = tail.next;      // head
        for (int i = 0; i < size; i++) {
            if (cur.id == id) {
                if (size == 1) {               // only one node
                    tail = null;
                    current = null;
                } else {
                    prev.next = cur.next;      // unlink cur
                    if (cur == tail) tail = prev;           // removed tail
                    if (cur == current) current = cur.next; // move viewer on
                }
                size--;
                System.out.println("Removed task " + id);
                return;
            }
            prev = cur;
            cur = cur.next;
        }
        System.out.println("Task " + id + " not found");
    }

    // ---------- 3. View current task, then move to the next ----------
    public void viewAndMoveNext() {
        if (current == null) { System.out.println("No tasks"); return; }
        System.out.println("Current: " + current);
        current = current.next;    // circular, so it never becomes null
    }

    // ---------- 4. Display all tasks from head ----------
    public void display() {
        if (tail == null) { System.out.println("No tasks"); return; }
        Task t = head();
        do {                        // do-while: print head first, stop when back at head
            System.out.println("  " + t);
            t = t.next;
        } while (t != head());
        System.out.println("  (back to head: " + head().name + ")");
    }

    // ---------- 5. Search by priority ----------
    public void searchByPriority(int p) {
        System.out.println("Tasks with priority " + p + ":");
        if (tail == null) return;
        Task t = head();
        boolean found = false;
        do {
            if (t.priority == p) { System.out.println("  " + t); found = true; }
            t = t.next;
        } while (t != head());
        if (!found) System.out.println("  none");
    }

    // ---------- Driver code ----------
    public static void main(String[] args) {
        TaskScheduler s = new TaskScheduler();
        s.addAtEnd(1, "Write report", 2, "2026-12-10");
        s.addAtEnd(2, "Fix bug", 1, "2026-12-09");
        s.addAtBeginning(3, "Email team", 3, "2026-12-08");
        s.addAtPosition(2, 4, "Code review", 1, "2026-12-11");

        System.out.println("--- All tasks ---");
        s.display();

        System.out.println("\n--- Round through tasks (6 moves) ---");
        for (int i = 0; i < 6; i++) s.viewAndMoveNext(); // wraps around

        System.out.println();
        s.searchByPriority(1);

        System.out.println();
        s.removeById(2);
        s.removeById(99);
        s.display();
    }
}