package lambdaExpression;

import java.util.Random;
import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

/*
OTP Generator Using Supplier, Consumer and Predicate
Read the OTP length (4 to 8) from the user.
Use a Supplier to generate a random numeric OTP of that length.
Use two Consumers chained with andThen() to send the OTP and log it.
Let the user enter the OTP and verify it using a Predicate, allowing 3 attempts.
*/
public class SupplierConsumerOTP {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Enter OTP length (4-8): ");
        int length = readIntInRange(sc, 4, 8);

        // Supplier takes no input and returns a value
        Supplier<String> otpGenerator = () -> {
            StringBuilder otp = new StringBuilder();
            for (int i = 0; i < length; i++) otp.append(random.nextInt(10));
            return otp.toString();
        };

        // Consumer takes an input and returns nothing
        Consumer<String> sender = otp -> System.out.println("OTP sent to your mobile: " + otp);
        Consumer<String> logger = otp -> System.out.println("[LOG] OTP of length " + otp.length() + " generated");

        String otp = otpGenerator.get();
        // andThen runs sender first, then logger
        sender.andThen(logger).accept(otp);

        // Predicate compares the entered value with the generated OTP
        Predicate<String> isCorrect = otp::equals;

        for (int attempt = 1; attempt <= 3; attempt++) {
            System.out.print("Enter OTP (attempt " + attempt + "/3): ");
            if (isCorrect.test(sc.nextLine().trim())) {
                System.out.println("OTP verified successfully!");
                sc.close();
                return;
            }
            System.out.println("Incorrect OTP.");
        }
        System.out.println("Too many failed attempts. Try again later.");
        sc.close();
    }

    // keeps asking until a number within the range is entered
    private static int readIntInRange(Scanner sc, int min, int max) {
        while (true) {
            String line = sc.nextLine().trim();
            if (line.matches("-?\\d{1,9}")) {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) return value;
            }
            System.out.print("Enter a number between " + min + " and " + max + ": ");
        }
    }
}