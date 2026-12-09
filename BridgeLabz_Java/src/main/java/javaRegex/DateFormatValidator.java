package javaRegex;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/*
Date Format Validator
Write a program that validates dates entered in dd/MM/yyyy format.
The day must be valid for the given month, including leap years for February.
Only years from 1900 to 2099 are allowed.
*/
public class DateFormatValidator {

    // group 1 = day, group 2 = month, group 3 = year
    private static final Pattern DATE = Pattern.compile("^(0[1-9]|[12]\\d|3[01])/(0[1-9]|1[0-2])/((19|20)\\d\\d)$");

    public static String validate(String date) {
        Matcher m = DATE.matcher(date);

        // first check the structure using regex
        if (!m.matches()) return "Invalid format (use dd/MM/yyyy)";

        // pull out the captured groups
        int day = Integer.parseInt(m.group(1));
        int month = Integer.parseInt(m.group(2));
        int year = Integer.parseInt(m.group(3));

        // leap year: divisible by 4 and not by 100, or divisible by 400
        boolean leap = (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
        int[] daysInMonth = {31, leap ? 29 : 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        // regex cannot know month lengths, so check the day here
        if (day > daysInMonth[month - 1]) return "Invalid day for this month";
        return "Valid date";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many dates to check? ");
        int n = readPositiveInt(sc);

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter date " + i + ": ");
            String date = sc.nextLine().trim();
            System.out.println(date + " -> " + validate(date));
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