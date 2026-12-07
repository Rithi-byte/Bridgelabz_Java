package javaProgrammingElement.level2;
import java.util.Scanner;

/**
 * Write a TemperaturConversion program, given the temperature in Fahrenheit as input outputs the temperature in Celsius
 * Hint =>
 * Create a fahrenheit variable and take the user's input
 * User the formulae to convert Fahrenheit to Celsius:   (°F − 32) x 5/9 = °C and assign the result to celsiusResult  and print the result
 * I/P => fahrenheit
 * O/P => The ____ fahrenheit is _____ celsius
 */
//Created temperatureConversionCelsius Class to convert Celsius to Fahrenheit
public class TemperatureConversionCelsius {
    public static void main(String[] args) {
        //Create object for Scanner to take input
        Scanner sc = new Scanner(System.in);

        //Created a double variable to take temperature in Celsius
        double celsius = sc.nextDouble();

        //Compute and store the temperature in Fahrenheit
        double fahrenheitResult = (celsius * 9 / 5) + 32;

        //Display Result
        System.out.println("The " + celsius + " Celsius is " + fahrenheitResult + " Fahrenheit");
    }
}
