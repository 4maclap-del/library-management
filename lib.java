import java.util.Scanner;

// Custom Exceptions
class BookNotFoundException extends Exception {
    public BookNotFoundException(String message) 
    { 
        super(message); 
    }
}

class BookAlreadyIssuedException extends Exception {
    public BookAlreadyIssuedException(String message) 
    { 
        super(message); 
    }
}

class UserNotFoundException extends Exception {
    public UserNotFoundException(String message) 
    {
         super(message); 
    }
}

// Book class
class Book {
    private String id;
    private String title;
    private String author;
    private boolean isIssued;

    public Book(String id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public boolean isIssued() { return isIssued; }

    public void issueBook() throws BookAlreadyIssuedException {
        if (isIssued) {
            throw new BookAlreadyIssuedException("Book '" + title + "' is already issued.");
        }
        isIssued = true;
    }

    public void returnBook() { isIssued = false; }

    public String toString() {
        return id + ": " + title + " by " + author + (isIssued ? " (Issued)" : " (Available)");
    }
}

// User class
class User {
    private String userId;
    private String name;

    public User(String userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }

    public void borrowBook(Book book) throws BookAlreadyIssuedException {
        book.issueBook();
    }

    public void returnBook(Book book) {
        book.returnBook();
    }

    public String toString() {
        return userId + ": " + name;
    }
}

// Library class with arrays
class Library {
    private Book[] books;
    private User[] users;
    private int bookCount;
    private int userCount;
    private final int MAX_BOOKS = 100;
    private final int MAX_USERS = 50;

    public Library() {
        books = new Book[MAX_BOOKS];
        users = new User[MAX_USERS];
        bookCount = 0;
        userCount = 0;
    }

    public void addBook(Book book) {
        if (bookCount < MAX_BOOKS) {
            books[bookCount++] = book;
        } else {
            System.out.println("Library full. Cannot add more books.");
        }
    }

    public void addUser(User user) {
        if (userCount < MAX_USERS) {
            users[userCount++] = user;
        } else {
            System.out.println("User limit reached. Cannot add more users.");
        }
    }

    public void viewBooks() {
        System.out.println("Books in library:");
        for (int i = 0; i < bookCount; i++) {
            System.out.println(books[i]);
        }
    }

    private Book findBookById(String bookId) throws BookNotFoundException {
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getId().equals(bookId)) {
                return books[i];
            }
        }
        throw new BookNotFoundException("Book with ID " + bookId + " not found.");
    }

    private User findUserById(String userId) throws UserNotFoundException {
        for (int i = 0; i < userCount; i++) {
            if (users[i].getUserId().equals(userId)) {
                return users[i];
            }
        }
        throw new UserNotFoundException("User with ID " + userId + " not found.");
    }

    public void issueBook(String bookId, String userId)
            throws BookNotFoundException, UserNotFoundException, BookAlreadyIssuedException {
        Book book = findBookById(bookId);
        User user = findUserById(userId);
        user.borrowBook(book);
        System.out.println("Book '" + book.getTitle() + "' issued to " + user.getName());
    }

    public void returnBook(String bookId, String userId)
            throws BookNotFoundException, UserNotFoundException {
        Book book = findBookById(bookId);
        User user = findUserById(userId);
        user.returnBook(book);
        System.out.println("Book '" + book.getTitle() + "' returned by " + user.getName());
    }
}


public class lib {
    public static void main(String[] args) {
        Library library = new Library();

        // Adding some default data
        library.addBook(new Book("B001", "Java Programming", "Author A"));
        library.addBook(new Book("B002", "Data Structures", "Author B"));
        library.addUser(new User("U001", "Alice"));
        library.addUser(new User("U002", "Bob"));

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== Library Menu ===");
            System.out.println("1. View Books");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Add Book");
            System.out.println("5. Add User");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            try {
                switch (choice) {
                    case 1:
                        library.viewBooks();
                        break;
                    case 2:
                        System.out.print("Enter Book ID to issue: ");
                        String issueBookId = sc.nextLine();
                        System.out.print("Enter User ID: ");
                        String issueUserId = sc.nextLine();
                        library.issueBook(issueBookId, issueUserId);
                        break;
                    case 3:
                        System.out.print("Enter Book ID to return: ");
                        String returnBookId = sc.nextLine();
                        System.out.print("Enter User ID: ");
                        String returnUserId = sc.nextLine();
                        library.returnBook(returnBookId, returnUserId);
                        break;
                    case 4:
                        System.out.print("Enter new Book ID: ");
                        String newBookId = sc.nextLine();
                        System.out.print("Enter Book Title: ");
                        String newBookTitle = sc.nextLine();
                        System.out.print("Enter Author: ");
                        String newBookAuthor = sc.nextLine();
                        library.addBook(new Book(newBookId, newBookTitle, newBookAuthor));
                        System.out.println("Book added.");
                        break;
                    case 5:
                        System.out.print("Enter new User ID: ");
                        String newUserId = sc.nextLine();
                        System.out.print("Enter User Name: ");
                        String newUserName = sc.nextLine();
                        library.addUser(new User(newUserId, newUserName));
                        System.out.println("User added.");
                        break;
                    case 6:
                        System.out.println("Exiting... Goodbye!");
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid option. Try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
