package javaStacksQueueHashmap.hashmap;
import java.util.*;

/*
 * First Non-Repeating and First Repeating Character
 *
 * Given a string, implement the following:
 *   1. Find the first character that does not repeat anywhere in the string.
 *   2. Find the first character (in order of appearance) that repeats.
 *   3. Display the frequency of every character.
 * If no such character exists, display "None".
 */
public class FirstNonRepeatingCharacter {

    // LinkedHashMap remembers the order in which characters first appeared
    public static Map<Character, Integer> frequency(String s) {
        Map<Character, Integer> freq = new LinkedHashMap<>();
        for (char c : s.toCharArray()) {
            if (c == ' ') continue;                 // skip spaces
            freq.merge(c, 1, Integer::sum);
        }
        return freq;
    }

    public static String firstNonRepeating(Map<Character, Integer> freq) {
        for (Map.Entry<Character, Integer> e : freq.entrySet()) {
            if (e.getValue() == 1) return String.valueOf(e.getKey()); // appears only once
        }
        return "None";
    }

    public static String firstRepeating(Map<Character, Integer> freq) {
        for (Map.Entry<Character, Integer> e : freq.entrySet()) {
            if (e.getValue() > 1) return String.valueOf(e.getKey());  // appears more than once
        }
        return "None";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String s = sc.nextLine();               // reads the whole line, including spaces
        if (s.trim().isEmpty()) {
            System.out.println("String is empty.");
            sc.close();
            return;
        }

        Map<Character, Integer> freq = frequency(s);

        System.out.println("\nFrequency           : " + freq);
        System.out.println("First non-repeating : " + firstNonRepeating(freq));
        System.out.println("First repeating     : " + firstRepeating(freq));

        sc.close();
    }
}