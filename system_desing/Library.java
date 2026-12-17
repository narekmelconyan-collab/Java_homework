
package system_desing;

import java.util.Arrays;

/**
 * Represents a library that stores and manages books.
 * Each library has a name and an array of Book objects.
 */
public class Library {

    /** The name of the library. */
    protected String libraryName;

    /** An array that stores the books in the library. */
    private Book[] books;

    /** The current number of books in the library. */
    private int bookCount;

    /**
     * Constructs a new Library object.
     *
     * @param libraryName the name of the library
     */
    public Library(String libraryName) {
        this.libraryName = libraryName;
        this.books = new Book[0];
        this.bookCount = 0;
    }

    /**
     * Adds a book to the library.
     * If the given book is null, it will not be added.
     *
     * @param book the Book object to add
     */
    public void addBook(Book book) {
        if (book == null) {
            System.out.println("Cannot add an empty book.");
            return;
        }

        books = Arrays.copyOf(books, bookCount + 1);
        books[bookCount] = book;
        bookCount++;
    }

    /**
     * Displays all books stored in the library.
     * If the library is empty, displays an appropriate message.
     * This method has package-private access.
     */
    void showBooks() {
        System.out.println("\nLibrary: " + libraryName);

        if (bookCount == 0) {
            System.out.println("No books in this library.");
            return;
        }

        for (int i = 0; i < bookCount; i++) {
            System.out.println((i + 1) + ". " + books[i]);
        }
    }
}
