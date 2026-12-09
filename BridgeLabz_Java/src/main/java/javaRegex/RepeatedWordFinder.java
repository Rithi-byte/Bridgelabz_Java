package javaRegex;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/*
Repeated Word Finder
Write a program that finds consecutive repeated words in a sentence, such as "is is" or "the The".
Print each repeated group and then print the sentence with the duplicates removed.
*/
public class RepeatedWordFinder {

    // (\w+) captures a word; (\s+\1\b)+ matches one or more repeats of the same word
    private static final Pattern REPEAT = Pattern.compile("\\b(\\w+)(\\s+\\1\\b)+", Pattern.CASE_INSENSITIVE);

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the sentence:");
        String sentence = sc.nextLine();
        while (sentence.isBlank()) {
            System.out.println("Sentence cannot be empty. Enter again:");
            sentence = sc.nextLine();
        }

        Matcher m = REPEAT.matcher(sentence);
        boolean found = false;

        // list every repeated group
        while (m.find()) {
            System.out.println("Repeated: \"" + m.group() + "\"");
            found = true;
        }

        if (!found) {
            System.out.println("No repeated words found.");
        } else {
            // $1 keeps only the first occurrence of the word
            System.out.println("Cleaned: " + REPEAT.matcher(sentence).replaceAll("$1"));
        }
        sc.close();
    }
}