import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

interface Borrowable {
    boolean canBorrowMore();
    int getMaxBorrowLimit();
}

abstract class LibraryItem {
    private int id;
    private String title;
    private boolean available;

    public LibraryItem() {
        this.id = 0;
        this.title = "Untitled";
        this.available = true;
    }

    public LibraryItem(int id, String title, boolean available) {
        this.id = id;
        this.title = title;
        this.available = available;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    protected String getAvailabilityLabel() {
        return available ? "Yes" : "No";
    }

    public abstract String getItemType();

    @Override
    public String toString() {
        return "[" + getItemType() + " #" + id + "] " + title +
               " | Available: " + getAvailabilityLabel();
    }
}

class Book extends LibraryItem {
    private String author;

    public Book() {
        super();
        this.author = "Unknown Author";
    }

    public Book(int id, String title, String author, boolean available) {
        super(id, title, available);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    @Override
    public String getItemType() {
        return "Book";
    }

    @Override
    public String toString() {
        return super.toString() + " | Author: " + author;
    }
}

class Person {
    private int id;
    private String name;
    private String email;

    public Person() {
        this.id = 0;
        this.name = "Unknown";
        this.email = "unknown@library.edu";
    }

    public Person(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    String getContactInfo() {
        return name + " <" + email + ">";
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Email: " + email;
    }
}

class Member extends Person implements Borrowable {
    private int maxBorrowLimit;
    private List<Integer> borrowedBookIds;

    public Member() {
        super(1, "Default Member", "member@library.edu");
        this.maxBorrowLimit = 3;
        this.borrowedBookIds = new ArrayList<>();
    }

    public Member(int id, String name, String email, int maxBorrowLimit) {
        super(id, name, email);
        this.maxBorrowLimit = Math.max(1, maxBorrowLimit);
        this.borrowedBookIds = new ArrayList<>();
    }

    @Override
    public int getMaxBorrowLimit() {
        return maxBorrowLimit;
    }

    public void setMaxBorrowLimit(int maxBorrowLimit) {
        this.maxBorrowLimit = Math.max(1, maxBorrowLimit);
    }

    @Override
    public boolean canBorrowMore() {
        return borrowedBookIds.size() < maxBorrowLimit;
    }

    public void addBorrowedBook(Book book) {
        if (book != null && canBorrowMore() && !borrowedBookIds.contains(book.getId())) {
            borrowedBookIds.add(book.getId());
        }
    }

    public void removeBorrowedBook(int bookId) {
        borrowedBookIds.remove(Integer.valueOf(bookId));
    }

    public List<Integer> getBorrowedBookIds() {
        return new ArrayList<>(borrowedBookIds);
    }

    public String basicSummary() {
        return "Member: " + getName() + " (" + borrowedBookIds.size() + "/" + maxBorrowLimit + " borrowed)";
    }

    public void exportStatusLog(String fileName) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            writer.write("[" + LocalDateTime.now() + "] " + toString() +
                         " | Contact: " + getContactInfo() +
                         " | Borrowed IDs: " + borrowedBookIds);
            writer.newLine();
        }
    }

    @Override
    public String toString() {
        return "Member #" + getId() + " - " + getName() +
               " (Borrowed: " + borrowedBookIds.size() + "/" + maxBorrowLimit + ")";
    }
}

class BookManager {
    private List<Book> books;

    public BookManager() {
        this.books = new ArrayList<>();
    }

    public void addBook(Book book) {
        if (book != null) {
            books.add(book);
        }
    }

    public void addBook(int id, String title, String author, boolean available) {
        books.add(new Book(id, title, author, available));
    }

    public Book searchById(int id) {
        for (Book b : books) {
            if (b.getId() == id) {
                return b;
            }
        }
        return null;
    }

    public Book searchByTitle(String title) {
        if (title == null) return null;
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title.trim())) {
                return b;
            }
        }
        return null;
    }

    public Book search(int id) {
        return searchById(id);
    }

    public Book search(String title) {
        return searchByTitle(title);
    }

    public List<Book> getBooks() {
        return new ArrayList<>(books);
    }
}

class BorrowReturnManager {
    private BookManager bookManager;
    private Member currentMember;

