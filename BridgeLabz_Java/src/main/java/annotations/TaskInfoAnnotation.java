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
Create a Custom Annotation @TaskInfo
Define a custom annotation @TaskInfo with the fields priority and assignedTo.
Apply it to the methods of a TaskManager class.
Let the user enter a method name, or ALL, and print its task details using reflection.
*/

// RUNTIME retention keeps the annotation available for reflection
@Retention(RetentionPolicy.RUNTIME)
// METHOD target allows the annotation only on methods
@Target(ElementType.METHOD)
@interface TaskInfo {
    String priority();
    String assignedTo();
}

class TaskManager {

    @TaskInfo(priority = "HIGH", assignedTo = "Arun")
    public void completeReport() { }

    @TaskInfo(priority = "MEDIUM", assignedTo = "Priya")
    public void reviewCode() { }

    @TaskInfo(priority = "LOW", assignedTo = "Kiran")
    public void updateDocs() { }

    // no annotation, so no task details
    public void attendMeeting() { }
}

public class TaskInfoAnnotation {

    // prints the @TaskInfo details of a single method
    private static void printTask(Method m) {
        TaskInfo info = m.getAnnotation(TaskInfo.class);
        if (info == null) {
            System.out.println(m.getName() + "() -> No task info");
        } else {
            System.out.println(m.getName() + "() -> Priority: " + info.priority()
                    + ", Assigned To: " + info.assignedTo());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // getDeclaredMethods() order is not fixed, so sort by name
        Method[] methods = TaskManager.class.getDeclaredMethods();
        Arrays.sort(methods, Comparator.comparing(Method::getName));

        System.out.print("Available methods:");
        for (Method m : methods) System.out.print(" " + m.getName());
        System.out.println();

        System.out.print("Enter a method name (or ALL): ");
        String input = sc.nextLine().trim();

        boolean found = false;
        for (Method m : methods) {
            if (input.equalsIgnoreCase("ALL") || m.getName().equals(input)) {
                printTask(m);
                found = true;
            }
        }
        if (!found) System.out.println("No method named '" + input + "' found.");
        sc.close();
    }
}