package javaRegex;

import java.util.Scanner;
import java.util.regex.Pattern;

/*
Hex Color Code Validator
Write a program that checks whether the entered strings are valid hexadecimal color codes.
A valid code starts with # followed by exactly 3 or 6 hexadecimal digits, for example #FFF or #1a2B3c.
*/
public class HexColorValidator {

    // # then either 6 or 3 hex characters, nothing else
    private static final Pattern HEX = Pattern.compile("^#([A-Fa-f0-9]{6}|[A-Fa-f0-9]{3})$");

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter color codes separated by spaces: ");
        String line = sc.nextLine().trim();

        // reject empty input
        while (line.isEmpty()) {
            System.out.print("Enter at least one color code: ");
            line = sc.nextLine().trim();
        }

        // split on one or more spaces and test each code
        for (String code : line.split("\\s+")) {
            boolean valid = HEX.matcher(code).matches();
            System.out.println(code + " -> " + (valid ? "Valid" : "Invalid"));
        }
        sc.close();
    }
}