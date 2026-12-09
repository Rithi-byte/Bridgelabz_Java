package lambdaExpression;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.function.Function;
import java.util.function.Predicate;

/*
Four Types of Method References
Read a comma-separated list of words from the user.
Demonstrate all four types of method references:
a static method reference, an instance method of a particular object,
an instance method of an arbitrary object of a type, and a constructor reference.
Show the lambda expression that each method reference replaces.
*/
public class MethodReferenceTypes {

    // user-defined static method used as a method reference
    public static boolean isPalindrome(String word) {
        String w = word.toLowerCase();
        return new StringBuilder(w).reverse().toString().equals(w);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter words separated by commas: ");
        String line = sc.nextLine().trim();
        while (line.isEmpty()) {
            System.out.print("Enter at least one word: ");
            line = sc.nextLine().trim();
        }
        List<String> words = new ArrayList<>(Arrays.asList(line.split("\\s*,\\s*")));

        // 1. static method reference, same as: w -> MethodReferenceTypes.isPalindrome(w)
        Predicate<String> palindromeCheck = MethodReferenceTypes::isPalindrome;
        System.out.println("\n1. Static method reference (palindromes):");
        words.forEach(w -> System.out.println("   " + w + " -> " + palindromeCheck.test(w)));

        // 2. particular object, same as: w -> prefix.concat(w)
        String prefix = "Hello, ";
        Function<String, String> greeter = prefix::concat;
        System.out.println("2. Instance method of a particular object:");
        words.forEach(w -> System.out.println("   " + greeter.apply(w)));

        // 3. arbitrary object, same as: (a, b) -> a.compareToIgnoreCase(b)
        words.sort(String::compareToIgnoreCase);
        System.out.println("3. Instance method of an arbitrary object (sorted): " + words);

        // 4. constructor reference, same as: w -> new StringBuilder(w)
        Function<String, StringBuilder> builderMaker = StringBuilder::new;
        System.out.println("4. Constructor reference (reversed with StringBuilder):");
        words.forEach(w -> System.out.println("   " + builderMaker.apply(w).reverse()));
        sc.close();
    }
}