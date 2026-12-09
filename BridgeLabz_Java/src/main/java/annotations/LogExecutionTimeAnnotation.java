package annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

/*
Create a @LogExecutionTime Annotation
Define an annotation @LogExecutionTime and apply it to methods of a PerformanceTasks class.
Read a number N from the user, run every annotated method with N using reflection,
and print each method's result and execution time in nanoseconds.
*/
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface LogExecutionTime { }

class PerformanceTasks {

    // adds numbers from 1 to n one by one
    @LogExecutionTime
    public long sumUsingLoop(int n) {
        long sum = 0;
        for (int i = 1; i <= n; i++) sum += i;
        return sum;
    }

    // uses the formula n(n+1)/2
    @LogExecutionTime
    public long sumUsingFormula(int n) {
        return (long) n * (n + 1) / 2;
    }

    // not annotated, so it is not timed
    public long sumIgnored(int n) {
        return 0;
    }
}

public class LogExecutionTimeAnnotation {

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        PerformanceTasks tasks = new PerformanceTasks();

        System.out.print("Enter N: ");
        int n = readPositiveInt(sc);

        Method[] methods = PerformanceTasks.class.getDeclaredMethods();
        Arrays.sort(methods, Comparator.comparing(Method::getName));

        for (Method m : methods) {
            // only time the methods marked with @LogExecutionTime
            if (!m.isAnnotationPresent(LogExecutionTime.class)) continue;

            long start = System.nanoTime();
            Object result = m.invoke(tasks, n);
            long end = System.nanoTime();

            System.out.println(m.getName() + "() -> Result: " + result + ", Time: " + (end - start) + " ns");
        }
        sc.close();
    }

    // keeps asking until a positive whole number is entered
    private static int readPositiveInt(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            if (line.matches("[1-9]\\d{0,8}")) return Integer.parseInt(line);
            System.out.print("Enter a positive number: ");
        }
    }
}