package dynamicGreedy;

import java.util.*;

/*
 * Job Sequencing with Deadlines (Greedy)
 *
 * Given N jobs, each with an ID, a deadline and a profit, where every job takes
 * exactly one unit of time and only one job can run at a time:
 *   1. Schedule jobs to maximize total profit. A job earns profit only if it
 *      finishes on or before its deadline.
 *   2. Use the greedy strategy: take jobs in decreasing order of profit and place
 *      each one in the latest free time slot before its deadline.
 *   3. Display the job sequence, the number of jobs done and the total profit.
 */
public class JobSequencing {

    static class Job {
        String id;
        int deadline, profit;
        Job(String id, int deadline, int profit) {
            this.id = id;
            this.deadline = deadline;
            this.profit = profit;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of jobs: ");
        int n = sc.nextInt();
        List<Job> jobs = new ArrayList<>();
        int maxDeadline = 0;
        for (int i = 1; i <= n; i++) {
            System.out.print("Job " + i + " (id deadline profit): ");
            Job j = new Job(sc.next(), sc.nextInt(), sc.nextInt());
            if (j.deadline <= 0) {
                System.out.println("Deadline must be positive, skipped");
                continue;
            }
            jobs.add(j);
            maxDeadline = Math.max(maxDeadline, j.deadline);
        }

        jobs.sort((a, b) -> b.profit - a.profit);       // most profitable first

        Job[] slot = new Job[maxDeadline + 1];          // slot[t] = job done in time slot t
        int totalProfit = 0;
        for (Job j : jobs) {
            // latest free slot on or before the deadline
            for (int t = j.deadline; t >= 1; t--) {
                if (slot[t] == null) {
                    slot[t] = j;
                    totalProfit += j.profit;
                    break;
                }
            }
        }

        List<String> sequence = new ArrayList<>();
        for (int t = 1; t <= maxDeadline; t++) if (slot[t] != null) sequence.add(slot[t].id);

        System.out.println("\nJob sequence : " + sequence);
        System.out.println("Jobs done    : " + sequence.size());
        System.out.println("Total profit : " + totalProfit);

        sc.close();
    }
}