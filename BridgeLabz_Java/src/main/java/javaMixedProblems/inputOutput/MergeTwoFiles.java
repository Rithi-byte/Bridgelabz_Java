package javaMixedProblems.inputOutput;

import java.io.*;
import java.util.Scanner;

/*
 * Merge Two Files
 *
 * Write a program that merges the contents of two text files into a third file.
 * The user chooses the merge type:
 *   1. Sequential merge - all lines of the first file followed by all lines of the second file
 *   2. Alternate merge  - one line from the first file, then one from the second, and so on
 * Display the content of the merged file and the total number of lines written.
 * If any input file does not exist, display an error message.
 */
public class MergeTwoFiles {

    // 1. Sequential: copy file1, then file2
    static int mergeSequential(String f1, String f2, String out) throws IOException {
        int count = 0;
        try (BufferedReader r1 = new BufferedReader(new FileReader(f1));
             BufferedReader r2 = new BufferedReader(new FileReader(f2));
             PrintWriter pw = new PrintWriter(new FileWriter(out))) {
            String line;
            while ((line = r1.readLine()) != null) { pw.println(line); count++; }
            while ((line = r2.readLine()) != null) { pw.println(line); count++; }
        }
        return count;
    }

    // 2. Alternate: one line from each file in turn
    static int mergeAlternate(String f1, String f2, String out) throws IOException {
        int count = 0;
        try (BufferedReader r1 = new BufferedReader(new FileReader(f1));
             BufferedReader r2 = new BufferedReader(new FileReader(f2));
             PrintWriter pw = new PrintWriter(new FileWriter(out))) {
            String a = r1.readLine(), b = r2.readLine();
            while (a != null || b != null) {        // keep going until BOTH files run out
                if (a != null) { pw.println(a); count++; a = r1.readLine(); }
                if (b != null) { pw.println(b); count++; b = r2.readLine(); }
            }
        }
        return count;
    }

    // Print the merged file
    static void display(String file) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            System.out.println("\n--- " + file + " ---");
            while ((line = br.readLine()) != null) System.out.println(line);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first file path: ");
        String f1 = sc.nextLine().trim();
        System.out.print("Enter second file path: ");
        String f2 = sc.nextLine().trim();
        System.out.print("Enter output file path: ");
        String out = sc.nextLine().trim();

        // both input files must exist
        if (!new File(f1).exists() || !new File(f2).exists()) {
            System.out.println("One or both input files do not exist.");
            sc.close();
            return;
        }

        System.out.println("1. Sequential merge\n2. Alternate merge");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        try {
            int lines;
            if (choice == 1) lines = mergeSequential(f1, f2, out);
            else if (choice == 2) lines = mergeAlternate(f1, f2, out);
            else {
                System.out.println("Invalid choice");
                sc.close();
                return;
            }
            display(out);
            System.out.println("\nTotal lines written: " + lines);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}