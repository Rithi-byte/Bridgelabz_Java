package javaRegex;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/*
Vehicle Number Plate Validator
Write a program that validates Indian vehicle registration numbers in the format TN 09 AB 1234.
The format is 2 letters for the state, 2 digits for the district, 1 or 2 letters for the series and 4 digits.
Spaces between the parts are optional. Print the state code and number of each valid plate.
*/
public class LicensePlateValidator {

    // groups: 1 = state, 2 = district, 3 = series, 4 = number
    private static final Pattern PLATE = Pattern.compile("^([A-Z]{2})\\s?(\\d{2})\\s?([A-Z]{1,2})\\s?(\\d{4})$");

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many plates to check? ");
        int n = readPositiveInt(sc);

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter plate " + i + ": ");
            // convert to uppercase so lowercase input is accepted
            String plate = sc.nextLine().trim().toUpperCase();
            Matcher m = PLATE.matcher(plate);

            if (m.matches()) {
                System.out.println(plate + " -> Valid (State: " + m.group(1)
                        + ", District: " + m.group(2) + ", Number: " + m.group(4) + ")");
            } else {
                System.out.println(plate + " -> Invalid");
            }
        }
        sc.close();
    }

    // keeps asking until a positive whole number is entered
    private static int readPositiveInt(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            if (line.matches("[1-9]\\d{0,5}")) return Integer.parseInt(line);
            System.out.print("Enter a positive number: ");
        }
    }
}