package javaJUnit;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/*
Parameterized Tests for StringUtils
Write parameterized JUnit 5 tests for the StringUtils class.
Use @ValueSource to test palindromes and non-palindromes,
@CsvSource to test reverse and countVowels with input and expected output,
@MethodSource to test capitalizeWords,
and @NullAndEmptySource with @ValueSource to test isNullOrBlank.
*/
@DisplayName("StringUtils Parameterized Tests")
class StringUtilsParameterizedTest {

    // the test runs once for each value; {0} is replaced by the argument
    @ParameterizedTest(name = "\"{0}\" is a palindrome")
    @ValueSource(strings = {"madam", "Racecar", "A man, a plan, a canal: Panama", "12321"})
    void testPalindromes(String input) {
        assertTrue(StringUtils.isPalindrome(input));
    }

    @ParameterizedTest(name = "\"{0}\" is not a palindrome")
    @ValueSource(strings = {"hello", "java", "ab"})
    void testNotPalindromes(String input) {
        assertFalse(StringUtils.isPalindrome(input));
    }

    // each CSV row gives the input and the expected value; '' means an empty string
    @ParameterizedTest(name = "reverse(\"{0}\") = \"{1}\"")
    @CsvSource({"hello, olleh", "Java, avaJ", "a, a", "'', ''"})
    void testReverse(String input, String expected) {
        assertEquals(expected, StringUtils.reverse(input));
    }

    // the expected count is converted from text to int automatically
    @ParameterizedTest(name = "\"{0}\" has {1} vowels")
    @CsvSource({"hello world, 3", "JAVA, 2", "rhythm, 0", "AEIOU aeiou, 10"})
    void testCountVowels(String input, int expected) {
        assertEquals(expected, StringUtils.countVowels(input));
    }

    @ParameterizedTest(name = "capitalize(\"{0}\") = \"{1}\"")
    @MethodSource("capitalizeCases")
    void testCapitalizeWords(String input, String expected) {
        assertEquals(expected, StringUtils.capitalizeWords(input));
    }

    // @MethodSource reads arguments from this static method
    static Stream<Arguments> capitalizeCases() {
        return Stream.of(
                Arguments.of("hello world", "Hello World"),
                Arguments.of("  jAVA   unit testing ", "Java Unit Testing"),
                Arguments.of("a", "A"));
    }

    // @NullAndEmptySource adds null and "" to the values below
    @ParameterizedTest(name = "isNullOrBlank([{0}]) is true")
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t"})
    void testNullOrBlank(String input) {
        assertTrue(StringUtils.isNullOrBlank(input));
    }
}