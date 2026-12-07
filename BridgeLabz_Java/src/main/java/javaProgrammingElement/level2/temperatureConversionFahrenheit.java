package javaProgrammingElement.level2;
import java.util.Scanner;

/**
 * Write a TemperaturConversion program, given the temperature in Celsius as input outputs the temperature in Fahrenheit
 * Hint =>
 * Create a celsius variable and take the temperature as user input
 * Use the Formulae Celsius to Fahrenheit:   (°C × 9/5) + 32 = °F and assign to farenheitResult  and print the result
 * I/P => celcius
 * O/P =>  The ____ celsius is _____ fahrenheit
 */
//Created temperatureConversionFahrenheit Class to convert Fahrenheit to Celsius
public class temperatureConversionFahrenheit {
    public static void main(String[] args) {
        //Create object for Scanner to take input
        Scanner sc = new Scanner(System.in);

        //Created a double variable to take temperature in Fahrenheit
        double fahrenheit = sc.nextDouble();

        //Compute and store the temperature in Celsius
        double celsiusResult = (fahrenheit - 32) * 5 / 9;

        //Display Result
        System.out.println("The " + fahrenheit + " Fahrenheit is " + celsiusResult + " Celsius");
    }
}
