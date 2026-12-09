package javaRegex;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/*
Hashtag and Mention Extractor
Write a program that reads a social media post and extracts all hashtags (words starting with #)
and all mentions (words starting with @) separately.
*/
public class HashtagMentionExtractor {

    // # or @ followed by word characters; group 1 holds the word without the symbol
    private static final Pattern HASHTAG = Pattern.compile("#(\\w+)");
    private static final Pattern MENTION = Pattern.compile("(?<![\\w.])@(\\w+)");

    // prints every group(1) match of the pattern
    private static void printMatches(String label, Pattern pattern, String text) {
        Matcher m = pattern.matcher(text);
        int count = 0;
        System.out.println(label + ":");
        while (m.find()) {
            System.out.println(" - " + m.group(1));
            count++;
        }
        if (count == 0) System.out.println(" (none)");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the post:");
        String post = sc.nextLine();

        // reject empty input
        while (post.isBlank()) {
            System.out.println("Post cannot be empty. Enter again:");
            post = sc.nextLine();
        }

        printMatches("Hashtags", HASHTAG, post);
        // lookbehind (?<![\w.]) skips @ that is part of an email address
        printMatches("Mentions", MENTION, post);
        sc.close();
    }
}