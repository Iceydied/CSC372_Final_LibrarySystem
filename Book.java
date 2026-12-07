/**
 * Represents one physical copy of a book in the library.
 * Each copy has its own unique ID, even if multiple copies share an ISBN.
 */
public class Book {
    private int id;
    private String title;
    private String author;
    private String isbn;
    private int numberOfPages;

    // Default constructor required by the assignment.
    public Book() {
        this.id = 0;
        this.title = "";
        this.author = "";
        this.isbn = "";
        this.numberOfPages = 0;
    }

    // Parameterized constructor: exactly five book attributes.
    public Book(int id, String title, String author, String isbn, int numberOfPages) {
        setId(id);
        setTitle(title);
        setAuthor(author);
        setISBN(isbn);
        setNumberOfPages(numberOfPages);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Book ID must be a positive number.");
        }
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        this.title = title.trim();
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be empty.");
        }
        this.author = author.trim();
    }

    public String getISBN() {
        return isbn;
    }

    public void setISBN(String isbn) {
        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("ISBN cannot be empty.");
        }
        this.isbn = isbn.trim();
    }

    public int getNumberOfPages() {
        return numberOfPages;
    }

    public void setNumberOfPages(int numberOfPages) {
        if (numberOfPages <= 0) {
            throw new IllegalArgumentException("Number of pages must be positive.");
        }
        this.numberOfPages = numberOfPages;
    }

    // Prints the five book attributes. Inventory prints the available quantity.
    public void printBookInfo() {
        System.out.println("Book ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + isbn);
        System.out.println("Pages: " + numberOfPages);
    }
}
