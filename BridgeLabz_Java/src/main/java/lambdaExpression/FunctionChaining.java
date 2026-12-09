package lambdaExpression;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;

/*
Text Processing Pipeline Using Function Chaining
Create Function lambdas to trim, convert to uppercase, convert to lowercase, reverse and remove spaces from a string.
Read a text and a sequence of step numbers from the user.
Build a pipeline using andThen() in the given order and display the result and its length.
Also show the difference between andThen() and compose().
*/
public class FunctionChaining {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // each step number maps to a String -> String function
        Map<Integer, Function<String, String>> steps = new LinkedHashMap<>();
        steps.put(1, String::trim);
        steps.put(2, String::toUpperCase);
        steps.put(3, String::toLowerCase);
        steps.put(4, s -> new StringBuilder(s).reverse().toString());
        steps.put(5, s -> s.replaceAll("\\s+", ""));

        System.out.print("Enter text: ");
        String text = sc.nextLine();

        System.out.println("Steps: 1-Trim 2-Upper 3-Lower 4-Reverse 5-Remove Spaces");
        System.out.print("Enter step numbers in order (e.g. 1 2 4): ");
        String line = sc.nextLine().trim();
        while (!line.matches("[1-5](\\s+[1-5])*")) {
            System.out.print("Enter numbers from 1 to 5 separated by spaces: ");
            line = sc.nextLine().trim();
        }

        // start with identity (returns input unchanged) and chain each step
        Function<String, String> pipeline = Function.identity();
        for (String s : line.split("\\s+")) {
            pipeline = pipeline.andThen(steps.get(Integer.parseInt(s)));
        }

        String result = pipeline.apply(text);
        // andThen can also change the output type, here String -> Integer
        int length = pipeline.andThen(String::length).apply(text);
        System.out.println("Result : \"" + result + "\" (length " + length + ")");

        // andThen: first f then g, compose: first g then f
        Function<String, String> addStars = s -> "**" + s + "**";
        Function<String, String> upper = String::toUpperCase;
        Function<String, String> reverse = steps.get(4);
        System.out.println("addStars.andThen(reverse) : " + addStars.andThen(reverse).apply("java"));
        System.out.println("addStars.compose(upper)   : " + addStars.compose(upper).apply("java"));
        sc.close();
    }
}