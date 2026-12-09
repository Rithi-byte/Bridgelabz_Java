package javaRegex;

import java.util.Arrays;
import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/*
Bad Word Censor
Write a program that reads a list of banned words and a sentence.
Replace every banned word in the sentence with asterisks of the same length.
Matching must be case-insensitive and only whole words should be replaced.
*/
public class BadWordCensor {

    public static String censor(String sentence, String[] banned) {
        // Pattern.quote escapes any special characters in the words
        String alternatives = Arrays.stream(banned)
                .map(Pattern::quote)
                .collect(Collectors.joining("|"));

        // \b ensures whole words only, so "bad" does not hit "badly"
        Pattern p = Pattern.compile("\\b(" + alternatives + ")\\b", Pattern.CASE_INSENSITIVE);

        // replace each match with the same number of stars
        return p.matcher(sentence).replaceAll(m -> "*".repeat(m.group().length()));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter banned words (comma separated): ");
        String wordsLine = sc.nextLine().trim();
        while (wordsLine.isEmpty()) {
            System.out.print("Enter at least one word: ");
            wordsLine = sc.nextLine().trim();
        }

        // split on commas with optional spaces around them
        String[] banned = wordsLine.split("\\s*,\\s*");

        System.out.println("Enter the sentence:");
        String sentence = sc.nextLine();

        System.out.println("Censored: " + censor(sentence, banned));
        sc.close();
    }
}