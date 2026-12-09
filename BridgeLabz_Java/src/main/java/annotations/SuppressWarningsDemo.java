package annotations;

import java.util.ArrayList;
import java.util.Scanner;

/*
Use @SuppressWarnings to Hide Compiler Warnings
Create a raw ArrayList without generics and add items entered by the user.
Use @SuppressWarnings("unchecked") and @SuppressWarnings("rawtypes") to hide the compiler warnings.
Print all the items along with their lengths.
*/
public class SuppressWarningsDemo {

    // "rawtypes" hides the warning for ArrayList without <>, "unchecked" hides the add() warning
    @SuppressWarnings({"unchecked", "rawtypes"})
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // raw type: the list does not know what type it stores
        ArrayList items = new ArrayList();

        System.out.print("How many items? ");
        int n = readPositiveInt(sc);

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter item " + i + ": ");
            items.add(sc.nextLine().trim());
        }

        System.out.println("\nItems stored:");
        for (Object obj : items) {
            // a manual cast is needed because the raw list returns Object
            String item = (String) obj;
            System.out.println(" - " + item + " (length " + item.length() + ")");
        }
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