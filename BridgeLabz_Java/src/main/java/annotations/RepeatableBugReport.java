package annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

/*
Create a Repeatable Annotation @BugReport
Define an annotation @BugReport with the fields description and severity that can be applied multiple times on the same method.
Apply it to the methods of a PaymentService class.
Let the user enter a severity (HIGH, MEDIUM, LOW or ALL) and print the matching bug reports.
*/

// @Repeatable links this annotation to its container BugReports
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@Repeatable(BugReports.class)
@interface BugReport {
    String description();
    String severity() default "MEDIUM";
}

// container annotation that holds the repeated @BugReport values
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface BugReports {
    BugReport[] value();
}

class PaymentService {

    @BugReport(description = "Null pointer when card number is empty", severity = "HIGH")
    @BugReport(description = "Wrong rounding of the amount")
    public void processPayment() { }

    @BugReport(description = "Timeout is not handled", severity = "HIGH")
    @BugReport(description = "Refund message has a typo", severity = "LOW")
    public void refund() { }

    public void printReceipt() { }
}

public class RepeatableBugReport {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter severity to filter (HIGH/MEDIUM/LOW/ALL): ");
        String filter = sc.nextLine().trim().toUpperCase();
        while (!filter.matches("HIGH|MEDIUM|LOW|ALL")) {
            System.out.print("Enter HIGH, MEDIUM, LOW or ALL: ");
            filter = sc.nextLine().trim().toUpperCase();
        }

        Method[] methods = PaymentService.class.getDeclaredMethods();
        Arrays.sort(methods, Comparator.comparing(Method::getName));

        int count = 0;
        for (Method m : methods) {
            // getAnnotationsByType() unwraps the container and returns every @BugReport
            for (BugReport bug : m.getAnnotationsByType(BugReport.class)) {
                if (filter.equals("ALL") || bug.severity().equals(filter)) {
                    System.out.println("[" + bug.severity() + "] " + m.getName() + "(): " + bug.description());
                    count++;
                }
            }
        }
        System.out.println("Total bugs found: " + count);
        sc.close();
    }
}