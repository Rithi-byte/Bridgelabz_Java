package javaLinkedList;

/*
 * ===================================================================
 * QUESTION 6 : Circular Linked List - Round Robin CPU Scheduling
 * ===================================================================
 * Each node stores: Process ID, Burst Time, Priority.
 * Operations:
 *   1. Add a process at the end of the circular list
 *   2. Remove a process by ID after it finishes
 *   3. Simulate round robin with a fixed time quantum
 *   4. Display the queue after each round
 *   5. Average waiting time and turnaround time
 *
 *
 * ===================================================================
 */
public class RoundRobinScheduling {

    // Node class : one process
    static class Process {
        int pid;
        int burstTime;      // original CPU time needed
        int remainingTime;  // CPU time still left
        int priority;
        Process next;

        Process(int pid, int burstTime, int priority) {
            this.pid = pid;
            this.burstTime = burstTime;
            this.remainingTime = burstTime;
            this.priority = priority;
        }
    }

    private Process tail;  // tail.next = head
    private int size = 0;

    // ---------- 1. Add at end ----------
    public void addProcess(int pid, int burst, int priority) {
        Process p = new Process(pid, burst, priority);
        if (tail == null) {
            p.next = p;           // single node points to itself
        } else {
            p.next = tail.next;   // new -> head
            tail.next = p;        // old tail -> new
        }
        tail = p;                 // new node is the tail
        size++;
    }

    // ---------- 2. Remove by ID ----------
    public void removeProcess(int pid) {
        if (tail == null) return;
        Process prev = tail, cur = tail.next;
        for (int i = 0; i < size; i++) {
            if (cur.pid == pid) {
                if (size == 1) tail = null;
                else {
                    prev.next = cur.next;
                    if (cur == tail) tail = prev;
                }
                size--;
                return;
            }
            prev = cur;
            cur = cur.next;
        }
    }

    // ---------- 4. Display the circular queue ----------
    public void display() {
        if (tail == null) { System.out.println("  Queue: (empty)"); return; }
        StringBuilder sb = new StringBuilder("  Queue: ");
        Process p = tail.next;
        do {
            sb.append("P").append(p.pid).append("(rem=").append(p.remainingTime).append(") -> ");
            p = p.next;
        } while (p != tail.next);
        sb.append("back to P").append(tail.next.pid);
        System.out.println(sb);
    }

    /*
     * ---------- 3 & 5. Simulate round robin ----------
     * One "round" = every process in the queue gets one turn.
     * A process runs for min(quantum, remaining). If it finishes,
     * we record its times and remove it from the circular list.
     */
    public void simulate(int quantum) {
        int n = size;                 // remember how many we started with
        int time = 0;                 // global clock
        double totalWT = 0, totalTAT = 0;
        int round = 1;

        System.out.println("Initial:");
        display();

        while (tail != null) {
            System.out.println("\nRound " + round++ + ":");
            int processesThisRound = size;
            Process cur = tail.next;  // start from head

            for (int i = 0; i < processesThisRound; i++) {
                Process nextProc = cur.next;          // save before possible removal
                int run = Math.min(quantum, cur.remainingTime);
                time += run;
                cur.remainingTime -= run;
                System.out.println("  P" + cur.pid + " runs " + run + " unit(s), clock = " + time);

                if (cur.remainingTime == 0) {         // finished
                    int tat = time;                   // arrival = 0
                    int wt = tat - cur.burstTime;
                    totalTAT += tat;
                    totalWT += wt;
                    System.out.println("  P" + cur.pid + " FINISHED  -> TAT=" + tat + ", WT=" + wt);
                    removeProcess(cur.pid);
                }
                cur = nextProc;
            }
            display();
        }

        System.out.printf("%nAverage Waiting Time    = %.2f%n", totalWT / n);
        System.out.printf("Average Turnaround Time = %.2f%n", totalTAT / n);
    }

    // ---------- Driver code ----------
    public static void main(String[] args) {
        RoundRobinScheduling rr = new RoundRobinScheduling();
        rr.addProcess(1, 10, 2);
        rr.addProcess(2, 4, 1);
        rr.addProcess(3, 7, 3);
        rr.simulate(3); // time quantum = 3
    }
}