package lambdaExpression;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

/*
Calculator Using a Custom Functional Interface
Create a functional interface MathOperation with a method operate(double a, double b).
Implement addition, subtraction, multiplication, division, modulus and power using lambda expressions.
Read two numbers and an operator from the user and display the result until the user quits.
*/
@FunctionalInterface
interface MathOperation {
    // single abstract method, so a lambda can implement it
    double operate(double a, double b);
}

public class LambdaCalculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // each operator symbol is mapped to a lambda implementation
        Map<String, MathOperation> operations = new LinkedHashMap<>();
        operations.put("+", (a, b) -> a + b);
        operations.put("-", (a, b) -> a - b);
        operations.put("*", (a, b) -> a * b);
        operations.put("/", (a, b) -> a / b);
        operations.put("%", (a, b) -> a % b);
        // method reference works because Math.pow matches (double, double) -> double
        operations.put("^", Math::pow);

        while (true) {
            System.out.print("\nEnter operator " + operations.keySet() + " or q to quit: ");
            String op = sc.nextLine().trim();
            if (op.equalsIgnoreCase("q")) break;
            if (!operations.containsKey(op)) {
                System.out.println("Invalid operator.");
                continue;
            }

            System.out.print("Enter first number: ");
            double a = readDouble(sc);
            System.out.print("Enter second number: ");
            double b = readDouble(sc);

            // division and modulus by zero are not allowed
            if ((op.equals("/") || op.equals("%")) && b == 0) {
                System.out.println("Cannot divide by zero.");
                continue;
            }

            // call the lambda through the interface method
            double result = operations.get(op).operate(a, b);
            System.out.println(a + " " + op + " " + b + " = " + result);
        }
        System.out.println("Calculator closed.");
        sc.close();
    }

    // keeps asking until a valid decimal number is entered
    private static double readDouble(Scanner sc) {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }
}