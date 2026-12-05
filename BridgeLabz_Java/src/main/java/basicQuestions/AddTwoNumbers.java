package basicQuestions;
import java.util.Scanner;

/**
 * 2. Add Two Numbers
 * Write a program that takes two numbers as input from the user and prints
 * their sum.
 */
//Created addTwoNumbers Class to add two numbers
public class AddTwoNumbers {
    public static void main(String[] args){
        //Create object for Scanner to take input
        Scanner sc=new Scanner(System.in);

        //Created two integer variable to take input
        int number1= sc.nextInt();
        int number2=sc.nextInt();

        //Compute and store the Addition of the two numbers
        int addition=number1+number2;

        //Display Result
        System.out.println("The addition of "+number1+" and "+number2+" is "+addition);
    }
}
