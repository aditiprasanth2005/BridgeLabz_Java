package JavaKeywords;

/*
 * Q2. Library Management System
 * Create a Book class with libraryName, title, author and isbn.
 * Use static for the shared library name.
 * Use this to initialise book details.
 * Use final for ISBN and instanceof to verify the object type.
 */

class Book {
    static String libraryName = "SRM Central Library"; // Shared by all books

    String title;
    String author;
    final String isbn; // Unique identifier that cannot be reassigned

    Book(String title, String author, String isbn) {
        this.title = title; // Initialise instance variable
        this.author = author;
        this.isbn = isbn; // Initialise final variable
    }

    // Static method to display common library name
    static void displayLibraryName() {
        System.out.println("Library Name: " + libraryName);
    }

    // Instance method to display individual book details
    void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + isbn);
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {

        Book b1 = new Book("Harry Potter", "J K Rowling", "ISBN101");
        Book b2 = new Book("Princess Diaries", "Meg Cabot", "ISBN102");

        Book.displayLibraryName(); // Calling static method using class name

        // Checking whether b1 is a Book object
        if (b1 instanceof Book) {
            b1.displayDetails();
        }

        System.out.println();

        // Checking whether b2 is a Book object
        if (b2 instanceof Book) {
            b2.displayDetails();
        }
    }
}