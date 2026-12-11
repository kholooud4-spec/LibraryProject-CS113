package libraryproject;
public class Book {
    
private int bookId;
private String title;
private String author;
private boolean available;

// Default Constructor
public Book() {
}

// Parameterized Constructor
public Book(int bookId, String title, String author, boolean available) {
    this.bookId = bookId;
    this.title = title;
    this.author = author;
    this.available = available;
}

// Getters
public int getBookId() {
    return bookId;
}

public String getTitle() {
    return title;
}

public String getAuthor() {
    return author;
}

public boolean isAvailable() {
    return available;
}

// Setters
public void setBookId(int bookId) {
    this.bookId = bookId;
}

public void setTitle(String title) {
    this.title = title;
}

public void setAuthor(String author) {
    this.author = author;
}

public void setAvailable(boolean available) {
    this.available = available;
}

// Display Book Information
@Override
public String toString() {
    return "ID: " + bookId
            + " | Title: " + title
            + " | Author: " + author
            + " | Status: " + (available ? "Available" : "Borrowed");
}

    Object getId() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

}
