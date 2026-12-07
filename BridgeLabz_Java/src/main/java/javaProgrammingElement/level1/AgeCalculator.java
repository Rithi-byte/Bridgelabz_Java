package javaProgrammingElement.level1;

/**
 * Write a program to find the age of Harry if the birth year is 2000. Assume the Current Year is 2024
 * I/P => NONE
 * O/P => Harry's age in 2024 is ___
 */
//Creating ageCalculator class indicating the purpose is to calculate age
//Result age
public class AgeCalculator {
    public static void main(String[] args){
        //Create an int variable to store Harry's Birthyear
        int birthyear=2000;

        //Create an int variable to store the current year
        int Currentyear=2024;

        //Create a variable to calculate the age {@code Currentyear-birthyear}
        int Age=Currentyear-birthyear;

        //Print the age
        System.out.println("Harry's age in 2024 is :"+Age);
    }
}