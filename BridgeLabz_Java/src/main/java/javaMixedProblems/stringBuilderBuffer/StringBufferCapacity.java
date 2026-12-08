package javaMixedProblems.stringBuilderBuffer;

import java.util.Scanner;

/*
 * StringBuffer Capacity Management
 *
 * Write a program to demonstrate how the capacity of a StringBuffer changes:
 *   1. Display the default capacity of an empty StringBuffer.
 *   2. Append a word entered by the user N times and display the length and
 *      capacity every time the capacity grows.
 *   3. Use ensureCapacity() with a minimum capacity entered by the user.
 *   4. Use trimToSize() and display the final length and capacity.
 */
public class StringBufferCapacity {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        StringBuffer sbf = new StringBuffer();
        System.out.println("Default capacity of empty StringBuffer: " + sbf.capacity()); // 16

        System.out.print("Enter a word to append: ");
        String word = sc.next();
        System.out.print("How many times to append it: ");
        int times = sc.nextInt();
        if (times <= 0) {
            System.out.println("Number must be positive.");
            sc.close();
            return;
        }

        // 2. append and report every time the capacity grows
        System.out.println("\nAppending...");
        int oldCap = sbf.capacity();
        for (int i = 1; i <= times; i++) {
            sbf.append(word);
            if (sbf.capacity() != oldCap) {
                // growth rule when full: newCapacity = (oldCapacity * 2) + 2
                System.out.println("  Length " + sbf.length() + " -> capacity grew from "
                        + oldCap + " to " + sbf.capacity());
                oldCap = sbf.capacity();
            }
        }
        System.out.println("After appending: length = " + sbf.length() + ", capacity = " + sbf.capacity());

        // 3. ensureCapacity
        System.out.print("\nEnter minimum capacity for ensureCapacity(): ");
        int min = sc.nextInt();
        sbf.ensureCapacity(min);  // grows only if min > current capacity
        System.out.println("After ensureCapacity(" + min + "): capacity = " + sbf.capacity());

        // 4. trimToSize
        sbf.trimToSize();         // shrinks capacity to match the length
        System.out.println("After trimToSize(): length = " + sbf.length() + ", capacity = " + sbf.capacity());

        sc.close();
    }
}