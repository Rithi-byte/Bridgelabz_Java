package javaMixedProblems.stringBuilderBuffer;

import java.util.Scanner;

/*
 * String Compression and Decompression using StringBuilder
 *
 * Given a string containing only letters, use StringBuilder to:
 *   1. Compress it by replacing each group of repeated characters with the
 *      character followed by its count. Example: "aaabbc" -> "a3b2c1"
 *   2. Display the compressed string only if it is shorter than the original,
 *      otherwise display the original string.
 *   3. Decompress the compressed string back to the original string.
 */
public class StringBuilderCompression {

    // 1. Compress: count each run of the same character
    public static String compress(String s) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < s.length()) {
            char c = s.charAt(i);
            int count = 0;
            while (i < s.length() && s.charAt(i) == c) {  // count this run
                count++;
                i++;
            }
            sb.append(c).append(count);                   // e.g. 'a' + 3 -> "a3"
        }
        return sb.toString();
    }

    // 3. Decompress: read a character, then its number, and repeat it
    public static String decompress(String s) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < s.length()) {
            char c = s.charAt(i++);
            int count = 0;
            while (i < s.length() && Character.isDigit(s.charAt(i))) {
                count = count * 10 + (s.charAt(i++) - '0'); // supports counts like 12
            }
            for (int k = 0; k < count; k++) sb.append(c);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string (letters only): ");
        String s = sc.nextLine().trim();
        if (s.isEmpty() || !s.matches("[a-zA-Z]+")) {     // only letters are allowed
            System.out.println("Invalid input. Enter letters only.");
            sc.close();
            return;
        }

        String compressed = compress(s);

        System.out.println("\nOriginal     : " + s + " (length " + s.length() + ")");
        System.out.println("Compressed   : " + compressed + " (length " + compressed.length() + ")");

        // 2. use the shorter one
        if (compressed.length() < s.length())
            System.out.println("Result       : " + compressed + " (compression saves space)");
        else
            System.out.println("Result       : " + s + " (compression not useful)");

        System.out.println("Decompressed : " + decompress(compressed));

        sc.close();
    }
}