package javaProgrammingElement.level1;
import java.util.Scanner;

/**
 * Write a program to create a basic calculator that can perform addition, subtraction, multiplication, and division. The program should ask for two numbers (floating point) and perform all the operations
 * Hint =>
 * Create a variable number1 and number 2 and take user inputs.
 * Perform Arithmetic Operations of addition, subtraction, multiplication and division and assign the result to a variable and finally print the result
 * I/P => number1, number2
 * O/P => The addition, subtraction, multiplication and division value of 2 numbers ___ and ___ is ___, ____, ____, and ___
 */
//Created Calculator class to calculate arithmetic operation
//Result -addition,multiplication,division and subtraction
public class Calculator {
    public static void main(String[] args){
        //Create a Scanner object to take input
        Scanner input=new Scanner(System.in);

        //Two float value inputs
        float number1=input.nextFloat();
        float number2=input.nextFloat();

        //Computing arithmetic operations and storing in variables
        //Addition(add),multiplication(mul) and subtraction(sub)
        float add=number1+number2;
        float sub=number1-number2;
        float mul=number1*number2;
        float div=0;

        //Possibility of arithmetic error for zero division
        try{
            div=number1/number2;
        } catch (ArithmeticException e) {
            div=0;
        }

        //Display the result
        System.out.println("The addition, subtraction, multiplication and division value of 2 numbers "+number1+"  and "+number2+" is "+add+","+ sub+","+mul+" and "+div
        );
        input.close();

    }
}
