package controlFlow.level3;
/*
 * Problem 3: Number to Words (Indian Numbering System)
 *
 * Convert any whole number from -99,99,99,999 to 99,99,99,999 into words
 * using the Indian system (Crore, Lakh, Thousand, Hundred).
 *  - 0 must print "Zero"; negative numbers start with "Minus".
 *  - Numbers outside the range must be rejected with a clear message.
 *  - No extra spaces between words (e.g. 1005 -> "One Thousand Five").
 *
 * Examples:
 *   45678    -> Forty Five Thousand Six Hundred Seventy Eight
 *   1234567  -> Twelve Lakh Thirty Four Thousand Five Hundred Sixty Seven
 */
public class NumberToWordsConverter {

    private static final long MAXIMUM_SUPPORTED = 999_999_999L;

    private static final String[] ONES_AND_TEENS = {
            "", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine",
            "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen",
            "Seventeen", "Eighteen", "Nineteen"
    };

    private static final String[] TENS = {
            "", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
    };

    // Converts a number from 1 to 99 into words
    static String convertBelowHundred(int number) {
        if (number < 20) {
            return ONES_AND_TEENS[number];
        }
        String tensWord = TENS[number / 10];
        int unitsDigit = number % 10;
        // Only add the units word when it is not zero (e.g. 40 -> "Forty")
        return unitsDigit == 0 ? tensWord : tensWord + " " + ONES_AND_TEENS[unitsDigit];
    }

    // Converts a whole number into words using Crore, Lakh, Thousand and Hundred
    static String convertToWords(long number) {
        if (number < -MAXIMUM_SUPPORTED || number > MAXIMUM_SUPPORTED) {
            throw new IllegalArgumentException("Number out of supported range: " + number);
        }
        if (number == 0) {
            return "Zero";
        }
        if (number < 0) {
            return "Minus " + convertToWords(-number);
        }

        // Split the number into its Indian place-value groups
        int croreGroup = (int) (number / 10_000_000);
        number %= 10_000_000;
        int lakhGroup = (int) (number / 100_000);
        number %= 100_000;
        int thousandGroup = (int) (number / 1_000);
        number %= 1_000;
        int hundredGroup = (int) (number / 100);
        int belowHundred = (int) (number % 100);

        StringBuilder numberInWords = new StringBuilder();

        // Each group is added only if it is not zero
        if (croreGroup > 0) {
            numberInWords.append(convertBelowHundred(croreGroup)).append(" Crore ");
        }
        if (lakhGroup > 0) {
            numberInWords.append(convertBelowHundred(lakhGroup)).append(" Lakh ");
        }
        if (thousandGroup > 0) {
            numberInWords.append(convertBelowHundred(thousandGroup)).append(" Thousand ");
        }
        if (hundredGroup > 0) {
            numberInWords.append(ONES_AND_TEENS[hundredGroup]).append(" Hundred ");
        }
        if (belowHundred > 0) {
            numberInWords.append(convertBelowHundred(belowHundred));
        }

        // Remove any trailing space left by the last group
        return numberInWords.toString().trim();
    }

    public static void main(String[] args) {
        long[] testNumbers = {0, 7, 15, 40, 85, 100, 1005, 45678, 1234567, 10000001, 999999999, -2500, 1000000000};

        for (long testNumber : testNumbers) {
            try {
                System.out.printf("%,13d -> %s%n", testNumber, convertToWords(testNumber));
            } catch (IllegalArgumentException outOfRange) {
                System.out.printf("%,13d -> Error: %s%n", testNumber, outOfRange.getMessage());
            }
        }
    }
}