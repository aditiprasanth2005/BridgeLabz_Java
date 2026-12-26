package javaClassAndObject.Level_1;

/*
 * Question 3: Handle Book Details
 * Create a Book class with attributes title, author and price.
 * Add a method to display the book details.
 * Hint: Use a class, object, attributes and a display method.
 */

class Book {

    String title;
    String author;
    double price;

    void displayDetails() {
        System.out.println("Book Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }
}

public class BookDetails {

    public static void main(String[] args) {

        // Create a Book object.
        Book book1 = new Book();

        // Assign values to the book's attributes.
        book1.title = "The Alchemist";
        book1.author = "Paulo Coelho";
        book1.price = 399.0;

        // Display the book details.
        book1.displayDetails();
    }
}