package javaProgrammingElement.level1;
import java.util.Scanner;

/**
 *Create a program to convert distance in kilometers to miles.
 * Hint =>
 * Create a variable km and assign type as double as in double km;
 * Create Scanner Object to take user input from Standard Input that is the Keyboard as in Scanner input = new Scanner(System.in);
 * Use Scanner Object to take user input for km as in km = input.nextInt();
 * Use 1 mile = 1.6 km formulae to calculate miles and show the output
 * I/P => km
 * O/P => The total miles is ___ mile for the given ___ km
 */
// Created KmToMilesConverter Class to convert a user-given distance from kilometers to miles
class KmToMilesConverter {
    public static void main(String[] args) {

        // Create a Scanner object to read input from the keyboard
        Scanner input = new Scanner(System.in);

        // Take user input for the distance in km
        double km = input.nextDouble();
        double kmPerMile = 1.6;

        // Convert km to miles
        double miles = km / kmPerMile;

        // Display the result
        System.out.println("The total miles is " + miles + " mile for the given " + km + " km");
        input.close();
    }
}