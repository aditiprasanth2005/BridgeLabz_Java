package JavaClassFundamentals.accessModifiers;

/*
 * Q2. Book Library System
 * Create a Book class with public ISBN,
 * protected title and private author.
 * Implement getter and setter methods for author.
 * Create an EBook subclass to access ISBN and title.
 */

class Book {
    public String ISBN;       // Can be accessed from anywhere
    protected String title;   // Accessible within the package and subclasses
    private String author;    // Accessible only within Book class

    // Constructor to initialise book details
    Book(String i, String t, String a) {
        ISBN = i;
        title = t;
        author = a;
    }

    // Getter returns the private author variable
    public String getAuthor() {
        return author;
    }

    // Setter updates the private author variable
    public void setAuthor(String a) {
        author = a;
    }
}

// EBook inherits Book class
class EBook extends Book {

    // super() passes the values to the parent Book constructor
    EBook(String i, String t, String a) {
        super(i, t, a);
    }

    void displayDetails() {
        System.out.println("ISBN: " + ISBN);         // Accessing public variable
        System.out.println("Title: " + title);       // Accessing protected variable
        System.out.println("Author: " + getAuthor()); // Accessing private author through getter
    }
}

public class BookLibrarySystem {
    public static void main(String[] args) {

        // Creating an EBook object
        EBook b1 = new EBook("978-12345", "Harry Potter", "J K Rowling");

        b1.displayDetails(); // Displaying initial book details

        b1.setAuthor("Joanne Rowling"); // Updating author using setter

        System.out.println("Updated Author: " + b1.getAuthor()); // Displaying updated author
    }
}