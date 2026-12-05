package javaFileIO;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/*
 * Problem 3: Book Inventory using RandomAccessFile
 *
 * A small bookshop stores its inventory in a binary file where every book
 * takes exactly the same number of bytes (a fixed-length record):
 *     bookId (int, 4 bytes) | title (30 chars, 60 bytes) | stockCount (int, 4 bytes) | price (double, 8 bytes)
 * Because every record has the same size, any record can be reached directly
 * with seek(recordIndex * RECORD_SIZE), without reading the ones before it.
 *
 * Write a program that:
 *  - Appends 5 books to the file. Titles shorter than 30 chars are padded,
 *    longer ones are cut to 30 chars.
 *  - Prints all books and checks that file size == number of books * RECORD_SIZE.
 *  - Reads only the 3rd record directly using seek().
 *  - Updates the stock of one book IN PLACE, overwriting only its 4-byte stock
 *    field and leaving the rest of the file untouched.
 *  - Tries to update a book id that does not exist and reports it.
 *  - Prints all books again to show the change.
 */
public class BookInventoryRandomAccess {

    private static final int TITLE_LENGTH = 30;
    private static final int RECORD_SIZE = Integer.BYTES + TITLE_LENGTH * Character.BYTES + Integer.BYTES + Double.BYTES;
    // Byte position of the stock field inside a single record
    private static final int STOCK_FIELD_OFFSET = Integer.BYTES + TITLE_LENGTH * Character.BYTES;

    // Simple holder for one book's data
    static class Book {
        private final int bookId;
        private final String title;
        private final int stockCount;
        private final double price;

        Book(int bookId, String title, int stockCount, double price) {
            this.bookId = bookId;
            this.title = title;
            this.stockCount = stockCount;
            this.price = price;
        }

        @Override
        public String toString() {
            return String.format("%-5d %-30s stock=%-4d price=%.2f", bookId, title, stockCount, price);
        }
    }

    // Writes exactly TITLE_LENGTH characters, padding with '\0' or cutting the title
    private static void writeFixedLengthTitle(RandomAccessFile bookFile, String title) throws IOException {
        for (int charIndex = 0; charIndex < TITLE_LENGTH; charIndex++) {
            char titleChar = charIndex < title.length() ? title.charAt(charIndex) : '\0';
            bookFile.writeChar(titleChar);
        }
    }

    // Reads TITLE_LENGTH characters and drops the '\0' padding
    private static String readFixedLengthTitle(RandomAccessFile bookFile) throws IOException {
        StringBuilder titleBuilder = new StringBuilder();
        for (int charIndex = 0; charIndex < TITLE_LENGTH; charIndex++) {
            char titleChar = bookFile.readChar();
            if (titleChar != '\0') {
                titleBuilder.append(titleChar);
            }
        }
        return titleBuilder.toString();
    }

    // Adds a new record at the end of the file
    private static void appendBook(RandomAccessFile bookFile, Book book) throws IOException {
        bookFile.seek(bookFile.length());
        bookFile.writeInt(book.bookId);
        writeFixedLengthTitle(bookFile, book.title);
        bookFile.writeInt(book.stockCount);
        bookFile.writeDouble(book.price);
    }

    // Number of records = file size divided by the size of one record
    private static int getRecordCount(RandomAccessFile bookFile) throws IOException {
        return (int) (bookFile.length() / RECORD_SIZE);
    }

    // Jumps straight to a record (0-based) and reads it
    private static Book readBookAt(RandomAccessFile bookFile, int recordIndex) throws IOException {
        bookFile.seek((long) recordIndex * RECORD_SIZE);
        int bookId = bookFile.readInt();
        String title = readFixedLengthTitle(bookFile);
        int stockCount = bookFile.readInt();
        double price = bookFile.readDouble();
        return new Book(bookId, title, stockCount, price);
    }

    // Finds the record position of a book id, or returns -1 if not found
    private static int findRecordIndex(RandomAccessFile bookFile, int searchBookId) throws IOException {
        int recordCount = getRecordCount(bookFile);
        for (int recordIndex = 0; recordIndex < recordCount; recordIndex++) {
            // Only the first 4 bytes (the id) need to be read
            bookFile.seek((long) recordIndex * RECORD_SIZE);
            if (bookFile.readInt() == searchBookId) {
                return recordIndex;
            }
        }
        return -1;
    }

    // Overwrites only the stock field of one book
    private static boolean updateStockInPlace(RandomAccessFile bookFile, int bookId, int newStockCount) throws IOException {
        int recordIndex = findRecordIndex(bookFile, bookId);
        if (recordIndex == -1) {
            return false;
        }
        bookFile.seek((long) recordIndex * RECORD_SIZE + STOCK_FIELD_OFFSET);
        bookFile.writeInt(newStockCount);
        return true;
    }

    // Prints every record in the file
    private static void printAllBooks(RandomAccessFile bookFile) throws IOException {
        int recordCount = getRecordCount(bookFile);
        for (int recordIndex = 0; recordIndex < recordCount; recordIndex++) {
            System.out.println(readBookAt(bookFile, recordIndex));
        }
    }

    public static void main(String[] args) throws IOException {
        Path workspaceFolder = Paths.get("fileio_workspace");
        Path bookDataFile = workspaceFolder.resolve("books.dat");

        // Start with a fresh file on every run
        Files.createDirectories(workspaceFolder);
        Files.deleteIfExists(bookDataFile);

        try (RandomAccessFile bookFile = new RandomAccessFile(bookDataFile.toFile(), "rw")) {
            // Add the books
            appendBook(bookFile, new Book(101, "The Alchemist", 12, 299.00));
            appendBook(bookFile, new Book(102, "Clean Code", 5, 650.50));
            appendBook(bookFile, new Book(103, "Wings of Fire", 20, 199.00));
            appendBook(bookFile, new Book(104, "Effective Java", 7, 720.00));
            appendBook(bookFile, new Book(105, "A Very Long Book Title That Will Be Cut Short", 3, 450.00));

            System.out.println("Record size: " + RECORD_SIZE + " bytes");
            System.out.println("\n--- All books ---");
            printAllBooks(bookFile);

            // File size must be an exact multiple of the record size
            long expectedFileSize = (long) getRecordCount(bookFile) * RECORD_SIZE;
            System.out.println("\nFile size: " + bookFile.length() + " bytes (expected " + expectedFileSize + ")");

            // Read the 3rd record directly, skipping the first two
            System.out.println("\n--- 3rd record via seek() ---");
            System.out.println(readBookAt(bookFile, 2));

            // Change the stock of book 104 without rewriting the file
            boolean firstUpdateDone = updateStockInPlace(bookFile, 104, 0);
            System.out.println("\nUpdate stock of book 104 to 0: " + (firstUpdateDone ? "done" : "book not found"));

            // A book id that does not exist
            boolean secondUpdateDone = updateStockInPlace(bookFile, 999, 10);
            System.out.println("Update stock of book 999: " + (secondUpdateDone ? "done" : "book not found"));

            System.out.println("\n--- All books after update ---");
            printAllBooks(bookFile);
        }
    }
}