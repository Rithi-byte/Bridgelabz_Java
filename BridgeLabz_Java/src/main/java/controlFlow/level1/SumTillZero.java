
package controlFlow.level1;

import java.util.Scanner;

/**
 * Write a program to find the sum of numbers until the user enters 0
 * Hint =>
 * Create a variable total of type double initialize to 0.0. Also, create a variable to store the double value the user enters
 * Use the while loop to check if the user entered is 0
 * If the user entered value is not 0 then inside the while block add user entered value to the total and ask the user to input again
 * The loop will continue till the user enters zero and outside the loop display the total value
 */
// Created SumTillZero to find the sum of numbers until the user enters 0
public class SumTillZero {

    /**
     * Takes double values from the user and calculates their sum
     * until the user enters 0.
     *
     * @param args command-line arguments passed to the main method
     */
    public static void main(String[] args) {

        // Scanner object to take input
        Scanner sc = new Scanner(System.in);

        // Initialize total to 0.0
        double total = 0.0;

        // Take the first input from the user
        double input = sc.nextDouble();

        // Continue adding numbers until the user enters 0
        while (input != 0) {
            total += input;
            input = sc.nextDouble();
        }

        // Display the total sum
        System.out.println("Total: " + total);

        // Close the Scanner object
        sc.close();
    }
}
