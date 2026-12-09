package lambdaExpression;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.function.BinaryOperator;
import java.util.function.UnaryOperator;

/*
Use UnaryOperator and BinaryOperator
Read a list of integers from the user.
Use UnaryOperator lambdas to square and cube every element using replaceAll().
Use BinaryOperator lambdas to find the sum and product of the original list,
and BinaryOperator.maxBy() and minBy() to find the largest and smallest element.
*/
public class OperatorInterfaces {

    // combines all elements using the given BinaryOperator
    private static int combine(List<Integer> list, int start, BinaryOperator<Integer> op) {
        int result = start;
        for (int n : list) result = op.apply(result, n);
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter numbers separated by spaces: ");
        List<Integer> original = readIntList(sc);

        // UnaryOperator<T>: input and output are of the same type
        UnaryOperator<Integer> square = n -> n * n;
        UnaryOperator<Integer> cube = n -> n * n * n;

        // replaceAll() applies the UnaryOperator to each element in place
        List<Integer> squares = new ArrayList<>(original);
        squares.replaceAll(square);
        List<Integer> cubes = new ArrayList<>(original);
        cubes.replaceAll(cube);

        // BinaryOperator<T>: two inputs and the output of the same type
        BinaryOperator<Integer> add = Integer::sum;
        BinaryOperator<Integer> multiply = (a, b) -> a * b;
        BinaryOperator<Integer> max = BinaryOperator.maxBy(Comparator.naturalOrder());
        BinaryOperator<Integer> min = BinaryOperator.minBy(Comparator.naturalOrder());

        System.out.println("Original : " + original);
        System.out.println("Squares  : " + squares);
        System.out.println("Cubes    : " + cubes);
        System.out.println("Sum      : " + combine(original, 0, add));
        System.out.println("Product  : " + combine(original, 1, multiply));
        System.out.println("Max      : " + combine(original, original.get(0), max));
        System.out.println("Min      : " + combine(original, original.get(0), min));
        sc.close();
    }

    // keeps asking until a line of whole numbers is entered
    private static List<Integer> readIntList(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            if (line.matches("-?\\d{1,4}(\\s+-?\\d{1,4})*")) {
                List<Integer> list = new ArrayList<>();
                for (String s : line.split("\\s+")) list.add(Integer.parseInt(s));
                return list;
            }
            System.out.print("Enter whole numbers (up to 4 digits) separated by spaces: ");
        }
    }
}