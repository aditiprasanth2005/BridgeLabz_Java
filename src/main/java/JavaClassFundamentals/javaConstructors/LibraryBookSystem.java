package JavaClassFundamentals.javaConstructors;

/*
 * Q5. Library Book System
 * Create a Book class with title, author, price and availability.
 * Implement a method to borrow a book.
 */

class Books {
    String title;
    String author;
    double price;
    boolean availability;

    Books(String t, String a, double p, boolean available) {
        title = t;
        author = a;
        price = p;
        availability = available;
    }

    void borrowBook() {
        if (availability) {
            System.out.println("Book is Available!");
            availability = false;
        } else {
            System.out.println("Book not Available!");
        }
    }
}

public class LibraryBookSystem {
    public static void main(String[] args) {

        Books b1 = new Books("Harry Potter", "J K Rowling", 599, true);

        System.out.println("Book Title: " + b1.title);
        System.out.println("Author: " + b1.author);
        System.out.println("Price: " + b1.price);
        System.out.println("Available: " + b1.availability);

        b1.borrowBook();

        Books b2 = new Books("Princess Diaries", "Meg Cabot", 399, false);
        b2.borrowBook();

        System.out.println("Available after borrowing: " + b1.availability);
    }
}