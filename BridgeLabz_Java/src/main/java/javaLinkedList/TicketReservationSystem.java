package javaLinkedList;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/*
 * ===================================================================
 * QUESTION 9 : Circular Linked List - Online Ticket Reservation
 * ===================================================================
 * Each node stores: Ticket ID, Customer Name, Movie Name,
 *                   Seat Number, Booking Time.
 * Operations:
 *   1. Add a reservation at the end of the circular list
 *   2. Remove a ticket by Ticket ID
 *   3. Display all current tickets
 *   4. Search by Customer Name or Movie Name
 *   5. Total number of booked tickets
 *
 *
 * ===================================================================
 */
public class TicketReservationSystem {

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    // Node class : one ticket
    static class Ticket {
        int ticketId;
        String customer, movie, seat;
        LocalDateTime bookingTime;
        Ticket next;

        Ticket(int ticketId, String customer, String movie, String seat) {
            this.ticketId = ticketId;
            this.customer = customer;
            this.movie = movie;
            this.seat = seat;
            this.bookingTime = LocalDateTime.now(); // time of booking
        }

        @Override
        public String toString() {
            return String.format("#%-3d | %-8s | %-10s | seat %-4s | %s",
                    ticketId, customer, movie, seat, bookingTime.format(FMT));
        }
    }

    private Ticket tail;    // tail.next = first ticket
    private int count = 0;
    private int nextId = 1; // auto-generated ticket IDs

    // ---------- 1. Book (add at end) ----------
    public int book(String customer, String movie, String seat) {
        Ticket t = new Ticket(nextId++, customer, movie, seat);
        if (tail == null) t.next = t;          // only node -> points to itself
        else { t.next = tail.next; tail.next = t; }
        tail = t;
        count++;
        System.out.println("Booked ticket #" + t.ticketId + " for " + customer);
        return t.ticketId;
    }

    // ---------- 2. Cancel (remove by ID) ----------
    public void cancel(int ticketId) {
        if (tail == null) { System.out.println("No bookings"); return; }
        Ticket prev = tail, cur = tail.next;
        for (int i = 0; i < count; i++) {
            if (cur.ticketId == ticketId) {
                if (count == 1) tail = null;        // list becomes empty
                else {
                    prev.next = cur.next;           // keep the circle closed
                    if (cur == tail) tail = prev;
                }
                count--;
                System.out.println("Cancelled ticket #" + ticketId);
                return;
            }
            prev = cur;
            cur = cur.next;
        }
        System.out.println("Ticket #" + ticketId + " not found");
    }

    // ---------- 3. Display all tickets ----------
    public void display() {
        System.out.println("--- Current tickets ---");
        if (tail == null) { System.out.println("  none"); return; }
        Ticket t = tail.next;
        do {
            System.out.println("  " + t);
            t = t.next;
        } while (t != tail.next);
    }

    // ---------- 4. Search by customer OR movie ----------
    public void search(String keyword) {
        System.out.println("Search '" + keyword + "':");
        if (tail == null) { System.out.println("  none"); return; }
        boolean found = false;
        Ticket t = tail.next;
        do {
            if (t.customer.equalsIgnoreCase(keyword) || t.movie.equalsIgnoreCase(keyword)) {
                System.out.println("  " + t);
                found = true;
            }
            t = t.next;
        } while (t != tail.next);
        if (!found) System.out.println("  none");
    }

    // ---------- 5. Total booked ----------
    public int totalTickets() {
        return count;
    }

    // ---------- Driver code ----------
    public static void main(String[] args) {
        TicketReservationSystem sys = new TicketReservationSystem();
        sys.book("Anu", "Leo", "A1");
        sys.book("Bala", "Jailer", "B5");
        sys.book("Chitra", "Leo", "A2");
        sys.book("Anu", "Jailer", "C3");

        sys.display();
        System.out.println("Total tickets: " + sys.totalTickets());

        System.out.println();
        sys.search("Leo");
        sys.search("anu");

        System.out.println();
        sys.cancel(2);
        sys.cancel(4);  // removing the tail
        sys.cancel(10);
        sys.display();
        System.out.println("Total tickets: " + sys.totalTickets());
    }
}