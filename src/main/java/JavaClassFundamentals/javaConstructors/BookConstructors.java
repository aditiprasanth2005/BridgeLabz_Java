package JavaClassFundamentals.javaConstructors;

/*
 * Q1. Book Constructors
 * Create a Book class with title, author and price.
 * Implement default and parameterized constructors to initialise book details.
 */

class Book {
    String title;
    String author;
    int price;

    Book() {
        title = "Unknown";
        author = "Unknown";
        price = 0;
    }

    Book(String t, String a, int p) {
        title = t;
        author = a;
        price = p;
    }
}

public class BookConstructors {
    public static void main(String[] args) {
        Book b1 = new Book();
        b1.title = "Harry Potter";
        b1.author = "J K Rowling";
        b1.price = 599;

        Book b2 = new Book("Princess Diaries", "Meg Cabot", 399);

        System.out.println("Title : " + b1.title);
        System.out.println("Author : " + b1.author);
        System.out.println("Price : " + b1.price);

        System.out.println("Title : " + b2.title);
        System.out.println("Author : " + b2.author);
        System.out.println("Price : " + b2.price);
    }
}