package lambdaExpression;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

/*
Sort Employees Using Comparator Lambdas
Read the details of N employees (name, department, salary, age) from the user.
Using Comparator lambdas and Comparator.comparing(), sort and display the employees by:
name, salary in descending order, age, and department followed by salary in descending order.
*/
class Employee {
    private final String name;
    private final String department;
    private final double salary;
    private final int age;

    Employee(String name, String department, double salary, int age) {
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.age = age;
    }

    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }
    public int getAge() { return age; }

    @Override
    public String toString() {
        return String.format("%-10s %-10s %10.2f %4d", name, department, salary, age);
    }
}

public class ComparatorEmployeeSort {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Employee> employees = new ArrayList<>();

        System.out.print("How many employees? ");
        int n = readIntInRange(sc, 1, 1000);

        for (int i = 1; i <= n; i++) {
            System.out.println("Employee " + i + ":");
            System.out.print("  Name: ");
            String name = readNonEmpty(sc);
            System.out.print("  Department: ");
            String dept = readNonEmpty(sc);
            System.out.print("  Salary: ");
            double salary = readPositiveDouble(sc);
            System.out.print("  Age: ");
            int age = readIntInRange(sc, 18, 70);
            employees.add(new Employee(name, dept, salary, age));
        }

        while (true) {
            System.out.println("\n1. By Name  2. By Salary (High-Low)  3. By Age  4. By Dept, then Salary  5. Exit");
            System.out.print("Choose: ");
            int choice = readIntInRange(sc, 1, 5);
            if (choice == 5) break;

            // build a Comparator using lambdas and method references
            Comparator<Employee> comparator = switch (choice) {
                case 1 -> Comparator.comparing(Employee::getName, String.CASE_INSENSITIVE_ORDER);
                case 2 -> Comparator.comparingDouble(Employee::getSalary).reversed();
                case 3 -> (a, b) -> Integer.compare(a.getAge(), b.getAge());
                // thenComparing breaks ties when departments are equal
                default -> Comparator.comparing(Employee::getDepartment)
                        .thenComparing(Comparator.comparingDouble(Employee::getSalary).reversed());
            };

            employees.sort(comparator);
            System.out.printf("%-10s %-10s %10s %4s%n", "Name", "Dept", "Salary", "Age");
            // method reference to print every employee
            employees.forEach(System.out::println);
        }
        sc.close();
    }

    // keeps asking until a non-empty value without spaces is entered
    private static String readNonEmpty(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            if (!line.isEmpty()) return line;
            System.out.print("  Value cannot be empty: ");
        }
    }

    // keeps asking until a positive decimal number is entered
    private static double readPositiveDouble(Scanner sc) {
        while (true) {
            try {
                double value = Double.parseDouble(sc.nextLine().trim());
                if (value > 0) return value;
            } catch (NumberFormatException ignored) { }
            System.out.print("  Enter a positive number: ");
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