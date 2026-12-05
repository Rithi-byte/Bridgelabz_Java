package designPattern;

// Logger that can have only one object in the whole application
public class Logger {

    // The single shared instance, created only when first needed
    private static Logger loggerInstance;

    // Counts messages to prove every caller uses the same object
    private int messageCount;

    // Private constructor stops other classes from calling new Logger()
    private Logger() {
        System.out.println("Logger instance created");
    }

    // synchronized so two threads can never create two instances
    public static synchronized Logger getInstance() {
        if (loggerInstance == null) {
            loggerInstance = new Logger();
        }
        return loggerInstance;
    }

    // Prints a numbered log message
    public void log(String message) {
        messageCount++;
        System.out.println("[LOG " + messageCount + "] " + message);
    }
}