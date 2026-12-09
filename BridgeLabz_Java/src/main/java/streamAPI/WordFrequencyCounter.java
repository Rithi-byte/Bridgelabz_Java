package streamAPI;

import java.util.Arrays;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;
import java.util.stream.Collectors;

/*
Word Frequency Counter Using Streams
Read a paragraph and a number N from the user.
Using streams and Collectors.groupingBy(), count how many times each word occurs, ignoring case and punctuation.
Display the total number of words, the number of unique words,
and the top N most frequent words, with ties sorted alphabetically.
*/
public class WordFrequencyCounter {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the paragraph:");
        String text = sc.nextLine();
        while (text.isBlank()) {
            System.out.println("Paragraph cannot be empty. Enter again:");
            text = sc.nextLine();
        }

        System.out.print("Enter N (top words to show): ");
        int n = readPositiveInt(sc);

        // split on anything that is not a letter or digit, and drop empty pieces
        Map<String, Long> frequency = Arrays.stream(text.toLowerCase().split("[^a-z0-9]+"))
                .filter(w -> !w.isEmpty())
                // groupingBy with counting() builds word -> count
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        long totalWords = frequency.values().stream().mapToLong(Long::longValue).sum();
        System.out.println("Total words  : " + totalWords);
        System.out.println("Unique words : " + frequency.size());
        System.out.println("Top " + n + " words:");

        // sort by count descending, then word ascending, and keep the first N
        frequency.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                        .thenComparing(Map.Entry.comparingByKey()))
                .limit(n)
                .forEach(e -> System.out.println(" " + e.getKey() + " -> " + e.getValue()));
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