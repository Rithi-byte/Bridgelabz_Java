package javaMixedProblems.stringBuilderBuffer;

import java.util.Scanner;

/*
 * Case Converter using StringBuilder
 *
 * Given a sentence, use StringBuilder to convert it into:
 *   1. Toggle case  (uppercase becomes lowercase and vice versa)
 *   2. Title Case   (first letter of every word in uppercase)
 *   3. camelCase    (first word lowercase, other words start with uppercase, no spaces)
 *   4. snake_case   (all lowercase, words joined by underscores)
 */
public class StringBuilderCaseConverter {

    // 1. Toggle the case of every letter
    public static String toggleCase(String s) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isUpperCase(c)) sb.append(Character.toLowerCase(c));
            else if (Character.isLowerCase(c)) sb.append(Character.toUpperCase(c));
            else sb.append(c);                 // digits and spaces stay the same
        }
        return sb.toString();
    }

    // 2. Capitalize the first letter of each word
    public static String titleCase(String[] words) {
        StringBuilder sb = new StringBuilder();
        for (String w : words) {
            sb.append(Character.toUpperCase(w.charAt(0)))
                    .append(w.substring(1).toLowerCase())
                    .append(" ");
        }
        return sb.toString().trim();           // remove the last space
    }

    // 3. camelCase: first word all lowercase, later words capitalized
    public static String camelCase(String[] words) {
        StringBuilder sb = new StringBuilder(words[0].toLowerCase());
        for (int i = 1; i < words.length; i++) {
            sb.append(Character.toUpperCase(words[i].charAt(0)))
                    .append(words[i].substring(1).toLowerCase());
        }
        return sb.toString();
    }

    // 4. snake_case: lowercase words joined with '_'
    public static String snakeCase(String[] words) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            if (i > 0) sb.append('_');
            sb.append(words[i].toLowerCase());
        }
        return sb.toString();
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

        String[] words = sentence.split("\\s+");   // split on one or more spaces

        System.out.println("\nToggle case : " + toggleCase(sentence));
        System.out.println("Title Case  : " + titleCase(words));
        System.out.println("camelCase   : " + camelCase(words));
        System.out.println("snake_case  : " + snakeCase(words));

        sc.close();
    }
}