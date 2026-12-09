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
Create an @ImportantMethod Annotation
Define an annotation @ImportantMethod with an optional level field whose default value is HIGH.
Apply it to some methods of a BankService class.
List all important methods with their level, then let the user enter a method name and run it if it is marked important.
*/
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface ImportantMethod {
    // default value is used when the level is not given
    String level() default "HIGH";
}

class BankService {

    @ImportantMethod
    public void transferMoney() {
        System.out.println("Transferring money securely...");
    }

    @ImportantMethod(level = "MEDIUM")
    public void generateStatement() {
        System.out.println("Generating account statement...");
    }

    public void showOffers() {
        System.out.println("Showing current offers...");
    }
}

public class ImportantMethodAnnotation {

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        BankService service = new BankService();

        Method[] methods = BankService.class.getDeclaredMethods();
        Arrays.sort(methods, Comparator.comparing(Method::getName));

        // list only the methods marked with @ImportantMethod
        System.out.println("Important methods:");
        for (Method m : methods) {
            if (m.isAnnotationPresent(ImportantMethod.class)) {
                System.out.println(" - " + m.getName() + " (" + m.getAnnotation(ImportantMethod.class).level() + ")");
            }
        }

        System.out.print("Enter a method name to run: ");
        String name = sc.nextLine().trim();

        try {
            Method m = BankService.class.getMethod(name);
            if (m.isAnnotationPresent(ImportantMethod.class)) {
                // invoke() calls the method on the given object at runtime
                m.invoke(service);
            } else {
                System.out.println(name + "() is not marked as important. Not running it.");
            }
        } catch (NoSuchMethodException e) {
            System.out.println("No method named '" + name + "' found.");
        }
        sc.close();
    }
}