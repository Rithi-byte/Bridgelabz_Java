package javaRegex;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/*
Extract Email Addresses
Write a program that reads a paragraph of text and extracts all email addresses present in it.
Print the total count and each email address found.
*/
public class ExtractEmails {

    // username part, @, domain, dot, top-level domain of 2+ letters
    private static final Pattern EMAIL = Pattern.compile("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");

    public static List<String> extract(String text) {
        List<String> emails = new ArrayList<>();
        Matcher m = EMAIL.matcher(text);
        // find() moves to the next match each time it is called
        while (m.find()) {
            emails.add(m.group());
        }
        return emails;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the text:");
        String text = sc.nextLine();

        // reject empty input
        while (text.isBlank()) {
            System.out.println("Text cannot be empty. Enter again:");
            text = sc.nextLine();
        }

        List<String> emails = extract(text);
        System.out.println("Emails found: " + emails.size());
        emails.forEach(e -> System.out.println(" - " + e));
        sc.close();
    }
}