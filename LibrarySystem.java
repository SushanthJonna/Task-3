import java.util.ArrayList;
import java.util.Scanner;

/*
 * Book class: represents a book in the library
 */
class Book {
    private static int idCounter = 1; // auto-increment id

    private int id;
    private String title;
    private String author;
    private boolean isIssued;
    private int issuedToUserId; // -1 if not issued

    public Book(String title, String author) {
        this.id = idCounter++;
        this.title = title;
        this.author = author;
        this.isIssued = false;
        this.issuedToUserId = -1;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isIssued() {
        return isIssued;
    }

    public int getIssuedToUserId() {
        return issuedToUserId;
    }

    public void issueTo(int userId) {
        this.isIssued = true;
        this.issuedToUserId = userId;
    }

    public void returned() {
        this.isIssued = false;
        this.issuedToUserId = -1;
    }

    @Override
    public String toString() {
        if (isIssued) {
            return String.format("[Book ID:%d] \"%s\" by %s - ISSUED (to User ID %d)", id, title, author,
                    issuedToUserId);
        } else {
            return String.format("[Book ID:%d] \"%s\" by %s - AVAILABLE", id, title, author);
        }
    }
}

/*
 * Abstract Person class to demonstrate Abstraction.
 * Concrete classes (like User) must implement getRole().
 */
abstract class Person {
    protected int id;
    protected String name;

    public Person(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public abstract String getRole(); // abstraction: what role the person has

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}

/*
 * User class represents a library member (inherits from Person).
 * Demonstrates Inheritance and Polymorphism (overrides getRole()).
 */
class User extends Person {
    private static int idCounter = 1; // auto-increment user id
    private String email;

    public User(String name, String email) {
        super(idCounter++, name);
        this.email = email;
    }

    @Override
    public String getRole() {
        return "Library Member";
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return String.format("[User ID:%d] %s (%s) - %s", id, name, email, getRole());
    }
}

/*
 * Library class: manages books and users and implements issue/return
 * operations.
 */
class Library {
    private ArrayList<Book> books;
    private ArrayList<User> users;

    public Library() {
        books = new ArrayList<Book>();
        users = new ArrayList<User>();
    }

    // Add a book to library
    public void addBook(String title, String author) {
        Book b = new Book(title, author);
        books.add(b);
        System.out.println("Added: " + b);
    }

    // Add a user to library
    public void addUser(String name, String email) {
        User u = new User(name, email);
        users.add(u);
        System.out.println("Registered: " + u);
    }

    // Find book by ID, return null if not found
    private Book findBookById(int bookId) {
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b.getId() == bookId) {
                return b;
            }
        }
        return null;
    }

    // Find user by ID, return null if not found
    private User findUserById(int userId) {
        for (int i = 0; i < users.size(); i++) {
            User u = users.get(i);
            if (u.getId() == userId) {
                return u;
            }
        }
        return null;
    }

    // Issue a book to a user
    public void issueBook(int bookId, int userId) {
        Book b = findBookById(bookId);
        if (b == null) {
            System.out.println("Book with ID " + bookId + " not found.");
            return;
        }

        User u = findUserById(userId);
        if (u == null) {
            System.out.println("User with ID " + userId + " not found.");
            return;
        }

        if (b.isIssued()) {
            System.out.println("Book is already issued to User ID " + b.getIssuedToUserId() + ".");
            return;
        }

        b.issueTo(userId);
        System.out.println("Book issued successfully: " + b);
    }

    // Return a book
    public void returnBook(int bookId) {
        Book b = findBookById(bookId);
        if (b == null) {
            System.out.println("Book with ID " + bookId + " not found.");
            return;
        }

        if (!b.isIssued()) {
            System.out.println("This book is not issued to anyone.");
            return;
        }

        int userId = b.getIssuedToUserId();
        b.returned();
        System.out
                .println("Book returned successfully. (Book ID " + bookId + " was returned by User ID " + userId + ")");
    }

    // Display all books
    public void displayBooks() {
        if (books.size() == 0) {
            System.out.println("No books in the library currently.");
            return;
        }
        System.out.println("Books in Library:");
        for (int i = 0; i < books.size(); i++) {
            System.out.println("  " + books.get(i));
        }
    }

    // Display all users
    public void displayUsers() {
        if (users.size() == 0) {
            System.out.println("No registered users.");
            return;
        }
        System.out.println("Registered Users:");
        for (int i = 0; i < users.size(); i++) {
            System.out.println("  " + users.get(i));
        }
    }
}

/*
 * Main program with a menu-driven interface to interact with the library.
 */
public class LibrarySystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library lib = new Library();

        // preload some data (optional)
        lib.addBook("The Alchemist", "Paulo Coelho");
        lib.addBook("Clean Code", "Robert C. Martin");
        lib.addUser("Alice", "alice@example.com");
        lib.addUser("Bob", "bob@example.com");

        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Choose an option: ");
            int choice = -1;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Enter a valid numeric choice.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter book title: ");
                    String title = sc.nextLine().trim();
                    System.out.print("Enter book author: ");
                    String author = sc.nextLine().trim();
                    lib.addBook(title, author);
                    break;

                case 2:
                    System.out.print("Enter user name: ");
                    String name = sc.nextLine().trim();
                    System.out.print("Enter user email: ");
                    String email = sc.nextLine().trim();
                    lib.addUser(name, email);
                    break;

                case 3:
                    lib.displayBooks();
                    break;

                case 4:
                    lib.displayUsers();
                    break;

                case 5:
                    System.out.print("Enter Book ID to issue: ");
                    int bookIdIssue = Integer.parseInt(sc.nextLine().trim());
                    System.out.print("Enter User ID to issue to: ");
                    int userIdIssue = Integer.parseInt(sc.nextLine().trim());
                    lib.issueBook(bookIdIssue, userIdIssue);
                    break;

                case 6:
                    System.out.print("Enter Book ID to return: ");
                    int bookIdReturn = Integer.parseInt(sc.nextLine().trim());
                    lib.returnBook(bookIdReturn);
                    break;

                case 7:
                    System.out.println("Exiting. Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
                    break;
            }
            System.out.println(); // blank line
        }

        sc.close();
    }

    private static void printMenu() {
        System.out.println("=== Library Management System ===");
        System.out.println("1. Add Book");
        System.out.println("2. Register User");
        System.out.println("3. Display All Books");
        System.out.println("4. Display All Users");
        System.out.println("5. Issue Book");
        System.out.println("6. Return Book");
        System.out.println("7. Exit");
    }
}
