package libraryproject;
import java.util.ArrayList;

public class BookManager {
    
private ArrayList<Book> books;

public BookManager() {
    books = new ArrayList<>();
}

// Add Book
public void addBook(Book book) {
    books.add(book);
}

// Get All Books
public ArrayList<Book> getBooks() {
    return books;
}

// Search By Title
public Book searchByTitle(String title) {

    for (Book book : books) {

        if (book.getTitle().equalsIgnoreCase(title)) {
            return book;
        }
    }

    return null;
}

// Search By ID
public Book searchById(int bookId) {

    for (Book book : books) {

        if (book.getBookId() == bookId) {
            return book;
        }
    }

    return null;
}

// Display All Books
public void displayBooks() {

    for (Book book : books) {
        System.out.println(book);
    }
}
}
