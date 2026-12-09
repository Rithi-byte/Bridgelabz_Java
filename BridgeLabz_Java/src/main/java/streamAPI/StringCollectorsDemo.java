package streamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;

/*
String Processing with Collectors
Read a comma-separated list of words from the user.
Using streams and collectors, display:
the distinct words joined with joining(), the distinct words in uppercase grouped by length,
the longest word, the palindrome words, the total number of characters,
and the count of each word using toMap() with a merge function.
*/
public class StringCollectorsDemo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter words separated by commas: ");
        String line = sc.nextLine().trim();
        while (line.isEmpty()) {
            System.out.print("Enter at least one word: ");
            line = sc.nextLine().trim();
        }
        List<String> words = Arrays.asList(line.toLowerCase().split("\\s*,\\s*"));

        // joining(delimiter, prefix, suffix)
        String joined = words.stream().distinct().collect(Collectors.joining(", ", "{", "}"));

        // mapping() transforms each word before collecting it into the group
        Map<Integer, List<String>> byLength = words.stream()
                .distinct()
                .collect(Collectors.groupingBy(String::length, TreeMap::new,
                        Collectors.mapping(String::toUpperCase, Collectors.toList())));

        String longest = words.stream()
                .max(Comparator.comparingInt(String::length))
                .orElse("");

        List<String> palindromes = words.stream()
                .distinct()
                .filter(w -> new StringBuilder(w).reverse().toString().equals(w))
                .collect(Collectors.toList());

        int totalChars = words.stream().mapToInt(String::length).sum();

        // merge function Integer::sum adds up counts when the same key appears again
        Map<String, Integer> counts = words.stream()
                .collect(Collectors.toMap(Function.identity(), w -> 1, Integer::sum, LinkedHashMap::new));

        System.out.println("Joined         : " + joined);
        System.out.println("By length      : " + byLength);
        System.out.println("Longest word   : " + longest);
        System.out.println("Palindromes    : " + palindromes);
        System.out.println("Total chars    : " + totalChars);
        System.out.println("Word counts    : " + counts);
        sc.close();
    }
}