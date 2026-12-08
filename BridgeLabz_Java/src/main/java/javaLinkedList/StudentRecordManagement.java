package javaLinkedList;

/*
 * ===================================================================
 * QUESTION 1 : Singly Linked List - Student Record Management
 * ===================================================================
 * Each node stores: Roll Number, Name, Age, Grade.
 * Operations:
 *   1. Add a student at the beginning, end, or a specific position
 *   2. Delete a student by Roll Number
 *   3. Search a student by Roll Number
 *   4. Display all students
 *   5. Update a student's grade by Roll Number
 *
 *
 * ===================================================================
 */
public class StudentRecordManagement {

    /*
     * Node class : one student record.
     * 'next' points to the following student (null for the last one).
     */
    static class Student {
        int rollNo;          // unique roll number
        String name;         // student name
        int age;             // student age
        char grade;          // grade like 'A', 'B'
        Student next;        // pointer to next node

        Student(int rollNo, String name, int age, char grade) {
            this.rollNo = rollNo;
            this.name = name;
            this.age = age;
            this.grade = grade;
            this.next = null; // new node points nowhere yet
        }
    }

    private Student head; // first node of the list

    // ---------- 1a. Add at beginning : O(1) ----------
    public void addAtBeginning(int rollNo, String name, int age, char grade) {
        Student node = new Student(rollNo, name, age, grade);
        node.next = head;   // new node points to old head
        head = node;        // new node becomes head
    }

    // ---------- 1b. Add at end : O(n) ----------
    public void addAtEnd(int rollNo, String name, int age, char grade) {
        Student node = new Student(rollNo, name, age, grade);
        if (head == null) {          // empty list -> node becomes head
            head = node;
            return;
        }
        Student temp = head;
        while (temp.next != null) {  // walk to the last node
            temp = temp.next;
        }
        temp.next = node;            // last node now points to new node
    }

    /*
     * ---------- 1c. Add at a specific position (1-based) ----------
     * position 1 = beginning. If position > size+1 we report an error.
     * Steps: stop at node (position-1), then re-link pointers.
     */
    public void addAtPosition(int position, int rollNo, String name, int age, char grade) {
        if (position < 1) {
            System.out.println("Invalid position!");
            return;
        }
        if (position == 1) {         // same as adding at beginning
            addAtBeginning(rollNo, name, age, grade);
            return;
        }
        Student temp = head;
        // move to the node just BEFORE the target position
        for (int i = 1; i < position - 1 && temp != null; i++) {
            temp = temp.next;
        }
        if (temp == null) {
            System.out.println("Position " + position + " is out of range!");
            return;
        }
        Student node = new Student(rollNo, name, age, grade);
        node.next = temp.next;       // new node -> the node after temp
        temp.next = node;            // temp -> new node
    }

    // ---------- 2. Delete by roll number ----------
    public void deleteByRollNo(int rollNo) {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }
        if (head.rollNo == rollNo) { // deleting the head node
            head = head.next;
            System.out.println("Deleted roll no " + rollNo);
            return;
        }
        Student prev = head;
        // find the node whose NEXT is the one to delete
        while (prev.next != null && prev.next.rollNo != rollNo) {
            prev = prev.next;
        }
        if (prev.next == null) {
            System.out.println("Roll no " + rollNo + " not found!");
        } else {
            prev.next = prev.next.next; // skip over the deleted node
            System.out.println("Deleted roll no " + rollNo);
        }
    }

    // ---------- 3. Search by roll number ----------
    public Student search(int rollNo) {
        Student temp = head;
        while (temp != null) {
            if (temp.rollNo == rollNo) return temp; // found
            temp = temp.next;
        }
        return null; // not found
    }

    // ---------- 4. Display all records ----------
    public void display() {
        if (head == null) {
            System.out.println("No student records.");
            return;
        }
        System.out.println("Roll | Name       | Age | Grade");
        Student temp = head;
        while (temp != null) {
            System.out.printf("%-4d | %-10s | %-3d | %c%n",
                    temp.rollNo, temp.name, temp.age, temp.grade);
            temp = temp.next;
        }
    }

    // ---------- 5. Update grade by roll number ----------
    public void updateGrade(int rollNo, char newGrade) {
        Student s = search(rollNo);   // reuse search
        if (s == null) {
            System.out.println("Roll no " + rollNo + " not found!");
        } else {
            s.grade = newGrade;
            System.out.println("Updated grade of roll no " + rollNo + " to " + newGrade);
        }
    }

    // ---------- Driver code ----------
    public static void main(String[] args) {
        StudentRecordManagement list = new StudentRecordManagement();

        list.addAtEnd(101, "Arun", 20, 'B');
        list.addAtEnd(102, "Divya", 21, 'A');
        list.addAtBeginning(100, "Karthik", 19, 'C');
        list.addAtPosition(3, 105, "Meena", 20, 'A');

        System.out.println("--- All Students ---");
        list.display();

        System.out.println("\n--- Search 105 ---");
        Student s = list.search(105);
        System.out.println(s != null ? "Found: " + s.name : "Not found");

        System.out.println("\n--- Update & Delete ---");
        list.updateGrade(101, 'A');
        list.deleteByRollNo(100);
        list.deleteByRollNo(999);

        System.out.println("\n--- Final List ---");
        list.display();
    }
}