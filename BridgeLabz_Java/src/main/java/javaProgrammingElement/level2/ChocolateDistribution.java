package javaProgrammingElement.level2;
import java.util.Scanner;

/**
 * Create a program to divide N number of chocolates among M children.
 * Hint =>
 * Get an integer value from user for the numberOfchocolates and numberOfChildren.
 * Find the number of chocolates each child gets and number of remaining chocolates
 * Display the results
 * I/P => numberOfchocolates, numberOfChildren
 * O/P => The number of chocolates each child gets is ___ and the number of remaining chocolates are ___
 */
//Created chocolateDistribution Class to distribute chocolates among children
public class ChocolateDistribution {
    public static void main(String[] args) {
        //Create object for Scanner to take input
        Scanner sc = new Scanner(System.in);

        //Created two integer variables to take input
        int numberOfChocolates = sc.nextInt();
        int numberOfChildren = sc.nextInt();

        //Compute and store the chocolates each child gets
        int chocolatesPerChild = numberOfChocolates / numberOfChildren;

        //Compute and store the remaining chocolates
        int remainingChocolates = numberOfChocolates % numberOfChildren;

        //Display Result
        System.out.println("The number of chocolates each child gets is " + chocolatesPerChild + " and the number of remaining chocolates are " + remainingChocolates);
    }
}

