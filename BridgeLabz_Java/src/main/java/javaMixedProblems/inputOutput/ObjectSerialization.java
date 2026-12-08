package javaMixedProblems.inputOutput;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/*
 * Object Serialization and Deserialization
 *
 * Create a Student class with ID, Name, Marks and Password fields.
 * Write a program to:
 *   1. Read details of N students from the user.
 *   2. Save the list of students to a file using ObjectOutputStream (serialization).
 *   3. Read the list back from the file using ObjectInputStream (deserialization).
 *   4. Display the students read from the file.
 * The Password field must not be saved to the file (use the transient keyword).
 */
public class ObjectSerialization {

    // Serializable marks the class as allowed to be written as bytes
    static class Student implements Serializable {
        private static final long serialVersionUID = 1L; // version id for the class

        int id;
        String name;
        double marks;
        transient String password;   // transient fields are NOT serialized

        Student(int id, String name, double marks, String password) {
            this.id = id;
            this.name = name;
            this.marks = marks;
            this.password = password;
        }

        @Override
        public String toString() {
            return String.format("ID: %-4d Name: %-10s Marks: %-6.1f Password: %s",
                    id, name, marks, password);
        }
    }

    // 2. Write the whole list to the file
    static void save(List<Student> list, String file) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(list);   // ArrayList is Serializable too
        }
    }

    // 3. Read the list back from the file
    @SuppressWarnings("unchecked")
    static List<Student> load(String file) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Student>) ois.readObject();   // cast back to the original type
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String file = "students.ser";

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Number must be positive.");
            sc.close();
            return;
        }

        // 1. read the student details
        List<Student> students = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            System.out.println("Student " + i + ":");
            System.out.print("  ID: ");
            int id = sc.nextInt();
            System.out.print("  Name: ");
            String name = sc.next();
            System.out.print("  Marks: ");
            double marks = sc.nextDouble();
            System.out.print("  Password: ");
            String pwd = sc.next();
            students.add(new Student(id, name, marks, pwd));
        }

        System.out.println("\nBefore saving:");
        for (Student s : students) System.out.println("  " + s);

        try {
            save(students, file);
            System.out.println("\nSaved " + students.size() + " students to " + file);

            List<Student> loaded = load(file);
            System.out.println("\nAfter reading from file:");
            for (Student s : loaded) System.out.println("  " + s);  // password prints as null
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}