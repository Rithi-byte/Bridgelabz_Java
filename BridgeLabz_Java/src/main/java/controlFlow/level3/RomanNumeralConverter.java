package controlFlow.level3;
/*
 * Problem 5: Roman Numeral Converter (Both Directions)
 *
 * Convert whole numbers 1 to 3999 into Roman numerals, and Roman numerals back
 * into numbers.
 *  - Use subtractive forms: 4 = IV, 9 = IX, 40 = XL, 90 = XC, 400 = CD, 900 = CM.
 *  - Accept lowercase input (e.g. "xiv").
 *  - Reject invalid characters and badly formed numerals such as "IIII",
 *    "VX", "IC" and "MMMM", as well as numbers outside 1 to 3999.
 *
 * Examples: 1994 -> MCMXCIV, "MMXXVI" -> 2026
 */
public class RomanNumeralConverter {

    private static final int MINIMUM_VALUE = 1;
    private static final int MAXIMUM_VALUE = 3999;

    // Values and symbols from largest to smallest, including subtractive pairs
    private static final int[] NUMERAL_VALUES = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
    private static final String[] NUMERAL_SYMBOLS = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

    // Greedy conversion: always take the largest value that still fits
    static String toRoman(int number) {
        if (number < MINIMUM_VALUE || number > MAXIMUM_VALUE) {
            throw new IllegalArgumentException("Number must be between 1 and 3999: " + number);
        }
        StringBuilder romanNumeral = new StringBuilder();
        for (int symbolIndex = 0; symbolIndex < NUMERAL_VALUES.length; symbolIndex++) {
            while (number >= NUMERAL_VALUES[symbolIndex]) {
                romanNumeral.append(NUMERAL_SYMBOLS[symbolIndex]);
                number -= NUMERAL_VALUES[symbolIndex];
            }
        }
        return romanNumeral.toString();
    }

    // Value of a single Roman symbol, or -1 if the character is not a Roman symbol
    static int getSymbolValue(char romanSymbol) {
        switch (romanSymbol) {
            case 'I':
                return 1;
            case 'V':
                return 5;
            case 'X':
                return 10;
            case 'L':
                return 50;
            case 'C':
                return 100;
            case 'D':
                return 500;
            case 'M':
                return 1000;
            default:
                return -1;
        }
    }

    // Converts a Roman numeral to a number and rejects badly formed input
    static int fromRoman(String romanNumeral) {
        if (romanNumeral == null || romanNumeral.trim().isEmpty()) {
            throw new IllegalArgumentException("Roman numeral cannot be empty");
        }
        String normalizedNumeral = romanNumeral.trim().toUpperCase();
        int totalValue = 0;

        for (int charIndex = 0; charIndex < normalizedNumeral.length(); charIndex++) {
            int currentValue = getSymbolValue(normalizedNumeral.charAt(charIndex));
            if (currentValue == -1) {
                throw new IllegalArgumentException("Invalid character '" + normalizedNumeral.charAt(charIndex)
                        + "' in " + romanNumeral);
            }
            int nextValue = (charIndex + 1 < normalizedNumeral.length())
                    ? getSymbolValue(normalizedNumeral.charAt(charIndex + 1))
                    : 0;

            // A smaller symbol before a larger one is subtracted (e.g. the I in IV)
            if (currentValue < nextValue) {
                totalValue -= currentValue;
            } else {
                totalValue += currentValue;
            }
        }

        // Converting back must give exactly the same text, which rejects IIII, VX, IC and so on
        if (totalValue < MINIMUM_VALUE || totalValue > MAXIMUM_VALUE
                || !toRoman(totalValue).equals(normalizedNumeral)) {
            throw new IllegalArgumentException("Not a valid Roman numeral: " + romanNumeral);
        }
        return totalValue;
    }

    public static void main(String[] args) {
        int[] numbersToConvert = {1, 4, 9, 14, 40, 90, 400, 1994, 2026, 3999, 0, 4000};
        System.out.println("--- Number to Roman ---");
        for (int number : numbersToConvert) {
            try {
                System.out.printf("%5d -> %s%n", number, toRoman(number));
            } catch (IllegalArgumentException invalidNumber) {
                System.out.printf("%5d -> Error: %s%n", number, invalidNumber.getMessage());
            }
        }

        String[] numeralsToConvert = {"III", "xiv", "MCMXCIV", "MMXXVI", "IIII", "VX", "IC", "MMMM", "AB12", ""};
        System.out.println("\n--- Roman to Number ---");
        for (String romanNumeral : numeralsToConvert) {
            try {
                System.out.printf("%-8s -> %d%n", "\"" + romanNumeral + "\"", fromRoman(romanNumeral));
            } catch (IllegalArgumentException invalidNumeral) {
                System.out.printf("%-8s -> Error: %s%n", "\"" + romanNumeral + "\"", invalidNumeral.getMessage());
            }
        }
    }
}