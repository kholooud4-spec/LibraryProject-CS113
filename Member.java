
package libraryproject;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Member extends Person implements Borrowable {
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
        if (book != null && canBorrowMore() && !borrowedBookIds.contains(book.getBookId())) {
            borrowedBookIds.add( book.getBookId());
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
                         " | Email: " + getEmail() +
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
