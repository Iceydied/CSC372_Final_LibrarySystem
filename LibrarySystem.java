import java.util.List;
import java.util.Scanner;

/** Console-based library application with the six menu options in the rubric. */
public class LibrarySystem {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("Welcome to the Basic Library System!");
        while (running) {
            showMenu();
            int choice = readInt(scanner, "Select an option (1-6): ");

            switch (choice) {
                case 1:
                    addBook(scanner, inventory);
                    break;
                case 2:
                    borrowBook(scanner, inventory);
                    break;
                case 3:
                    returnBook(scanner, inventory);
                    break;
                case 4:
                    searchByTitle(scanner, inventory);
                    break;
                case 5:
                    inventory.printAll();
                    break;
                case 6:
                    System.out.println("Exiting the program. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1 through 6.");
            }
        }
        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\n========== LIBRARY MENU ==========");
        System.out.println("1. Add Book");
        System.out.println("2. Borrow Book");
        System.out.println("3. Return Book");
        System.out.println("4. Search by Title");
        System.out.println("5. Print All Books");
        System.out.println("6. Exit");
        System.out.println("==================================");
    }

    private static void addBook(Scanner scanner, Inventory inventory) {
        System.out.println("\n--- ADD BOOK ---");
        int id = readPositiveInt(scanner, "Enter unique book ID: ");
        String title = readNonEmptyText(scanner, "Enter title: ");
        String author = readNonEmptyText(scanner, "Enter author: ");
        String isbn = readNonEmptyText(scanner, "Enter ISBN: ");
        int pages = readPositiveInt(scanner, "Enter number of pages: ");

        try {
            inventory.addBook(id, title, author, isbn, pages);
            System.out.println("Book added to the library.");
            System.out.println("Available copies for ISBN " + isbn + ": "
                    + inventory.getAvailableQuantity(isbn));
        } catch (IllegalArgumentException exception) {
            System.out.println("Unable to add book: " + exception.getMessage());
        }
    }

    private static void borrowBook(Scanner scanner, Inventory inventory) {
        System.out.println("\n--- BORROW BOOK ---");
        int id = readPositiveInt(scanner, "Enter the book ID to borrow: ");
        Book book = inventory.findAvailableById(id);

        if (book == null) {
            if (inventory.findBorrowedById(id) != null) {
                System.out.println("Unable to borrow: this book is already borrowed.");
            } else {
                System.out.println("Unable to borrow: book ID not found.");
            }
            return;
        }

        inventory.borrowBook(id);
        System.out.println("Book successfully borrowed.");
        System.out.println("Available copies for ISBN " + book.getISBN() + ": "
                + inventory.getAvailableQuantity(book.getISBN()));
    }

    private static void returnBook(Scanner scanner, Inventory inventory) {
        System.out.println("\n--- RETURN BOOK ---");
        int id = readPositiveInt(scanner, "Enter the book ID to return: ");
        Book book = inventory.findBorrowedById(id);

        if (book == null) {
            System.out.println("Unable to return: this book is not currently lent out.");
            return;
        }

        inventory.returnBook(id);
        System.out.println("Book successfully returned.");
        System.out.println("Available copies for ISBN " + book.getISBN() + ": "
                + inventory.getAvailableQuantity(book.getISBN()));
    }

    private static void searchByTitle(Scanner scanner, Inventory inventory) {
        System.out.println("\n--- SEARCH BY TITLE ---");
        String title = readNonEmptyText(scanner, "Enter full or partial title: ");
        List<Book> matches = inventory.searchByTitle(title);

        if (matches.isEmpty()) {
            System.out.println("No matching book found.");
            return;
        }

        System.out.println("Found " + matches.size() + " available matching copy/copies:");
        for (Book book : matches) {
            book.printBookInfo();
            System.out.println("Available quantity (same ISBN): "
                    + inventory.getAvailableQuantity(book.getISBN()));
            System.out.println("-------------------------------");
        }
    }

    // NumberFormatException is handled so invalid numeric input never crashes the menu.
    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = scanner.nextLine().trim();
            try {
                return Integer.parseInt(text);
            } catch (NumberFormatException exception) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    private static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            int number = readInt(scanner, prompt);
            if (number > 0) {
                return number;
            }
            System.out.println("Invalid input. Please enter a positive whole number.");
        }
    }

    private static String readNonEmptyText(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = scanner.nextLine().trim();
            if (!text.isEmpty()) {
                return text;
            }
            System.out.println("Invalid input. This field cannot be blank.");
        }
    }
}
