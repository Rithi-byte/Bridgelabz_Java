package annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;
import java.util.Scanner;

/*
Role-Based Access Control Using @RoleAllowed
Define an annotation @RoleAllowed(String value) for methods.
Apply it to the methods of an AdminPanel class to restrict who can call them.
Read the user's role and the action to perform.
Run the method only if the role is allowed, otherwise print "Access Denied!".
Methods without the annotation are open to everyone, and ADMIN can access everything.
*/
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface RoleAllowed {
    String value();
}

class AdminPanel {

    @RoleAllowed("ADMIN")
    public void deleteUser() {
        System.out.println("User deleted successfully.");
    }

    @RoleAllowed("MANAGER")
    public void viewReports() {
        System.out.println("Showing monthly reports...");
    }

    // no annotation, so anyone can access it
    public void viewHomePage() {
        System.out.println("Welcome to the home page.");
    }
}

public class RoleAllowedAnnotation {

    // fixed order of actions for the menu
    private static final String[] ACTIONS = {"deleteUser", "viewReports", "viewHomePage"};

    // returns true if the role may call the method
    private static boolean hasAccess(Method m, String role) {
        RoleAllowed allowed = m.getAnnotation(RoleAllowed.class);
        if (allowed == null) return true;
        return role.equals("ADMIN") || allowed.value().equals(role);
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        AdminPanel panel = new AdminPanel();

        System.out.print("Enter your role (ADMIN/MANAGER/USER): ");
        String role = sc.nextLine().trim().toUpperCase();
        while (!role.matches("ADMIN|MANAGER|USER")) {
            System.out.print("Enter ADMIN, MANAGER or USER: ");
            role = sc.nextLine().trim().toUpperCase();
        }

        while (true) {
            System.out.println("\n1. Delete User  2. View Reports  3. View Home Page  4. Exit");
            System.out.print("Choose: ");
            int choice = readIntInRange(sc, 1, 4);
            if (choice == 4) break;

            Method m = AdminPanel.class.getMethod(ACTIONS[choice - 1]);
            // check the annotation before calling the method
            if (hasAccess(m, role)) {
                m.invoke(panel);
            } else {
                System.out.println("Access Denied! " + m.getName() + "() requires "
                        + m.getAnnotation(RoleAllowed.class).value() + " role.");
            }
        }
        System.out.println("Logged out.");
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