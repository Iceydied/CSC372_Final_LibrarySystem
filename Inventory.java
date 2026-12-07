import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Holds available and borrowed book copies in separate ArrayLists.
 * A Book object represents one copy, identified by a unique ID.
 * Available quantity is computed for copies sharing the same ISBN.
 */
public class Inventory {
    private final ArrayList<Book> availableBooks = new ArrayList<>();
    private final ArrayList<Book> borrowedBooks = new ArrayList<>();

    // Creates a new Book and adds it to the main (available) inventory.
    public void addBook(int id, String title, String author, String isbn, int pages) {
        if (findById(availableBooks, id) != null || findById(borrowedBooks, id) != null) {
            throw new IllegalArgumentException("Book ID " + id + " already exists.");
        }

        Book book = new Book(id, title, author, isbn, pages);

        // Copies with one ISBN must describe the same book.
        for (Book existing : getAllCopies()) {
            if (existing.getISBN().equalsIgnoreCase(book.getISBN())
                    && (!existing.getTitle().equalsIgnoreCase(book.getTitle())
                    || !existing.getAuthor().equalsIgnoreCase(book.getAuthor())
                    || existing.getNumberOfPages() != book.getNumberOfPages())) {
                throw new IllegalArgumentException(
                        "This ISBN is already assigned to different book details.");
            }
        }

        availableBooks.add(book);
    }

    // Moves one identified copy from main inventory to lending inventory.
    public boolean borrowBook(int id) {
        Book book = findById(availableBooks, id);
        if (book == null) {
            return false;
        }
        availableBooks.remove(book);
        borrowedBooks.add(book);
        return true;
    }

    // Moves one identified copy from lending inventory back to main inventory.
    public boolean returnBook(int id) {
        Book book = findById(borrowedBooks, id);
        if (book == null) {
            return false;
        }
        borrowedBooks.remove(book);
        availableBooks.add(book);
        return true;
    }

    // Prints every currently available book, using Book.printBookInfo().
    public void printAll() {
        if (availableBooks.isEmpty()) {
            System.out.println("No books are currently available.");
            return;
        }
        System.out.println("\n--- AVAILABLE LIBRARY BOOKS ---");
        for (Book book : availableBooks) {
            book.printBookInfo();
            System.out.println("Available quantity (same ISBN): "
                    + getAvailableQuantity(book.getISBN()));
            System.out.println("-------------------------------");
        }
        System.out.println("Available copies: " + getAvailableCount());
        System.out.println("Borrowed copies: " + getBorrowedCount());
        System.out.println("Total registered copies: " + getTotalCount());
    }

    // Case-insensitive partial-title search of the MAIN inventory only.
    public List<Book> searchByTitle(String title) {
        List<Book> results = new ArrayList<>();
        if (title == null || title.trim().isEmpty()) {
            return results;
        }
        String searchTerm = title.trim().toLowerCase(Locale.ROOT);
        for (Book book : availableBooks) {
            if (book.getTitle().toLowerCase(Locale.ROOT).contains(searchTerm)) {
                results.add(book);
            }
        }
        return results;
    }

    public Book findAvailableById(int id) {
        return findById(availableBooks, id);
    }

    public Book findBorrowedById(int id) {
        return findById(borrowedBooks, id);
    }

    public int getAvailableCount() {
        return availableBooks.size();
    }

    public int getBorrowedCount() {
        return borrowedBooks.size();
    }

    public int getTotalCount() {
        return getAvailableCount() + getBorrowedCount();
    }

    // Counts currently available physical copies of this ISBN.
    public int getAvailableQuantity(String isbn) {
        int quantity = 0;
        for (Book book : availableBooks) {
            if (book.getISBN().equalsIgnoreCase(isbn)) {
                quantity++;
            }
        }
        return quantity;
    }

    private Book findById(List<Book> books, int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    private List<Book> getAllCopies() {
        List<Book> all = new ArrayList<>(availableBooks);
        all.addAll(borrowedBooks);
        return all;
    }
}
