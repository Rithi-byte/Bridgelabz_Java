package javaMixedProblems.inputOutput;

import java.io.*;
import java.util.Scanner;

/*
 * Search a Word in a File
 *
 * Write a program that reads a text file and searches for a word entered by the user.
 *   1. The search should be case-insensitive and match whole words only.
 *   2. Display every line number where the word appears along with the line.
 *   3. Display the total number of occurrences of the word.
 * If the word is not found or the file does not exist, display a suitable message.
 */
public class SearchWordInFile {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter file path: ");
        String path = sc.nextLine().trim();
        System.out.print("Enter word to search: ");
        String word = sc.nextLine().trim();

        if (word.isEmpty()) {
            System.out.println("Search word cannot be empty.");
            sc.close();
            return;
        }

        int lineNo = 0, total = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            System.out.println();
            while ((line = br.readLine()) != null) {
                lineNo++;
                int countInLine = 0;

                // split on anything that is not a letter or digit, so "Java," becomes "Java"
                for (String token : line.split("\\W+")) {
                    if (token.equalsIgnoreCase(word)) countInLine++;
                }

                if (countInLine > 0) {
                    total += countInLine;
                    System.out.println("Line " + lineNo + " (" + countInLine + "x): " + line);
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

        if (total == 0)
            System.out.println("\"" + word + "\" was not found in the file.");
        else
            System.out.println("\nTotal occurrences of \"" + word + "\": " + total);

        sc.close();
    }
}