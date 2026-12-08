package heapsAndPriorityQueue;

import java.util.*;

/*
 * Minimum Meeting Rooms Required
 *
 * Given N meetings, each with a Name, Start Time and End Time, find the minimum
 * number of meeting rooms required so that no two overlapping meetings share a room.
 *   1. Assign a room number to every meeting, reusing a room as soon as it becomes free.
 *   2. Display each meeting with its assigned room.
 *   3. Display the minimum number of rooms required.
 * A meeting that starts exactly when another ends can use the same room.
 * The end time of a meeting must be greater than its start time.
 */
public class MeetingRoomsRequired {

    static class Meeting {
        String name;
        int start, end;
        int room;                        // filled in during scheduling

        Meeting(String name, int start, int end) {
            this.name = name;
            this.start = start;
            this.end = end;
        }
    }

    // Returns the number of rooms used and sets meeting.room for each meeting
    static int schedule(List<Meeting> meetings) {
        // handle meetings in order of start time
        meetings.sort(Comparator.comparingInt(m -> m.start));

        // min heap of meetings in use, ordered by end time (the room that frees first is on top)
        PriorityQueue<Meeting> busy = new PriorityQueue<>(
                (a, b) -> a.end != b.end ? a.end - b.end : a.room - b.room);

        int roomsUsed = 0;
        for (Meeting m : meetings) {
            if (!busy.isEmpty() && busy.peek().end <= m.start) {
                m.room = busy.poll().room;   // the earliest-ending meeting is over, so reuse its room
            } else {
                m.room = ++roomsUsed;        // every room is busy, so open a new one
            }
            busy.offer(m);                   // this room is now busy until m.end
        }
        return roomsUsed;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of meetings: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Number of meetings must be positive.");
            sc.close();
            return;
        }

        List<Meeting> meetings = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            System.out.print("Meeting " + i + " (name start end): ");
            String name = sc.next();
            int start = sc.nextInt();
            int end = sc.nextInt();
            if (end <= start) {              // check the times
                System.out.println("End time must be greater than start time.");
                sc.close();
                return;
            }
            meetings.add(new Meeting(name, start, end));
        }

        int rooms = schedule(meetings);

        System.out.println("\nMeeting  | Start | End | Room");
        for (Meeting m : meetings) {
            System.out.printf("%-8s | %-5d | %-3d | Room %d%n", m.name, m.start, m.end, m.room);
        }
        System.out.println("\nMinimum rooms required: " + rooms);

        sc.close();
    }
}