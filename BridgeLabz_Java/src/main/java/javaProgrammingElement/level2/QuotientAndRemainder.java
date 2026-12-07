package javaProgrammingElement.level2;
import java.util.Scanner;

/**
 * Write a program to take 2 numbers and print their quotient and reminder
 * Hint => Use division operator (/) for quotient and moduli operator (%) for reminder
 * I/P => number1, number2
 * O/P => The Quotient is ___ and Reminder is ___ of two number ___ and ___
 */
//Created quotientAndRemainder Class to calculate quotient and remainder
public class QuotientAndRemainder {
    public static void main(String[] args) {
        //Create object for Scanner to take input
        Scanner sc = new Scanner(System.in);

        //Created two integer variables to take input
        int number1 = sc.nextInt();
        int number2 = sc.nextInt();

        //Compute and store the quotient and remainder
        int quotient = number1 / number2;
        int remainder = number1 % number2;

        //Display Result
        System.out.println("The Quotient is " + quotient + " and Remainder is " + remainder + " of two numbers " + number1 + " and " + number2);
    }
}
