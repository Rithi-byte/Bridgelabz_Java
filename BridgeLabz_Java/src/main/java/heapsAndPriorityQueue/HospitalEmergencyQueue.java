package heapsAndPriorityQueue;

import java.util.PriorityQueue;
import java.util.Scanner;

/*
 * Hospital Emergency Room Queue
 *
 * Design a hospital emergency room system using a PriorityQueue. Each patient has
 * a Name, Age, Problem and Severity level (1 to 10, where 10 is most critical).
 *   1. Add a new patient
 *   2. Treat the next patient (highest severity first; if severity is equal,
 *      the patient who arrived earlier is treated first)
 *   3. View the next patient without removing them
 *   4. Display all waiting patients in treatment order
 *   5. Display the number of waiting patients
 */
public class HospitalEmergencyQueue {

    static class Patient {
        String name, problem;
        int age, severity;
        int arrival;                     // arrival order, used to break ties

        Patient(String name, int age, String problem, int severity, int arrival) {
            this.name = name;
            this.age = age;
            this.problem = problem;
            this.severity = severity;
            this.arrival = arrival;
        }

        @Override
        public String toString() {
            return String.format("%-8s | Age %-3d | %-12s | Severity %d", name, age, problem, severity);
        }
    }

    // higher severity first; on a tie, earlier arrival first
    private final PriorityQueue<Patient> queue = new PriorityQueue<>(
            (a, b) -> a.severity != b.severity
                    ? b.severity - a.severity
                    : a.arrival - b.arrival);

    private int counter = 0;

    public void addPatient(String name, int age, String problem, int severity) {
        queue.offer(new Patient(name, age, problem, severity, ++counter));
    }

    // a PriorityQueue does not iterate in priority order, so poll from a copy
    public void displayAll() {
        if (queue.isEmpty()) { System.out.println("No patients waiting"); return; }
        PriorityQueue<Patient> copy = new PriorityQueue<>(queue);
        int pos = 1;
        while (!copy.isEmpty()) System.out.println("  " + pos++ + ". " + copy.poll());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HospitalEmergencyQueue er = new HospitalEmergencyQueue();
        int choice;

        do {
            System.out.println("\n1. Add Patient  2. Treat Next  3. View Next  4. Display All  5. Count  0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();   // consume the leftover newline

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Age: ");
                    int age = sc.nextInt(); sc.nextLine();
                    System.out.print("Problem: ");
                    String problem = sc.nextLine();
                    System.out.print("Severity (1-10): ");
                    int sev = sc.nextInt();
                    if (sev < 1 || sev > 10) {
                        System.out.println("Severity must be between 1 and 10");
                        break;
                    }
                    er.addPatient(name, age, problem, sev);
                    System.out.println(name + " added to the queue");
                    break;
                case 2:
                    if (er.queue.isEmpty()) System.out.println("No patients waiting");
                    else System.out.println("Treating: " + er.queue.poll());
                    break;
                case 3:
                    if (er.queue.isEmpty()) System.out.println("No patients waiting");
                    else System.out.println("Next: " + er.queue.peek());
                    break;
                case 4:
                    er.displayAll();
                    break;
                case 5:
                    System.out.println("Patients waiting: " + er.queue.size());
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 0);

        sc.close();
    }
}