    public BorrowReturnManager(BookManager bookManager) {
        this(bookManager, new Member(1, "Library Student", "student@taibahu.edu.sa", 3));
    }

    public BorrowReturnManager(BookManager bookManager, Member currentMember) {
        this.bookManager = bookManager;
        this.currentMember = currentMember;
    }

    public Member getCurrentMember() {
        return currentMember;
    }

    public boolean BorrowBooks(int bookId) {
        Book book = bookManager.searchById(bookId);
        if (book != null && book.isAvailable() && currentMember.canBorrowMore()) {
            book.setAvailable(false);
            currentMember.addBorrowedBook(book);
            return true;
        }
        return false;
    }

    public boolean ReturnBooks(int bookId) {
        Book book = bookManager.searchById(bookId);
        if (book != null && !book.isAvailable()) {
            book.setAvailable(true);
            currentMember.removeBorrowedBook(bookId);
            return true;
        }
        return false;
    }
}

class HomePanel extends VBox {
    public HomePanel(MainFrame mainFrame) {
        setAlignment(Pos.CENTER);
        setSpacing(15);
        setPadding(new Insets(30));

        ImageView logoView = new ImageView();
        try {
            Image logoImg = new Image(
                "https://png.pngtree.com/thumb_back/fh260/background/20230921/pngtree-an-old-bookstore-with-many-books-on-the-bookshelves-image_13364491.jpg",
                true
            );
            logoView.setImage(logoImg);
        } catch (Exception ignored) {
        }
        logoView.setFitWidth(300);
        logoView.setFitHeight(220);
        logoView.setPreserveRatio(true);

        Label titleLabel = new Label("Welcome to Library Management System");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        Label subLabel = new Label("Manage, Search, Borrow, and Return Books Easily");
        subLabel.setFont(Font.font("Arial", 14));

        Button enterBtn = new Button("Go to Books Management");
        enterBtn.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        enterBtn.setOnAction(e -> mainFrame.showBooks());

        getChildren().addAll(logoView, titleLabel, subLabel, enterBtn);
    }
}

class BooksPanel extends BorderPane {
    private BookManager manager;
    private BorrowReturnManager borrowReturn;
    private TextArea displayArea;
    private TextField searchField;
    private TextField bookIdField;
    private Label statusLabel;
    private Label memberLabel;

    public BooksPanel(MainFrame mainFrame, BookManager manager, BorrowReturnManager borrowReturn) {
        this.manager = manager;
        this.borrowReturn = borrowReturn;

        setPadding(new Insets(15));

        Button backBtn = new Button("<- Home");
        searchField = new TextField();
        searchField.setPromptText("Enter Book Title");
        Button searchBtn = new Button("Search");
        Button showAllBtn = new Button("Show All");

        HBox topBar = new HBox(10, backBtn, new Label("Title:"), searchField, searchBtn, showAllBtn);
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setPadding(new Insets(0, 0, 10, 0));

        displayArea = new TextArea();
        displayArea.setEditable(false);

        bookIdField = new TextField();
        bookIdField.setPromptText("Book ID");
        bookIdField.setPrefWidth(100);
        Button borrowBtn = new Button("Borrow Book");
        Button returnBtn = new Button("Return Book");

        HBox actionRow = new HBox(10, new Label("Book ID:"), bookIdField, borrowBtn, returnBtn);
        actionRow.setAlignment(Pos.CENTER_LEFT);

        memberLabel = new Label(borrowReturn.getCurrentMember().basicSummary());
        statusLabel = new Label("Ready");

        VBox bottomBox = new VBox(8, memberLabel, actionRow, statusLabel);
        bottomBox.setPadding(new Insets(10, 0, 0, 0));

        setTop(topBar);
        setCenter(displayArea);
        setBottom(bottomBox);

        backBtn.setOnAction(e -> mainFrame.showHome());

        searchBtn.setOnAction(e -> {
            String title = searchField.getText().trim();
            if (title.isEmpty()) {
                statusLabel.setText("Please enter a book title.");
                return;
            }
            Book found = manager.search(title);
            if (found != null) {
                displayArea.setText(found.toString());
                statusLabel.setText("Book found.");
            } else {
                displayArea.setText("");
                statusLabel.setText("Book not found.");
            }
        });

        showAllBtn.setOnAction(e -> {
            refreshBooks();
            statusLabel.setText("Displaying all books.");
        });

        borrowBtn.setOnAction(e -> handleBorrow());
        returnBtn.setOnAction(e -> handleReturn());
    }

