package javaProgrammingElement.level1;
import java.util.Scanner;

/**
 * Write a program to find the side of the square whose parameter you read from user
 * Hint => Perimeter of Square is 4 times side
 * I/P => perimeter
 * O/P => The length of the side is ___ whose perimeter is ____
 */
// Created SquareSide Class to find the side of a square from its perimeter
class SquareSide {
    public static void main(String[] args) {

        // Create a Scanner object to read input from the keyboard
        Scanner input = new Scanner(System.in);

        // Take user input for the perimeter
        double perimeter = input.nextDouble();
        int numberOfSides = 4;

        // Perimeter = 4 * side, so side = perimeter / 4
        double side = perimeter / numberOfSides;

        // Display the result
        System.out.println("The length of the side is " + side + " whose perimeter is " + perimeter);
        input.close();
    }
}