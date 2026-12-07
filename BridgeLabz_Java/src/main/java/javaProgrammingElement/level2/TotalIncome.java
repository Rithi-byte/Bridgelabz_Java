package javaProgrammingElement.level2;
import java.util.Scanner;

/**
 * Create a program to find the total income of a person by taking salary and bonus from user
 * Hint =>
 * Create a variable named salary and take user input.
 * Create another variable bonus and take user input.
 * Compute income by adding salary and bonus and print the result
 * I/P => salary, bonus
 * O/P => The salary is INR ___ and bonus is INR ___. Hence Total Income is INR ___
 */
//Created totalIncome Class to calculate total income
public class TotalIncome {
    public static void main(String[] args) {
        //Create object for Scanner to take input
        Scanner sc = new Scanner(System.in);

        //Created two double variables to take salary and bonus as input
        double salary = sc.nextDouble();
        double bonus = sc.nextDouble();

        //Compute and store the total income
        double income = salary + bonus;

        //Display Result
        System.out.println("The salary is INR " + salary + " and bonus is INR " + bonus + ". Hence Total Income is INR " + income);
    }
}
