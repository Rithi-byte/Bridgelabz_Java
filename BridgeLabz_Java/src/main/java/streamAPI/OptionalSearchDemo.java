package streamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/*
Searching with Optional and Match Operations
Read a comma-separated list of names from the user.
Use anyMatch(), allMatch() and noneMatch() to check:
whether any name is longer than 5 characters, whether all names start with an uppercase letter,
and whether no name contains a digit.
Find the longest name using max(), which returns an Optional.
Then let the user search repeatedly for the first name starting with a given prefix using findFirst(),
handling a missing result with Optional, until the user types exit.
*/
public class OptionalSearchDemo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter names separated by commas: ");
        String line = sc.nextLine().trim();
        while (line.isEmpty()) {
            System.out.print("Enter at least one name: ");
            line = sc.nextLine().trim();
        }
        List<String> names = Arrays.asList(line.split("\\s*,\\s*"));

        // match operations are short-circuiting and return boolean
        System.out.println("Any name longer than 5?        " + names.stream().anyMatch(n -> n.length() > 5));
        System.out.println("All start with uppercase?      " + names.stream().allMatch(n -> Character.isUpperCase(n.charAt(0))));
        System.out.println("No name contains a digit?      " + names.stream().noneMatch(n -> n.matches(".*\\d.*")));

        // max() returns Optional because the stream could be empty
        Optional<String> longest = names.stream().max(Comparator.comparingInt(String::length));
        System.out.println("Longest name: " + longest.orElse("none"));

        while (true) {
            System.out.print("\nEnter prefix to search (or exit): ");
            String prefix = sc.nextLine().trim();
            if (prefix.equalsIgnoreCase("exit")) break;

            // findFirst returns the first match wrapped in an Optional
            Optional<String> result = names.stream()
                    .filter(n -> n.toLowerCase().startsWith(prefix.toLowerCase()))
                    .findFirst();

            // ifPresentOrElse handles both found and not found cases
            result.ifPresentOrElse(
                    n -> System.out.println("Found: " + n),
                    () -> System.out.println("No name starts with '" + prefix + "'"));
        }
        sc.close();
    }
}