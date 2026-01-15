import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

// Book class (OOD principles: Encapsulation, Abstraction)
class Book {
    private int id;
    private String title;
    private boolean isBorrowed;

    public Book(int id, String title) {
        this.id = id;
        this.title = title;
        this.isBorrowed = false;
    }

    //Encapsulation and Abstraction:   
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }
    //-encapsulates properties like id, title, and isBorrowed with methods to operate  


    //Function to borrow book (if-else Usage)
    public void borrowBook() throws Exception {
        if (isBorrowed) {
            throw new Exception("Book is already borrowed!");
        }
        isBorrowed = true;
    }

    public void returnBook() {
        isBorrowed = false;
    }

    @Override
    public String toString() {
        return "Book{" + "id=" + id + ", title='" + title + '\'' + ", isBorrowed=" + isBorrowed + '}';
    }
}

// Library class (OOD principles: Single Responsibility, Dependency Inversion)
class Library {
    private List<Book> books; //List<Book> (array list)

    public Library() {
        books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    // Example Usage
    //library.addBook(new Book(1, "Java Programming"));

    public Optional<Book> findBookById(int id) {
        return books.stream().filter(book -> book.getId() == id).findFirst();
        //Uses Streams API to iterate through the books list.
        //filter narrows down books where book.getId() matches the id.
        //-findFirst retrieves the first match (or empty if none found).
    }

    // Example Usage
    // Optional<Book> book = library.findBookById(1);
    // if (book.isPresent()) {
    //     System.out.println("Found book: " + book.get().getTitle());
    // } else {
    //     System.out.println("Book not found.");
    // }

    public List<Book> getAvailableBooks() {
        return books.stream().filter(book -> !book.isBorrowed()).collect(Collectors.toList());
        //filter selects books where !book.isBorrowed() is true.
        //collect(Collectors.toList()) gathers these books into a List.
    }

    public List<Book> getAllBooks() {
        return books;
    }
}

// Library Management System
public class LibraryManagementSystem {
    private static Library library = new Library();

    public static void main(String[] args) {
        // Initialize library with sample data
        initializeLibrary();

        // Multithreading: Simulate multiple users accessing the library
        Thread user1 = new Thread(() -> userOperations(1, true)); // Borrow a book
        Thread user2 = new Thread(() -> userOperations(2, false)); // Return a book

        user1.start();
        user2.start();

        try {
            user1.join();
            user2.join();
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted: " + e.getMessage());
        }

        // Save library data to a file (I/O Stream demonstration)
        saveLibraryToFile("library_data.txt");

        // Load and print library data from file
        loadLibraryFromFile("library_data.txt");
    }

    //Add New Book with HardCode
    private static void initializeLibrary() {
        library.addBook(new Book(1, "Java Programming"));
        library.addBook(new Book(2, "Data Structures and Algorithms"));
        library.addBook(new Book(3, "Database Management Systems"));
    }

    private static void userOperations(int bookId, boolean borrow) {
        try {
            Optional<Book> bookOptional = library.findBookById(bookId);
            if (bookOptional.isPresent()) {
                Book book = bookOptional.get();
                if (borrow) {
                    book.borrowBook();
                    System.out.println(Thread.currentThread().getName() + " borrowed: " + book.getTitle());
                } else {
                    book.returnBook();
                    System.out.println(Thread.currentThread().getName() + " returned: " + book.getTitle());
                }
            } else {
                System.out.println("Book with ID " + bookId + " not found.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void saveLibraryToFile(String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            // FileWriter: Opens the file for writing. If the file doesn’t exist, it’s created.
            // BufferedWriter: Adds buffering to FileWriter for efficient writing.
            for (Book book : library.getAllBooks()) {
                writer.write(book.toString());
                writer.newLine();
                //Loops through all the books in the library (library.getAllBooks()).
                //Writes the string representation of each book (from book.toString()) to the file.
            }
            System.out.println("Library data saved to file.");
        } catch (IOException e) {
            System.out.println("Error saving library data: " + e.getMessage());
        }
    }

    private static void loadLibraryFromFile(String fileName) {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            System.out.println("\nLibrary Data from File:");
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading library data: " + e.getMessage());
        }
    }
}
