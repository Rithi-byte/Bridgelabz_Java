package javaJUnit;

import java.util.Scanner;

/*
Calculator for Unit Testing
Create a Calculator class with the methods add, subtract, multiply, divide, isEven and factorial.
divide must throw an ArithmeticException when dividing by zero,
and factorial must throw an IllegalArgumentException for negative numbers.
*/
public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public double divide(int a, int b) {
        // explicit check so the test can expect a clear exception and message
        if (b == 0) throw new ArithmeticException("Cannot divide by zero");
        return (double) a / b;
    }

    public boolean isEven(int n) {
        return n % 2 == 0;
    }

    public long factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("Factorial is not defined for negative numbers");
        long result = 1;
        for (int i = 2; i <= n; i++) result *= i;
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculator calc = new Calculator();

        System.out.print("Enter first number: ");
        int a = readInt(sc);
        System.out.print("Enter second number: ");
        int b = readInt(sc);

        System.out.println("Sum        : " + calc.add(a, b));
        System.out.println("Difference : " + calc.subtract(a, b));
        System.out.println("Product    : " + calc.multiply(a, b));

        // divide can throw, so handle it
        try {
            System.out.println("Quotient   : " + calc.divide(a, b));
        } catch (ArithmeticException e) {
            System.out.println("Quotient   : " + e.getMessage());
        }
        System.out.println(a + " is " + (calc.isEven(a) ? "even" : "odd"));

        System.out.print("Enter a number for factorial (max 20): ");
        int n = readInt(sc);
        try {
            System.out.println(n + "! = " + calc.factorial(n));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }

    // keeps asking until a whole number is entered
    private static int readInt(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            if (line.matches("-?\\d{1,9}")) return Integer.parseInt(line);
            System.out.print("Enter a whole number: ");
        }
    }
}