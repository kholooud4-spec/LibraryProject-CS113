package libraryproject;

import java.util.Locale;
import java.util.Scanner;

public class BookTest {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        BookManager manager = new BookManager();
        Member member = new Member();
        BorrowReturnManager borrowReturn = new BorrowReturnManager(manager);
        
        BorrowReturnManager borrowReturn2 = new BorrowReturnManager(manager, member);
        // Adding Books
        Book b1 = new Book(101, "Atomic Habits", "James Clear", true);
        Book b2 = new Book(102, "The Alchemist", "Paulo Coelho", true);
        Book b3 = new Book(103, "Rich Dad Poor Dad", "Robert Kiyosaki", false);
        Book b4 = new Book(104, "It Ends with Us", "Colleen Hoover", true);
        Book b5 = new Book(105, "Harry Potter", "J.K. Rowling", false);
        Book b6 = new Book(106, "The Psychology of Money", "Morgan Housel", true);

        manager.addBook(b1);
        manager.addBook(b2);
        manager.addBook(b3);
        manager.addBook(b4);
        manager.addBook(b5);
        manager.addBook(b6);

        // Display All Books
        System.out.println("===== Library Books =====");
        manager.displayBooks();

        // Search By Title
        System.out.println("\n===== Search Result =====");

        Book result = manager.searchByTitle("Atomic Habits");

        if (result != null) {
            System.out.println(result);
        } else {
            System.out.println("Book not found.");
        }

        // Search By ID
        System.out.println("\n===== Search By ID =====");

        Book result2 = manager.searchById(103);

        if (result2 != null) {
            System.out.println(result2);
        } else {
            System.out.println("Book not found.");
        }
//---------------------------------------------------------------------------------------------------------------------------------------------------------

        while (true) { // Loop until the user exits
            // Display the main menu options
            System.out.println("\n=========Library System=========");
            System.out.println("1. Disblay Books");
            System.out.println("2. Borrow&Return");
            System.out.println("3. Exit");
            System.out.println("Enter your choose: ");
            if (!input.hasNextInt()) { // check if the user input is valid
                System.out.println("Invalid input");
                input.next();
                continue;
            }

            int choose = input.nextInt();
            switch (choose) { // Perform an action based om the user choice
                case 1: // Display all avaailable books
                    manager.displayBooks();
                    break;

                case 2: // Display the borrow and return options
                    System.out.println("1. Borrow a book ");
                    System.out.println("2. Return a book ");
                    System.out.println("Enter your choose: ");
                    if (!input.hasNextInt()) {

                        System.out.println("Invalid input");
                        input.next();
                        break;
                    }
                    int operation = input.nextInt();
                    if (operation != 1 && operation != 2) { // check if the selected operation is valid
                        System.out.println("Invalid choose ");
                        break;
                    }
                    System.out.print("Enter Book ID: "); // Ask the uesr to enter the book ID
                    if (!input.hasNextInt()) {// check if the user input is valid
                        System.out.println("Invalid input");
                        input.next();
                          break;
                    }
                    int id = input.nextInt();
                    
                    if (operation == 1) { // Borrow or return a book based on the selected operation
                        borrowReturn.BorrowBooks(id);
                    } else {
                        borrowReturn.ReturnBooks(id);
                    }

                    break;
                case 3: // Exit the library system
                    System.out.println("Thank you for using our library!  ");
                    input.close();
                    return;
                default: // Handle invalid menu choices
                    System.out.println("Invalid choose ");

            }
        }

    }
}
