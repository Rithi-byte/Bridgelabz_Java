package javaLinkedList;

/*
 * ===================================================================
 * QUESTION 8 : Doubly Linked List - Undo / Redo for a Text Editor
 * ===================================================================
 * Each node = one snapshot (state) of the text.
 * Operations:
 *   1. Add a new state every time the user types / performs an action
 *   2. Undo  -> move to the previous state (prev pointer)
 *   3. Redo  -> move to the next state     (next pointer)
 *   4. Display the current text
 *   5. Keep only the last N states (history limit)
 *
 *
 * ===================================================================
 */
public class TextEditorUndoRedo {

    // Node class : one text state
    static class State {
        String text;
        State prev, next;
        State(String text) { this.text = text; }
    }

    private State head;          // oldest kept state
    private State current;       // what the user sees now
    private int size = 0;        // number of states in the list
    private final int maxSize;   // history limit

    public TextEditorUndoRedo(int maxSize) {
        this.maxSize = maxSize;
        head = current = new State(""); // start with empty document
        size = 1;
    }

    // ---------- 1. Add a new state (user typed something) ----------
    public void type(String words) {
        // drop the redo history: count & cut nodes after current
        for (State s = current.next; s != null; s = s.next) size--;
        current.next = null;

        // new state = current text + typed words
        State node = new State(current.text + words);
        node.prev = current;
        current.next = node;
        current = node;
        size++;

        // ---------- 5. Enforce history limit ----------
        // remove the OLDEST states from the front
        while (size > maxSize) {
            head = head.next;
            head.prev = null;
            size--;
        }
        System.out.println("Typed \"" + words + "\"");
    }

    // ---------- 2. Undo ----------
    public void undo() {
        if (current.prev == null) {
            System.out.println("Undo: nothing to undo");
            return;
        }
        current = current.prev;
        System.out.println("Undo");
    }

    // ---------- 3. Redo ----------
    public void redo() {
        if (current.next == null) {
            System.out.println("Redo: nothing to redo");
            return;
        }
        current = current.next;
        System.out.println("Redo");
    }

    // ---------- 4. Display current text ----------
    public void show() {
        System.out.println("  Text: \"" + current.text + "\"   (history size " + size + ")");
    }

    // ---------- Driver code ----------
    public static void main(String[] args) {
        TextEditorUndoRedo ed = new TextEditorUndoRedo(5); // keep last 5 states

        ed.type("Hello");      ed.show();
        ed.type(" World");     ed.show();
        ed.type("!");          ed.show();

        ed.undo();             ed.show();
        ed.undo();             ed.show();
        ed.redo();             ed.show();

        // typing after undo clears the redo history
        ed.type(" Java");      ed.show();
        ed.redo();             // nothing to redo

        // fill beyond limit to show oldest states being dropped
        ed.type(" is");        ed.show();
        ed.type(" fun");       ed.show();
        ed.type(".");          ed.show();
        for (int i = 0; i < 6; i++) ed.undo(); // can only go back 4 steps now
        ed.show();
    }
}