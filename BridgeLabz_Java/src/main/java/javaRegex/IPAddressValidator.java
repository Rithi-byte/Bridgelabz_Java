package javaRegex;

import java.util.Scanner;
import java.util.regex.Pattern;

/*
IP Address Validator
Write a program that checks whether the entered strings are valid IPv4 addresses.
A valid IPv4 address has four numbers from 0 to 255 separated by dots, for example 192.168.1.1.
Leading zeros such as 01 are not allowed.
*/
public class IPAddressValidator {

    // one octet: 250-255 | 200-249 | 100-199 | 0-99 (no leading zeros)
    private static final String OCTET = "(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)";

    // four octets joined by literal dots, anchored to the full string
    private static final Pattern IP_PATTERN = Pattern.compile("^" + OCTET + "(\\." + OCTET + "){3}$");

    public static boolean isValid(String ip) {
        // matches() checks the entire input, not just a part of it
        return IP_PATTERN.matcher(ip).matches();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many IP addresses to check? ");
        int n = readPositiveInt(sc);

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter IP address " + i + ": ");
            String ip = sc.nextLine().trim();
            // print the result for each address
            System.out.println(ip + " -> " + (isValid(ip) ? "Valid" : "Invalid"));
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