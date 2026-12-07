package javaProgrammingElement.level1;
import java.util.Scanner;

/**
 * The University is charging the student a fee of INR 125000 for the course. The University is willing to offer a discount of 10%. Write a program to find the discounted amount and discounted price the student will pay for the course.
 * Hint =>
 * Create a variable named fee and assign 125000 to it.
 * Create another variable discountPercent and assign 10 to it.
 * Compute discount and assign it to the discount variable.
 * Compute and print the fee you have to pay by subtracting the discount from the fee.
 * O/P => The discount amount is INR ___ and final discounted fee is INR ___
 */
// Created FeeDiscountInput Class to calculate the discounted fee from user input
class FeeDiscountInput {
    public static void main(String[] args) {

        // Create a Scanner object to read input from the keyboard
        Scanner input = new Scanner(System.in);

        // Take user input for the fee and discount percentage
        System.out.println("Enter Fee:");
        double fee = input.nextDouble();
        System.out.println("Enter discount(%):");
        double discountPercent = input.nextDouble();

        // Compute the discount and the final fee
        double discount = fee * discountPercent / 100;
        double finalFee = fee - discount;

        // Display the result
        System.out.println("The discount amount is INR " + discount + " and final discounted fee is INR " + finalFee);
        input.close();
    }
}