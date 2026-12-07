package javaProgrammingElement.level1;

/**
 * Write a program to find the age of Harry if the birth year is 2000. Assume the Current Year is 2024
 * I/P => NONE
 * O/P => Harry's age in 2024 is ___
 */
//Created a class Kmtomiles to convert kilometer to miles
//Return double type miles
public class Kmtomiles {
    public static void main(String[] args){
        //Create a variable to store the kilometer
        double kilometer=10.8;

        //Create a  variable to store the conversion
        //1 km=1.6 miles
        double kmtomiles=1.6;

        //Calculate the miles conversion
        double miles=kilometer*kmtomiles;

        //Print the conversion
        System.out.println("The distance " + kilometer+"km in miles is "+miles);

    }
}
