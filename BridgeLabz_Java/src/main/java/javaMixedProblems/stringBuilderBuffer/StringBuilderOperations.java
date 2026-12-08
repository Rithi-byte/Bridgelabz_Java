package javaMixedProblems.stringBuilderBuffer;

import java.util.Scanner;

/*
 * StringBuilder Operations Menu
 *
 * Create a menu-driven program that starts with a string entered by the user and
 * performs the following StringBuilder operations on it:
 *   1. Append text
 *   2. Insert text at a given index
 *   3. Delete characters between two indices
 *   4. Replace characters between two indices with new text
 *   5. Reverse the string
 *   6. Change the character at a given index
 *   7. Delete the character at a given index
 *   8. Find the index of a substring
 *   9. Display the length and capacity
 *   10. Display the current string
 * Invalid indices must be handled without crashing the program.
 */
public class StringBuilderOperations {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the starting string: ");
        StringBuilder sb = new StringBuilder(sc.nextLine());
        int choice;

        do {
            System.out.println("\n--- StringBuilder Menu ---  Current: \"" + sb + "\"");
            System.out.println("1. Append          2. Insert");
            System.out.println("3. Delete range    4. Replace range");
            System.out.println("5. Reverse         6. Set char at index");
            System.out.println("7. Delete char     8. Index of substring");
            System.out.println("9. Length/Capacity 10. Display");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();   // consume the leftover newline after nextInt()

            // StringBuilder throws an exception for bad indices, so catch it here
            try {
                switch (choice) {
                    case 1:
                        System.out.print("Text to append: ");
                        sb.append(sc.nextLine());
                        break;
                    case 2:
                        System.out.print("Index: ");
                        int idx = sc.nextInt(); sc.nextLine();
                        System.out.print("Text to insert: ");
                        sb.insert(idx, sc.nextLine());
                        break;
                    case 3:
                        System.out.print("Start index: ");
                        int s = sc.nextInt();
                        System.out.print("End index (exclusive): ");
                        int e = sc.nextInt();
                        sb.delete(s, e);
                        break;
                    case 4:
                        System.out.print("Start index: ");
                        int rs = sc.nextInt();
                        System.out.print("End index (exclusive): ");
                        int re = sc.nextInt(); sc.nextLine();
                        System.out.print("Replacement text: ");
                        sb.replace(rs, re, sc.nextLine());
                        break;
                    case 5:
                        sb.reverse();
                        break;
                    case 6:
                        System.out.print("Index: ");
                        int ci = sc.nextInt();
                        System.out.print("New character: ");
                        char ch = sc.next().charAt(0);
                        sb.setCharAt(ci, ch);
                        break;
                    case 7:
                        System.out.print("Index: ");
                        sb.deleteCharAt(sc.nextInt());
                        break;
                    case 8:
                        System.out.print("Substring to find: ");
                        String find = sc.nextLine();
                        int pos = sb.indexOf(find);       // -1 means not found
                        System.out.println(pos == -1 ? "Not found" : "Found at index " + pos);
                        break;
                    case 9:
                        System.out.println("Length: " + sb.length() + ", Capacity: " + sb.capacity());
                        break;
                    case 10:
                        System.out.println("String: \"" + sb + "\"");
                        break;
                    case 0:
                        System.out.println("Final string: \"" + sb + "\"");
                        break;
                    default:
                        System.out.println("Invalid choice");
                }
            } catch (StringIndexOutOfBoundsException ex) {
                System.out.println("Invalid index! Valid range is 0 to " + sb.length());
            }
        } while (choice != 0);

        sc.close();
    }
}