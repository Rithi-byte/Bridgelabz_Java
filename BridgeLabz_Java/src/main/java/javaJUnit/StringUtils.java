package javaJUnit;

import java.util.Scanner;

/*
String Utility Methods for Parameterized Testing
Create a StringUtils class with the static methods
reverse, isPalindrome, countVowels, capitalizeWords and isNullOrBlank.
isPalindrome must ignore case, spaces and punctuation.
capitalizeWords must convert the first letter of every word to uppercase and the rest to lowercase, removing extra spaces.
*/
public class StringUtils {

    public static String reverse(String s) {
        if (s == null) return null;
        return new StringBuilder(s).reverse().toString();
    }

    public static boolean isPalindrome(String s) {
        if (s == null) return false;
        // keep only letters and digits, in lowercase
        String clean = s.replaceAll("[^A-Za-z0-9]", "").toLowerCase();
        return !clean.isEmpty() && clean.equals(reverse(clean));
    }

    public static int countVowels(String s) {
        if (s == null) return 0;
        // remove everything except vowels and count what is left
        return s.replaceAll("[^aeiouAEIOU]", "").length();
    }

    public static String capitalizeWords(String s) {
        if (isNullOrBlank(s)) return s;
        StringBuilder sb = new StringBuilder();
        for (String word : s.trim().toLowerCase().split("\\s+")) {
            sb.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1)).append(" ");
        }
        return sb.toString().trim();
    }

    public static boolean isNullOrBlank(String s) {
        return s == null || s.isBlank();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = sc.nextLine();

        if (isNullOrBlank(text)) {
            System.out.println("Text is blank.");
        } else {
            System.out.println("Reversed    : " + reverse(text));
            System.out.println("Palindrome  : " + isPalindrome(text));
            System.out.println("Vowels      : " + countVowels(text));
            System.out.println("Capitalized : " + capitalizeWords(text));
        }
        sc.close();
    }
}