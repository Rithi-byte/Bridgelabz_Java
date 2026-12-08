package javaMixedProblems.inputOutput;

import java.io.*;
import java.util.Scanner;

/*
 * File Operations Menu
 *
 * Create a menu-driven program that works on a file whose name is entered by the user
 * and supports the following operations:
 *   1. Create the file
 *   2. Write content to the file (overwrite existing content)
 *   3. Append content to the file
 *   4. Read and display the file content with line numbers
 *   5. Display file information (path, size, readable, writable)
 *   6. Delete the file
 * The user types multiple lines of content and ends input with the word END.
 * All file errors must be handled with suitable messages.
 */
public class FileOperationsMenu {

    // Read lines from the user until they type END
    static String readContent(Scanner sc) {
        System.out.println("Enter content (type END on a new line to finish):");
        StringBuilder sb = new StringBuilder();
        String line;
        while (!(line = sc.nextLine()).equals("END")) {
            sb.append(line).append(System.lineSeparator());
        }
        return sb.toString();
    }

    // append = false overwrites the file, append = true adds to the end
    static void writeToFile(File file, String content, boolean append) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, append))) {
            bw.write(content);
        }
    }

    // Print every line with its line number
    static void readFile(File file) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int no = 0;
            System.out.println("--- " + file.getName() + " ---");
            while ((line = br.readLine()) != null) {
                System.out.println(++no + ": " + line);
            }
            if (no == 0) System.out.println("(file is empty)");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter file name: ");
        File file = new File(sc.nextLine().trim());
        int choice;

        do {
            System.out.println("\n--- File Menu (" + file.getName() + ") ---");
            System.out.println("1. Create  2. Write  3. Append  4. Read");
            System.out.println("5. Info    6. Delete 0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();   // consume the leftover newline

            try {
                switch (choice) {
                    case 1:
                        // createNewFile() returns false if the file already exists
                        System.out.println(file.createNewFile() ? "File created" : "File already exists");
                        break;
                    case 2:
                        writeToFile(file, readContent(sc), false);
                        System.out.println("Content written (old content replaced)");
                        break;
                    case 3:
                        writeToFile(file, readContent(sc), true);
                        System.out.println("Content appended");
                        break;
                    case 4:
                        if (!file.exists()) System.out.println("File does not exist");
                        else readFile(file);
                        break;
                    case 5:
                        if (!file.exists()) { System.out.println("File does not exist"); break; }
                        System.out.println("Path     : " + file.getAbsolutePath());
                        System.out.println("Size     : " + file.length() + " bytes");
                        System.out.println("Readable : " + file.canRead());
                        System.out.println("Writable : " + file.canWrite());
                        break;
                    case 6:
                        System.out.println(file.delete() ? "File deleted" : "File not found / could not delete");
                        break;
                    case 0:
                        System.out.println("Exiting...");
                        break;
                    default:
                        System.out.println("Invalid choice");
                }
            } catch (IOException e) {
                System.out.println("File error: " + e.getMessage());
            }
        } while (choice != 0);

        sc.close();
    }
}