import java.util.*;

// Book Class
class Book {
    private String bookId;
    private String title;
    private String author;
    private boolean isAvailable;

    public Book(String bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }

    public String getBookId() { return bookId; }
    public String getTitle() { return title; }
    public boolean isAvailable() { return isAvailable; }

    public void issueBook() {
        isAvailable = false;
    }

    public void returnBook() {
        isAvailable = true;
    }
}

// User Class
class User {
    private String userId;
    private String name;

    public User(String userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    public String getUserId() { return userId; }
}

// Transaction Class
class Transaction {
    String transactionId;
    Book book;
    User user;
    Date issueDate;
    Date returnDate;

    public Transaction(String id, Book book, User user) {
        this.transactionId = id;
        this.book = book;
        this.user = user;
        this.issueDate = new Date();
    }

    public void returnBook() {
        this.returnDate = new Date();
        book.returnBook();
    }
}

// Library Class
class Library {
    private Map<String, Book> books = new HashMap<>();
    private Map<String, User> users = new HashMap<>();
    private List<Transaction> transactions = new ArrayList<>();

    // Add Book
    public void addBook(Book book) {
        books.put(book.getBookId(), book);
    }

    // Add User
    public void addUser(User user) {
        users.put(user.getUserId(), user);
    }

    // Search Book
    public Book searchBook(String title) {
        for (Book b : books.values()) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                return b;
            }
        }
        return null;
    }

    // Issue Book
    public void issueBook(String bookId, String userId) {
        Book book = books.get(bookId);
        User user = users.get(userId);

        if (book != null && user != null && book.isAvailable()) {
            book.issueBook();
            Transaction txn = new Transaction(UUID.randomUUID().toString(), book, user);
            transactions.add(txn);
            System.out.println("Book issued successfully!");
        } else {
            System.out.println("Book not available or invalid user.");
        }
    }

    // Return Book
    public void returnBook(String bookId) {
        for (Transaction txn : transactions) {
            if (txn.book.getBookId().equals(bookId) && txn.returnDate == null) {
                txn.returnBook();
                System.out.println("Book returned successfully!");
                return;
            }
        }
        System.out.println("Transaction not found.");
    }
}

// Main Class
public class LibraryManagement {
    public static void main(String[] args) {
        Library lib = new Library();

        // Add Books
        lib.addBook(new Book("1", "Java Basics", "James"));
        lib.addBook(new Book("2", "DSA", "Mark"));

        // Add User
        lib.addUser(new User("U1", "Megha"));

        // Issue Book
        lib.issueBook("1", "U1");

        // Search Book
        Book found = lib.searchBook("Java Basics");
        if (found != null) {
            System.out.println("Book Found: " + found.getTitle());
        }

        // Return Book
        lib.returnBook("1");
    }
}