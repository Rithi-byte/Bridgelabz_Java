package javaProgrammingElement.level1;

/**
 * Write a new program similar to the program # 6 but take user input for Student Fee and University Discount
 * Hint =>
 * Create a variable named fee and take user input for fee.
 * Create another variable discountPercent and take user input.
 * Compute the discount and assign it to the discount variable.
 * Compute and print the fee you have to pay by subtracting the discount from the fee.
 * I/P => fee, discountPrecent
 * O/P => The discount amount is INR ___ and final discounted fee is INR ___
 */
// Created Discount Class to calculate the discounted university fee
public class Discount {
    public static void main(String[] args){
        //Create a variable named fee to store the student  fee
        int fee=125000;

        //Create another variable discountPercent to store dicounted
        int discountPercent=10;

        //Compute discount and assign it to the discount variable
        double discount=(fee*discountPercent)/100;

        //Compute  the fee to be paid by subtracting the discount from the fee
        double feeTobePaid=fee-discount;

        //Print the discounted fee and money to be paid
        System.out.println("The discount amount is INR " + discount + " and final discounted fee is INR " + feeTobePaid);
    }

}
