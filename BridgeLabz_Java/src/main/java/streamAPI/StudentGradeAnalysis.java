package streamAPI;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.stream.Collectors;

/*
Student Grade Analysis Using Collectors
Read the name, department and marks of N students from the user.
Using streams, display:
the average marks per department, pass and fail students using partitioningBy() (pass mark 40),
the topper of each department, the grade of each student (A >= 90, B >= 75, C >= 40, else F),
and the overall class average.
*/
class Student {
    private final String name;
    private final String department;
    private final double marks;

    Student(String name, String department, double marks) {
        this.name = name;
        this.department = department;
        this.marks = marks;
    }

    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getMarks() { return marks; }
}

public class StudentGradeAnalysis {

    // converts marks to a letter grade
    private static String grade(double marks) {
        if (marks >= 90) return "A";
        if (marks >= 75) return "B";
        if (marks >= 40) return "C";
        return "F";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Student> students = new ArrayList<>();

        System.out.print("How many students? ");
        int n = readIntInRange(sc, 1, 1000);

        for (int i = 1; i <= n; i++) {
            System.out.print("Student " + i + " name: ");
            String name = readNonEmpty(sc);
            System.out.print("Student " + i + " department: ");
            String dept = readNonEmpty(sc).toUpperCase();
            System.out.print("Student " + i + " marks (0-100): ");
            double marks = readMarks(sc);
            students.add(new Student(name, dept, marks));
        }

        // TreeMap keeps departments in alphabetical order
        Map<String, Double> avgByDept = students.stream()
                .collect(Collectors.groupingBy(Student::getDepartment, TreeMap::new,
                        Collectors.averagingDouble(Student::getMarks)));

        // partitioningBy splits into exactly two groups: true and false
        Map<Boolean, List<String>> passFail = students.stream()
                .collect(Collectors.partitioningBy(s -> s.getMarks() >= 40,
                        Collectors.mapping(Student::getName, Collectors.toList())));

        // maxBy returns an Optional because a group could be empty
        Map<String, Optional<Student>> toppers = students.stream()
                .collect(Collectors.groupingBy(Student::getDepartment, TreeMap::new,
                        Collectors.maxBy(Comparator.comparingDouble(Student::getMarks))));

        double classAvg = students.stream().mapToDouble(Student::getMarks).average().orElse(0);

        System.out.println("\nAverage by department:");
        avgByDept.forEach((dept, avg) -> System.out.printf(" %s -> %.2f%n", dept, avg));

        System.out.println("Passed : " + passFail.get(true));
        System.out.println("Failed : " + passFail.get(false));

        System.out.println("Toppers:");
        toppers.forEach((dept, s) -> s.ifPresent(st ->
                System.out.println(" " + dept + " -> " + st.getName() + " (" + st.getMarks() + ")")));

        System.out.println("Grades:");
        students.stream()
                .map(s -> " " + s.getName() + " -> " + grade(s.getMarks()))
                .forEach(System.out::println);

        System.out.printf("Class average: %.2f%n", classAvg);
        sc.close();
    }

    // keeps asking until a non-empty value is entered
    private static String readNonEmpty(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            if (!line.isEmpty()) return line;
            System.out.print("Value cannot be empty: ");
        }
    }

    // keeps asking until marks between 0 and 100 are entered
    private static double readMarks(Scanner sc) {
        while (true) {
            try {
                double value = Double.parseDouble(sc.nextLine().trim());
                if (value >= 0 && value <= 100) return value;
            } catch (NumberFormatException ignored) { }
            System.out.print("Enter marks between 0 and 100: ");
        }
    }

    // keeps asking until a number within the range is entered
    private static int readIntInRange(Scanner sc, int min, int max) {
        while (true) {
            String line = sc.nextLine().trim();
            if (line.matches("-?\\d{1,9}")) {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) return value;
            }
            System.out.print("Enter a number between " + min + " and " + max + ": ");
        }
    }
}