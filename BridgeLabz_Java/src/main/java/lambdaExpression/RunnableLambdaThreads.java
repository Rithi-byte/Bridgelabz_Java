package lambdaExpression;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/*
Create Threads Using Runnable Lambdas
Read the number of workers and the number of steps for each worker from the user.
Create each worker thread using a Runnable lambda instead of an anonymous inner class.
Each worker prints its progress for every step, and the main thread waits for all workers to finish.
*/
public class RunnableLambdaThreads {

    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of workers (1-5): ");
        int workers = readIntInRange(sc, 1, 5);
        System.out.print("Enter steps per worker (1-10): ");
        int steps = readIntInRange(sc, 1, 10);

        List<Thread> threads = new ArrayList<>();

        for (int i = 1; i <= workers; i++) {
            // the lambda can only use effectively final variables, so copy i
            final int id = i;

            // Runnable lambda: no parameters and no return value
            Runnable task = () -> {
                for (int s = 1; s <= steps; s++) {
                    System.out.println("Worker " + id + " -> step " + s + "/" + steps);
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
                System.out.println("Worker " + id + " finished.");
            };

            Thread t = new Thread(task, "Worker-" + id);
            threads.add(t);
            t.start();
        }

        // join() makes main wait until each thread completes
        for (Thread t : threads) t.join();
        System.out.println("All workers completed.");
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