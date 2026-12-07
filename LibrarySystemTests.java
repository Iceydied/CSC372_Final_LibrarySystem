import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

/** Additional automated tests; main LibrarySystem is the required application. */
public class LibrarySystemTests {
    private static int passed = 0;

    public static void main(String[] args) {
        Book blank = new Book();
        check(blank.getId() == 0 && blank.getTitle().isEmpty(),
                "Default Book constructor");

        Book sample = new Book(101, "Java Basics", "A. Smith", "978-0000000001", 350);
        check(sample.getId() == 101 && sample.getTitle().equals("Java Basics")
                && sample.getAuthor().equals("A. Smith")
                && sample.getISBN().equals("978-0000000001")
                && sample.getNumberOfPages() == 350,
                "Parameterized constructor and getters");
        sample.setAuthor("A. Jones");
        sample.setNumberOfPages(360);
        check(sample.getAuthor().equals("A. Jones") && sample.getNumberOfPages() == 360,
                "Setters update book data");

        Inventory inventory = new Inventory();
        check(inventory.getTotalCount() == 0 && inventory.getAvailableCount() == 0,
                "Empty inventory");
        inventory.addBook(101, "Java Basics", "A. Smith", "978-0000000001", 350);
        inventory.addBook(102, "Java Basics", "A. Smith", "978-0000000001", 350);
        inventory.addBook(201, "Space Science", "B. Green", "978-0000000002", 220);
        check(inventory.getAvailableCount() == 3 && inventory.getTotalCount() == 3,
                "Add three separate book copies");
        check(inventory.getAvailableQuantity("978-0000000001") == 2,
                "Quantity counts copies sharing an ISBN");

        boolean duplicateRejected = false;
        try {
            inventory.addBook(101, "Another Book", "C. Writer", "978-0000000003", 123);
        } catch (IllegalArgumentException exception) {
            duplicateRejected = exception.getMessage().contains("already exists");
        }
        check(duplicateRejected && inventory.getTotalCount() == 3,
                "Duplicate unique IDs are rejected");

        check(inventory.borrowBook(101), "Borrow an available book");
        check(inventory.getAvailableQuantity("978-0000000001") == 1
                && inventory.getBorrowedCount() == 1,
                "Borrow updates available quantity and lending list");
        check(!inventory.borrowBook(101), "Cannot borrow a borrowed book again");
        check(!inventory.borrowBook(999), "Cannot borrow an unknown book ID");

        List<Book> matches = inventory.searchByTitle("jAvA");
        check(matches.size() == 1 && matches.get(0).getId() == 102,
                "Case-insensitive partial search of available books");
        check(inventory.searchByTitle("no match").isEmpty(),
                "No-match search returns an empty result");

        check(inventory.returnBook(101), "Return a borrowed book");
        check(inventory.getAvailableQuantity("978-0000000001") == 2
                && inventory.getBorrowedCount() == 0,
                "Return restores quantity and main inventory");
        check(!inventory.returnBook(101) && !inventory.returnBook(999),
                "Cannot return non-borrowed or unknown copies");

        boolean conflictingISBNRejected = false;
        try {
            inventory.addBook(301, "Wrong Title", "A. Smith", "978-0000000001", 350);
        } catch (IllegalArgumentException exception) {
            conflictingISBNRejected = exception.getMessage().contains("ISBN");
        }
        check(conflictingISBNRejected, "Conflicting ISBN book data is rejected");

        boolean invalidPagesRejected = false;
        try {
            new Book(302, "Valid", "Author", "978-0000000009", 0);
        } catch (IllegalArgumentException exception) {
            invalidPagesRejected = true;
        }
        check(invalidPagesRejected, "Invalid page count is rejected");

        PrintStream standardOut = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(buffer));
            inventory.printAll();
        } finally {
            System.setOut(standardOut);
        }
        String output = buffer.toString();
        check(output.contains("Book ID: 101") && output.contains("Available quantity (same ISBN): 2")
                && output.contains("Total registered copies: 3"),
                "Print all books includes details and quantity");

        System.out.println("All " + passed + " automated tests passed.");
    }

    private static void check(boolean condition, String name) {
        if (!condition) {
            throw new AssertionError("FAIL: " + name);
        }
        passed++;
        System.out.println("PASS " + passed + ": " + name);
    }
}
