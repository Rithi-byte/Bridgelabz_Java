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
Create a @Todo Annotation for Pending Tasks
Define an annotation @Todo with the fields task, assignedTo and priority (default MEDIUM).
Apply it to unfinished methods of a ProjectModule class.
Let the user enter a developer name, or ALL, and print the pending tasks for that developer.
*/
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface Todo {
    String task();
    String assignedTo();
    String priority() default "MEDIUM";
}

class ProjectModule {

    @Todo(task = "Add login validation", assignedTo = "Arun", priority = "HIGH")
    public void login() { }

    @Todo(task = "Implement password reset email", assignedTo = "Priya")
    public void resetPassword() { }

    @Todo(task = "Add pagination to user list", assignedTo = "Arun", priority = "LOW")
    public void listUsers() { }

    // finished method, no @Todo
    public void logout() { }
}

public class TodoAnnotation {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter developer name (or ALL): ");
        String dev = sc.nextLine().trim();
        while (dev.isEmpty()) {
            System.out.print("Name cannot be empty. Enter again: ");
            dev = sc.nextLine().trim();
        }

        Method[] methods = ProjectModule.class.getDeclaredMethods();
        Arrays.sort(methods, Comparator.comparing(Method::getName));

        int count = 0;
        for (Method m : methods) {
            Todo todo = m.getAnnotation(Todo.class);
            // skip methods without @Todo and tasks of other developers
            if (todo == null) continue;
            if (!dev.equalsIgnoreCase("ALL") && !todo.assignedTo().equalsIgnoreCase(dev)) continue;

            System.out.println("[" + todo.priority() + "] " + m.getName() + "(): "
                    + todo.task() + " -> " + todo.assignedTo());
            count++;
        }
        System.out.println("Pending tasks: " + count);
        sc.close();
    }
}