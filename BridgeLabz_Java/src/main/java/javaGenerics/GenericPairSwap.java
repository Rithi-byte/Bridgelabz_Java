package javaGenerics;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/*
Generic Key-Value Pair with Swap
Create a generic class KeyValuePair<K, V> that stores a key and a value of any types.
Add a method swap() that returns a new pair with the key and value interchanged, as KeyValuePair<V, K>.
Read N student names and marks from the user, store them as KeyValuePair<String, Integer>,
then display all pairs, the swapped pairs, and the student with the highest marks.
*/
class KeyValuePair<K, V> {
    private final K key;
    private final V value;

    KeyValuePair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey() { return key; }
    public V getValue() { return value; }

    // the type parameters are also swapped in the returned object
    public KeyValuePair<V, K> swap() {
        return new KeyValuePair<>(value, key);
    }

    @Override
    public String toString() {
        return "(" + key + ", " + value + ")";
    }
}

public class GenericPairSwap {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<KeyValuePair<String, Integer>> pairs = new ArrayList<>();

        System.out.print("How many students? ");
        int n = readIntInRange(sc, 1, 1000);

        for (int i = 1; i <= n; i++) {
            System.out.print("Student " + i + " name: ");
            String name = readNonEmpty(sc);
            System.out.print("Student " + i + " marks (0-100): ");
            int marks = readIntInRange(sc, 0, 100);
            // K = String, V = Integer
            pairs.add(new KeyValuePair<>(name, marks));
        }

        System.out.println("\nPairs (name, marks): " + pairs);

        // after swap the key is Integer and the value is String
        List<KeyValuePair<Integer, String>> swapped = new ArrayList<>();
        for (KeyValuePair<String, Integer> p : pairs) swapped.add(p.swap());
        System.out.println("Swapped (marks, name): " + swapped);

        // getValue() returns Integer directly, so no casting is needed
        KeyValuePair<String, Integer> top = pairs.get(0);
        for (KeyValuePair<String, Integer> p : pairs) {
            if (p.getValue() > top.getValue()) top = p;
        }
        System.out.println("Topper: " + top.getKey() + " with " + top.getValue() + " marks");
        System.out.println("Key type after swap: " + swapped.get(0).getKey().getClass().getSimpleName());
        sc.close();
    }

    // keeps asking until a non-empty value is entered
    private static String readNonEmpty(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            if (!line.isEmpty()) return line;
            System.out.print("Value cannot be empty: ");
        }
    }

    // keeps asking until a number within the range is entered
    private static int readIntInRange(Scanner sc, int min, int max) {
        while (true) {
            String line = sc.nextLine().trim();
            if (line.matches("-?\\d{1,9}")) {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) return value;
            }
            System.out.print("Enter a number between " + min + " and " + max + ": ");
        }
    }
}