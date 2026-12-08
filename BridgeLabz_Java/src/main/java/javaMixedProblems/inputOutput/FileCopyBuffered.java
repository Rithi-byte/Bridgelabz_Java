package javaMixedProblems.inputOutput;

import java.io.*;
import java.util.Scanner;

/*
 * File Copy using Byte Streams and Buffered Streams
 *
 * Write a program that copies the contents of a source file to a destination file.
 * Implement the copy in two ways:
 *   1. Using FileInputStream and FileOutputStream, reading one byte at a time.
 *   2. Using BufferedInputStream and BufferedOutputStream with a byte array buffer.
 * Display the number of bytes copied and the time taken by each method.
 * If the source file does not exist, display an error message.
 */
public class FileCopyBuffered {

    // 1. Unbuffered: every read() / write() goes straight to the disk
    public static long copyByteByByte(String src, String dest) throws IOException {
        long count = 0;
        try (FileInputStream in = new FileInputStream(src);
             FileOutputStream out = new FileOutputStream(dest)) {   // try-with-resources closes both streams
            int b;
            while ((b = in.read()) != -1) {   // -1 means end of file
                out.write(b);
                count++;
            }
        }
        return count;
    }

    // 2. Buffered: read and write 8 KB at a time
    public static long copyBuffered(String src, String dest) throws IOException {
        long count = 0;
        try (BufferedInputStream in = new BufferedInputStream(new FileInputStream(src));
             BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(dest))) {
            byte[] buffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = in.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);  // write only the bytes we actually read
                count += bytesRead;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter source file path: ");
        String src = sc.nextLine().trim();
        System.out.print("Enter destination file path: ");
        String dest = sc.nextLine().trim();

        // check that the source file exists before copying
        if (!new File(src).exists()) {
            System.out.println("Source file not found: " + src);
            sc.close();
            return;
        }

        try {
            long start = System.nanoTime();
            long bytes1 = copyByteByByte(src, dest);
            long time1 = (System.nanoTime() - start) / 1_000_000;    // nanoseconds -> milliseconds

            start = System.nanoTime();
            long bytes2 = copyBuffered(src, dest);
            long time2 = (System.nanoTime() - start) / 1_000_000;

            System.out.println("\nByte-by-byte copy : " + bytes1 + " bytes in " + time1 + " ms");
            System.out.println("Buffered copy     : " + bytes2 + " bytes in " + time2 + " ms");
            System.out.println("File copied to    : " + new File(dest).getAbsolutePath());
        } catch (IOException e) {
            System.out.println("Error while copying: " + e.getMessage());
        }

        sc.close();
    }
}