    private void handleBorrow() {
        try {
            int id = Integer.parseInt(bookIdField.getText().trim());
            Book book = manager.search(id);
            Member member = borrowReturn.getCurrentMember();

            if (book == null) {
                statusLabel.setText("Book not found.");
            } else if (!book.isAvailable()) {
                statusLabel.setText("Book is already borrowed.");
            } else if (!member.canBorrowMore()) {
                statusLabel.setText("Borrow limit reached (" + member.getMaxBorrowLimit() + " books max).");
            } else {
                borrowReturn.BorrowBooks(id);
                member.exportStatusLog("library_transactions.txt");
                memberLabel.setText(member.basicSummary());
                statusLabel.setText("Book borrowed successfully & logged to file.");
                refreshBooks();
            }
        } catch (NumberFormatException ex) {
            statusLabel.setText("Invalid ID. Enter a valid number.");
        } catch (IOException ex) {
            statusLabel.setText("Book borrowed, but failed to write log file: " + ex.getMessage());
            refreshBooks();
        }
    }

    private void handleReturn() {
        try {
            int id = Integer.parseInt(bookIdField.getText().trim());
            Book book = manager.search(id);
            Member member = borrowReturn.getCurrentMember();

            if (book == null) {
                statusLabel.setText("Book not found.");
            } else if (book.isAvailable()) {
                statusLabel.setText("Book is already available.");
            } else {
                borrowReturn.ReturnBooks(id);
                member.exportStatusLog("library_transactions.txt");
                memberLabel.setText(member.basicSummary());
                statusLabel.setText("Book returned successfully & logged to file.");
                refreshBooks();
            }
        } catch (NumberFormatException ex) {
            statusLabel.setText("Invalid ID. Enter a valid number.");
        } catch (IOException ex) {
            statusLabel.setText("Book returned, but failed to write log file: " + ex.getMessage());
            refreshBooks();
        }
    }

    public void refreshBooks() {
        StringBuilder sb = new StringBuilder();
        for (Book b : manager.getBooks()) {
            sb.append(b.toString()).append("\n");
        }
        displayArea.setText(sb.toString());
        memberLabel.setText(borrowReturn.getCurrentMember().basicSummary());
    }
}

public class MainFrame extends Application {
    private Stage primaryStage;
    private Scene homeScene;
    private Scene booksScene;
    private BookManager manager;
    private BorrowReturnManager borrowReturn;
    private HomePanel homePanel;
    private BooksPanel booksPanel;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;
        manager = new BookManager();
        Member defaultMember = new Member(1001, "Student Member", "student@library.edu", 3);
        borrowReturn = new BorrowReturnManager(manager, defaultMember);

        manager.addBook(new Book(101, "Atomic Habits", "James Clear", true));
        manager.addBook(new Book(102, "The Alchemist", "Paulo Coelho", true));
        manager.addBook(new Book(103, "Rich Dad Poor Dad", "Robert Kiyosaki", false));
        manager.addBook(new Book(104, "It Ends with Us", "Colleen Hoover", true));
        manager.addBook(new Book(105, "Harry Potter", "J.K. Rowling", false));
        manager.addBook(new Book(106, "The Psychology of Money", "Morgan Housel", true));

        homePanel = new HomePanel(this);
        booksPanel = new BooksPanel(this, manager, borrowReturn);

        homeScene = new Scene(homePanel, 640, 500);
        booksScene = new Scene(booksPanel, 640, 500);

        primaryStage.setTitle("Library Management System - CS113");
        showHome();
        primaryStage.show();
    }

    public void showHome() {
        primaryStage.setScene(homeScene);
    }

    public void showBooks() {
        booksPanel.refreshBooks();
        primaryStage.setScene(booksScene);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
