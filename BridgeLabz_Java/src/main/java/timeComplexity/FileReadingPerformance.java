package timeComplexity;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/*
 * Large File Reading Efficiency
 *
 * Compare FileReader (character stream) and InputStreamReader (byte stream
 * converted to characters) when reading a large file.
 *   1. FileReader: reads the file one character at a time.
 *   2. InputStreamReader: reads bytes from a FileInputStream and converts them
 *      to characters using a buffer.
 * The user can either generate a test file of a given size in MB or enter the
 * path of an existing file.
 * Display the number of characters read and the time taken by each approach.
 */
public class FileReadingPerformance {

    static final String TEST_FILE = "performance_test.txt";

    // Write lines of text until the file reaches the requested size
    static void generateFile(String path, int sizeMB) throws IOException {
        long targetBytes = (long) sizeMB * 1024 * 1024;
        String line = "The quick brown fox jumps over the lazy dog 0123456789\n";
        long written = 0;
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            while (written < targetBytes) {
                bw.write(line);
                written += line.length();
            }
        }
    }

    // 1. FileReader: one read() call per character
    static long readWithFileReader(String path) throws IOException {
        long count = 0;
        try (FileReader fr = new FileReader(path, StandardCharsets.UTF_8)) {
            while (fr.read() != -1) count++;
        }
        return count;
    }

    // 2. InputStreamReader: read bytes and decode them into an 8 KB char buffer
    static long readWithInputStreamReader(String path) throws IOException {
        long count = 0;
        try (InputStreamReader isr = new InputStreamReader(
                new FileInputStream(path), StandardCharsets.UTF_8)) {
            char[] buffer = new char[8192];
            int n;
            while ((n = isr.read(buffer)) != -1) count += n;   // n = characters read this time
        }
        return count;
    }

    static String ms(long nanos) {
        return String.format("%.3f ms", nanos / 1_000_000.0);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Generate a test file");
        System.out.println("2. Use an existing file");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine();   // consume the leftover newline

        String path;
        boolean generated = false;

        try {
            if (choice == 1) {
                System.out.print("Enter file size in MB (1 - 1024): ");
                int mb = sc.nextInt();
                if (mb < 1 || mb > 1024) {
                    System.out.println("Size must be between 1 and 1024 MB.");
                    sc.close();
                    return;
                }
                path = TEST_FILE;
                System.out.println("Generating " + mb + " MB file...");
                generateFile(path, mb);
                generated = true;
            } else if (choice == 2) {
                System.out.print("Enter file path: ");
                path = sc.nextLine().trim();
                if (!new File(path).exists()) {
                    System.out.println("File not found: " + path);
                    sc.close();
                    return;
                }
            } else {
                System.out.println("Invalid choice");
                sc.close();
                return;
            }

            double sizeMB = new File(path).length() / (1024.0 * 1024.0);
            System.out.printf("%nFile size: %.2f MB%n", sizeMB);

            long start = System.nanoTime();
            long c1 = readWithFileReader(path);
            long t1 = System.nanoTime() - start;

            start = System.nanoTime();
            long c2 = readWithInputStreamReader(path);
            long t2 = System.nanoTime() - start;

            System.out.printf("%n%-20s | %-15s | %s%n", "Method", "Characters", "Time");
            System.out.println("---------------------------------------------------");
            System.out.printf("%-20s | %-15d | %s%n", "FileReader", c1, ms(t1));
            System.out.printf("%-20s | %-15d | %s%n", "InputStreamReader", c2, ms(t2));

            System.out.println("\nResult: InputStreamReader with a buffer is more efficient for large files.");
            System.out.println("FileReader is simple and fine for small text files.");

            if (generated) new File(path).delete();   // remove the test file
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }

        sc.close();
    }
}