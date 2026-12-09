package javaGenerics;

import java.util.Arrays;
import java.util.Scanner;
import java.util.function.Function;

/*
Generic Stack Implementation
Create a generic class GenericStack<T> backed by an array that grows when full.
Support push(), pop(), peek(), isEmpty() and size(), and throw an exception when popping from an empty stack.
Let the user choose whether the stack holds Integers or Strings and perform the stack operations through a menu.
*/
class GenericStack<T> {
    private Object[] data = new Object[2];
    private int size = 0;

    public void push(T item) {
        // double the capacity when the array is full
        if (size == data.length) data = Arrays.copyOf(data, size * 2);
        data[size++] = item;
    }

    // cast is safe because only T values are ever pushed
    @SuppressWarnings("unchecked")
    public T pop() {
        if (isEmpty()) throw new IllegalStateException("Stack is empty");
        T item = (T) data[--size];
        data[size] = null; // avoid holding an unused reference
        return item;
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) throw new IllegalStateException("Stack is empty");
        return (T) data[size - 1];
    }

    public boolean isEmpty() { return size == 0; }
    public int size() { return size; }
}

public class GenericStackImplementation {

    // generic method: works for any T as long as we know how to parse input into T
    private static <T> void runMenu(Scanner sc, GenericStack<T> stack, Function<String, T> parser) {
        while (true) {
            System.out.println("\n1. Push  2. Pop  3. Peek  4. Size  5. Exit");
            System.out.print("Choose: ");
            int choice = readIntInRange(sc, 1, 5);
            if (choice == 5) return;

            try {
                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter value: ");
                        // parser converts the text to the correct type
                        T value = parser.apply(sc.nextLine().trim());
                        stack.push(value);
                        System.out.println("Pushed " + value);
                    }
                    case 2 -> System.out.println("Popped " + stack.pop());
                    case 3 -> System.out.println("Top is " + stack.peek());
                    default -> System.out.println("Size is " + stack.size());
                }
            } catch (IllegalStateException e) {
                System.out.println(e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Invalid value for this stack type.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Stack type: 1. Integer  2. String");
        System.out.print("Choose: ");
        int type = readIntInRange(sc, 1, 2);

        // same GenericStack class used with two different type arguments
        if (type == 1) {
            runMenu(sc, new GenericStack<Integer>(), Integer::parseInt);
        } else {
            runMenu(sc, new GenericStack<String>(), s -> s);
        }
        System.out.println("Bye!");
        sc.close();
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
