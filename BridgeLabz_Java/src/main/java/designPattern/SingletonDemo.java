package designPattern;

/*
 * Singleton Pattern
 *
 * Ensure a class has only one instance and provide a global access point to it.
 *  1. Create a class Logger.
 *  2. Make the constructor private.
 *  3. Create a private static instance variable.
 *  4. Provide a public static getInstance() method.
 *  5. Add a log(String message) method.
 *  6. Test by calling getInstance() multiple times.
 */
public class SingletonDemo {

    public static void main(String[] args) {
        // Get the logger twice, as two different parts of the app would
        Logger firstLogger = Logger.getInstance();
        Logger secondLogger = Logger.getInstance();

        firstLogger.log("Application started");
        secondLogger.log("User logged in");

        // Both references must point to the very same object
        System.out.println("Same instance? " + (firstLogger == secondLogger));
    }
}