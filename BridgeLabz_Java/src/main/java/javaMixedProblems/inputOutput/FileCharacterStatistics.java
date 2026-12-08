package javaMixedProblems.inputOutput;

import java.io.*;
import java.util.Scanner;

/*
 * File Character Statistics
 *
 * Write a program that reads a text file and displays:
 *   1. Total number of lines
 *   2. Total number of characters (excluding line breaks)
 *   3. Number of vowels and consonants
 *   4. Number of digits
 *   5. Number of whitespace characters
 *   6. Number of special characters
 *   7. The longest line and its line number
 * If the file does not exist, display an error message.
 */
public class FileCharacterStatistics {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter file path: ");
        String path = sc.nextLine().trim();

        int lines = 0, chars = 0, vowels = 0, consonants = 0, digits = 0, spaces = 0, special = 0;
        String longestLine = "";
        int longestLineNo = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {      // readLine() drops the line break
                lines++;
                chars += line.length();

                if (line.length() > longestLine.length()) { // track the longest line
                    longestLine = line;
                    longestLineNo = lines;
                }

                // sort every character into a category
                for (char c : line.toCharArray()) {
                    if (Character.isLetter(c)) {
                        if ("aeiouAEIOU".indexOf(c) != -1) vowels++;
                        else consonants++;
                    } else if (Character.isDigit(c)) {
                        digits++;
                    } else if (Character.isWhitespace(c)) {
                        spaces++;
                    } else {
                        special++;                        // punctuation, symbols, etc.
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + path);
            sc.close();
            return;
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            sc.close();
            return;
        }

        System.out.println("\n--- File Statistics ---");
        System.out.println("Lines              : " + lines);
        System.out.println("Characters         : " + chars);
        System.out.println("Vowels             : " + vowels);
        System.out.println("Consonants         : " + consonants);
        System.out.println("Digits             : " + digits);
        System.out.println("Whitespace         : " + spaces);
        System.out.println("Special characters : " + special);
        System.out.println("Longest line (#" + longestLineNo + ") : \"" + longestLine + "\"");

        sc.close();
    }
}