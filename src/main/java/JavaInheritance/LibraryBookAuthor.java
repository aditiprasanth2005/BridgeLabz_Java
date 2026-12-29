
package JavaInheritance;

/*
 * Q4. Library Management with Books and Authors
 * Book is the superclass.
 * Author is the subclass.
 * Author inherits book details and adds name and bio.
 */

class Book {
    String title;
    int publicationYear;

    Book(String title, int publicationYear) {
        this.title = title;
        this.publicationYear = publicationYear;
    }
}

class Author extends Book {
    String name;
    String bio;

    Author(String title, int publicationYear,
           String name, String bio) {

        super(title, publicationYear);

        this.name = name;
        this.bio = bio;
    }

    // Display inherited and author-specific information
    void displayInfo() {
        System.out.println("Book Title: " + title);
        System.out.println("Publication Year: " + publicationYear);
        System.out.println("Author Name: " + name);
        System.out.println("Author Biography: " + bio);
    }
}

public class LibraryBookAuthor {
    public static void main(String[] args) {

        Author author = new Author(
                "Harry Potter",
                1997,
                "J K Rowling",
                "British author known for the Harry Potter series"
        );

        author.displayInfo();
    }
}
