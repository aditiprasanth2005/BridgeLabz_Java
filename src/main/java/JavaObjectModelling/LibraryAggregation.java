package JavaObjectModelling;

/*
 * Q1. Library and Books - Aggregation
 * A Library contains multiple Book objects.
 * Books can exist independently of a Library.
 */

import java.util.ArrayList;

class Book {
    String title;
    String author;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    void displayDetails() {
        System.out.println(title + " by " + author);
    }
}

class Library {
    String libraryName;
    ArrayList<Book> books;

    Library(String libraryName) {
        this.libraryName = libraryName;
        books = new ArrayList<>();
    }

    // Add an existing Book object to the library
    void addBook(Book book) {
        books.add(book);
    }

    void displayBooks() {
        System.out.println("\nLibrary: " + libraryName);

        for (Book book : books) {
            book.displayDetails();
        }
    }
}

public class LibraryAggregation {
    public static void main(String[] args) {

        // Books are created independently of libraries
        Book b1 = new Book("Harry Potter", "J K Rowling");
        Book b2 = new Book("Princess Diaries", "Meg Cabot");
        Book b3 = new Book("Atomic Habits", "James Clear");

        Library l1 = new Library("Central Library");
        Library l2 = new Library("Department Library");

        // Existing books are added to different libraries
        l1.addBook(b1);
        l1.addBook(b2);
        l2.addBook(b3);

        l1.displayBooks();
        l2.displayBooks();

        // b1 still exists independently of the library
        System.out.println("\nIndependent Book:");
        b1.displayDetails();
    }
}
