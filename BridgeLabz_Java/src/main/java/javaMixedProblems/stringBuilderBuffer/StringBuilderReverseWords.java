package javaMixedProblems.stringBuilderBuffer;

import java.util.Scanner;

/*
 * Reverse Words in a Sentence using StringBuilder
 *
 * Given a sentence, use StringBuilder to:
 *   1. Reverse the order of the words.
 *   2. Reverse each word while keeping the word order the same.
 *   3. Reverse the entire sentence.
 * Extra spaces between words should be treated as a single space.
 */
public class StringBuilderReverseWords {

    // 1. Reverse the order of the words
    public static String reverseWordOrder(String[] words) {
        StringBuilder sb = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {   // start from the last word
            sb.append(words[i]);
            if (i > 0) sb.append(" ");                  // no trailing space after the last word
        }
        return sb.toString();
    }

    // 2. Reverse each word but keep the word order
    public static String reverseEachWord(String[] words) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            sb.append(new StringBuilder(words[i]).reverse()); // reverse just this word
            if (i < words.length - 1) sb.append(" ");
        }
        return sb.toString();
    }

    // 3. Reverse the whole sentence character by character
    public static String reverseSentence(String[] words) {
        return new StringBuilder(String.join(" ", words)).reverse().toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine().trim();
        if (sentence.isEmpty()) {
            System.out.println("Sentence is empty.");
            sc.close();
            return;
        }

        String[] words = sentence.split("\\s+");        // split on one or more spaces

        System.out.println("\nWord order reversed : " + reverseWordOrder(words));
        System.out.println("Each word reversed  : " + reverseEachWord(words));
        System.out.println("Sentence reversed   : " + reverseSentence(words));

        sc.close();
    }
}