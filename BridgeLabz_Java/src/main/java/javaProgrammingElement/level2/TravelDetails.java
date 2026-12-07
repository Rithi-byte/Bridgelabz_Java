package javaProgrammingElement.level2;
import java.util.Scanner;

/**
 * Rewrite the Sample Program 2 with user inputs
 * Hint =>
 * Create variables and take user inputs for name, fromCity, viaCity, toCity
 * Create variables and take user inputs for distances fromToVia and viaToFinalCity in Miles
 * Create Variables and take time taken
 * Finally, print the result and try to understand operator precedence.
 * I/P => fee, discountPrecent
 * O/P => The results of Int Operations are ___, ___, and ___
 */
//Created travelDetails Class to calculate travel distance and time
public class TravelDetails {
    public static void main(String[] args) {
        //Create object for Scanner to take input
        Scanner sc = new Scanner(System.in);

        //Take user input for travel details
        String name = sc.nextLine();
        String fromCity = sc.nextLine();
        String viaCity = sc.nextLine();
        String toCity = sc.nextLine();

        //Take user input for distances in miles and time in hours
        double fromToVia = sc.nextDouble();
        double viaToFinalCity = sc.nextDouble();
        double timeTaken = sc.nextDouble();

        //Compute and store the total distance
        double totalDistance = fromToVia + viaToFinalCity;

        //Display Result
        System.out.println("Traveller name: " + name);
        System.out.println("Travel route: " + fromCity + " to " + viaCity + " to " + toCity);
        System.out.println("The total distance travelled is " + totalDistance + " miles");
        System.out.println("The total time taken is " + timeTaken + " hours");
    }
}

