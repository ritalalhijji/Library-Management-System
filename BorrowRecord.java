// Stores the borrowing details between a member and a book.
public class BorrowRecord {
    private int recordID;
    private Member member;
    private Book book;
    private int bookNumber;
    private String borrowDate;
    private String returnDate;

    public BorrowRecord(int recordID, Member member, Book book, String borrowDate) {
        this.recordID = recordID;
        this.member = member;
        this.book = book;
        this.bookNumber = book.getBookNumber();
        this.borrowDate = borrowDate;
        this.returnDate = null;
    }

    public int getRecordID() {
        return recordID;
    }

    public Member getMember() {
        return member;
    }

    public BorrowRecord(int recordID, Member member, int bookNumber, String borrowDate) {
        this.recordID = recordID;
        this.member = member;
        this.bookNumber = bookNumber;
        this.borrowDate = borrowDate;
        this.book = null;
        this.returnDate = null;
    }

    public int getBookNumber() {
        return bookNumber;
    }

    public Book getBook() {
        return book;
    }

    public String getBorrowDate() {
        return borrowDate;
    }

    public String getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(String returnDate) {
        this.returnDate = returnDate;
    }

    public boolean isReturned() {
        return returnDate != null;
    }

    public String toFileString() {
        String savedReturnDate = returnDate == null ? "Not Returned" : returnDate;
        return recordID + "," + member.getID() + "," + bookNumber + "," + borrowDate + "," + savedReturnDate;
    }

    public String toString() {
        return "Record ID: " + recordID +
                " | Member ID: " + member.getID() +
                " | Book Number: " + bookNumber +
                " | Borrow Date: " + borrowDate +
                " | Status: " + (isReturned() ? "Returned" : "Borrowed");
    }
}
