package javaRegex;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/*
URL Extractor
Write a program that reads a block of text and extracts all URLs starting with http or https.
For each URL, also print its domain name without "www.".
*/
public class URLExtractor {

    // group 2 captures the domain, group 4 the optional path
    private static final Pattern URL = Pattern.compile("https?://(www\\.)?([\\w-]+(\\.[\\w-]+)+)(/\\S*)?");

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the text:");
        String text = sc.nextLine();
        while (text.isBlank()) {
            System.out.println("Text cannot be empty. Enter again:");
            text = sc.nextLine();
        }

        Matcher m = URL.matcher(text);
        int count = 0;

        // print each URL with its domain
        while (m.find()) {
            count++;
            System.out.println(count + ". URL    : " + m.group());
            System.out.println("   Domain : " + m.group(2));
        }

        if (count == 0) System.out.println("No URLs found.");
        sc.close();
    }
}