package streamAPI;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.stream.Collectors;

/*
Extract Unique Words from Sentences Using flatMap
Read N sentences from the user.
Use flatMap() to convert the list of sentences into a single stream of words, ignoring case and punctuation.
Display the total number of words, the distinct words in sorted order,
and the distinct words grouped by their first letter.
*/
public class FlatMapSentences {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> sentences = new ArrayList<>();

        System.out.print("How many sentences? ");
        int n = readPositiveInt(sc);

        for (int i = 1; i <= n; i++) {
            System.out.print("Sentence " + i + ": ");
            sentences.add(sc.nextLine());
        }

        // flatMap turns Stream<String sentence> into Stream<String word>
        List<String> allWords = sentences.stream()
                .flatMap(s -> Arrays.stream(s.toLowerCase().split("[^a-z0-9]+")))
                .filter(w -> !w.isEmpty())
                .collect(Collectors.toList());

        List<String> distinctSorted = allWords.stream()
                .distinct()
                .sorted()
                .collect(Collectors.toList());

        // group the distinct words by their first character
        Map<Character, List<String>> byLetter = distinctSorted.stream()
                .collect(Collectors.groupingBy(w -> w.charAt(0), TreeMap::new, Collectors.toList()));

        System.out.println("\nTotal words    : " + allWords.size());
        System.out.println("Distinct words : " + distinctSorted.size() + " " + distinctSorted);
        System.out.println("Grouped by first letter:");
        byLetter.forEach((letter, words) -> System.out.println(" " + letter + " = " + words));
        sc.close();
    }

    // keeps asking until a positive whole number is entered
    private static int readPositiveInt(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            if (line.matches("[1-9]\\d{0,5}")) return Integer.parseInt(line);
            System.out.print("Enter a positive number: ");
        }
    }
}