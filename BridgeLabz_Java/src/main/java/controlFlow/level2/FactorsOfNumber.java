package controlFlow.level2;
import java.util.Scanner;

/**
 * Create a program to find the factors of a number taken as user input.
 * Hint =>
 * Get the input value for a variable named number.
 * Run a for loop from i = 1 to i < number.
 * In each iteration of the loop, check if number is perfectly divisible by i.
 * If true, print the value of i.
 */
//Created FactorsOfNumber class to print the factors of a number
public class FactorsOfNumber {
    /**
     * Finds and displays the factors of a given number.
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        //Scanner object to take input
        Scanner sc = new Scanner(System.in);

        //Take integer input
        int number = sc.nextInt();

        //Check numbers from 1 to number - 1
        for (int i = 1; i < number; i++) {
            //Check if it is a factor of number
            if (number % i == 0) {
                //Display the factor
                System.out.println(i);
            }
        }

        sc.close();
    }
}
