package libraryproject;
// Manager book borrowing and returning

public class BorrowReturnManager {

    private BookManager manager;
    private Member member;

    public BorrowReturnManager(BookManager manager) { // Initialize the book manager
        this.manager = manager;
         this.member = new Member(1001, "Student Member", "Student@library.edu", 3);
    }

    public BorrowReturnManager(BookManager manager, Member member) { // Initialize the book manager
        this.manager = manager;
        this.member = member;
    }

    public Member getCurrentMember() {
        return member;
    }

    public boolean BorrowBooks(int id) { // Borrow a book if it is availble

        Book book = manager.searchById(id);
        if (book == null) {
            System.out.println("Book not found ");

        } else if (!book.isAvailable()) {
            System.out.println("Book is already borrow ");

        } else if (!member.canBorrowMore()) { // check the member borrowing limit
            System.out.println("Borrowing limit reached");

        } else {
            book.setAvailable(false);// Mark the book as borrowed
            member.addBorrowedBook(book); // Add the book to the member borrowed list
            System.out.println("Book borrow successfully ");
            return true;

        }
        return false; //Borroeing falied

    }

    //-----------------------------------------------------------------------------------
    public boolean ReturnBooks(int id) { // Return a borrowed book
        Book book = manager.searchById(id);
        if (book == null) {
            System.out.println("Book not found ");

        } else if (book.isAvailable()) {
            System.out.println("Book is already available ");

        } else if (!member.getBorrowedBookIds().contains(id)) {
            System.out.println("Book not borrowed by this member");

        } else {
            book.setAvailable(true); // Mark the book as available
            member.removeBorrowedBook(id); // remove the book from the member borrowed list
            System.out.println("Book returned successfully ");
            return true;
        }
        return false;
    }

}
