package javaMixedProblems.linearBinarySearch;
/**
 *
 * Given an array where each element is the number of pages in a book, and a number
 * of students M, allocate the books to the students such that:
 *   1. Each student gets at least one book.
 *   2. Each book is allocated to exactly one student.
 *   3. Books are allocated in contiguous order.
 * Find the minimum possible value of the maximum number of pages assigned to a student.
 * Also display how the books are allocated.
 * If allocation is not possible, return -1.
 */
public class AllocateMinimumPages {

    // Can we give the books to at most m students with no one reading more than 'limit' pages?
    static boolean isPossible(int[] books, int m, int limit) {
        int students = 1, pages = 0;
        for (int b : books) {
            if (b > limit) return false;   // a single book is bigger than the limit
            if (pages + b > limit) {       // current student is full
                students++;                // start giving books to the next student
                pages = b;
                if (students > m) return false;
            } else {
                pages += b;                // current student takes this book
            }
        }
        return true;
    }

    // Binary search on the answer: from the largest book up to the total pages
    static int allocate(int[] books, int m) {
        if (m > books.length) return -1;   // not enough books for every student

        int lo = 0, hi = 0;
        for (int b : books) {
            lo = Math.max(lo, b);          // answer is at least the largest book
            hi += b;                       // answer is at most the sum of all pages
        }

        int ans = -1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (isPossible(books, m, mid)) {
                ans = mid;                 // mid works, so try a smaller maximum
                hi = mid - 1;
            } else {
                lo = mid + 1;              // mid is too small, so allow more pages
            }
        }
        return ans;
    }

    // Print which books each student gets for the given page limit
    static void printAllocation(int[] books, int limit) {
        int student = 1, pages = 0;
        StringBuilder sb = new StringBuilder("  Student 1: ");
        for (int b : books) {
            if (pages + b > limit) {       // move on to the next student
                sb.append(" = ").append(pages).append(" pages\n");
                student++;
                pages = 0;
                sb.append("  Student ").append(student).append(": ");
            }
            sb.append(b).append(" ");
            pages += b;
        }
        sb.append(" = ").append(pages).append(" pages");
        System.out.println(sb);
    }

    // Solve one case and print the result
    static void solve(int[] books, int m) {
        int ans = allocate(books, m);
        System.out.println("Books " + java.util.Arrays.toString(books) + ", students = " + m);
        if (ans == -1) {
            System.out.println("  Allocation not possible");
        } else {
            System.out.println("  Minimum maximum pages = " + ans);
            printAllocation(books, ans);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        solve(new int[]{12, 34, 67, 90}, 2);
        solve(new int[]{10, 20, 30, 40}, 2);
        solve(new int[]{10, 20, 30}, 5);   // more students than books
    }
}