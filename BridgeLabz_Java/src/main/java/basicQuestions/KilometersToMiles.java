package basicQuestions;
import java.util.Scanner;

/**
 * 5. Convert Kilometers to Miles
 * Write a program that takes the distance in kilometers as input from the user
 * and converts it into miles using the formula:
 * Miles = Kilometers * 0.621371.
 */
//Created kilometersToMiles Class to convert kilometers into miles
public class KilometersToMiles {
    public static void main(String[] args) {
        //Create object for Scanner to take input
        Scanner sc = new Scanner(System.in);

        //Created a double variable to take distance in kilometers as input
        double kilometers = sc.nextDouble();

        //Compute and store the distance in miles
        double miles = kilometers * 0.621371;

        //Display Result
        System.out.println(kilometers + " kilometers is equal to " + miles + " miles");
    }
}
