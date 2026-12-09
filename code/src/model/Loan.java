package model;


import java.time.LocalDate;

/**
 * Book Loan Record
 */
public class Loan {
    // ISBN
    private final String isbn;
    // borrow member
    private final String member;
    // borrow date
    private final LocalDate borrowDate;
    // due date
    private final LocalDate dueDate;
    // return date
    private LocalDate returnDate;

    /**
     * Construct a loan record
     *
     * @param isbn       the book ISBN
     * @param member     the borrower
     * @param borrowDate the borrow date
     * @param dueDate    the due date
     */
    public Loan(String isbn, String member, LocalDate borrowDate, LocalDate dueDate) {
        this(isbn, member, borrowDate, dueDate, null);
    }

    /**
     * Construct a loan record
     *
     * @param isbn       the book ISBN
     * @param member     the borrower
     * @param borrowDate the borrow date
     * @param dueDate    the due date
     * @param returnDate the return date
     */
    public Loan(String isbn, String member, LocalDate borrowDate, LocalDate dueDate, LocalDate returnDate) {
        this.isbn = isbn.toUpperCase();
        this.member = member;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
    }

    public String getISBN() {
        return isbn;
    }

    public String getMember() {
        return member;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public boolean isReturned() {
        return returnDate != null;
    }

    /**
     * Check overdue or not
     *
     * @return true/false
     */
    public boolean isOverdue() {
        return returnDate.isAfter(dueDate);
    }

    /**
     * Mark loan as returned
     *
     * @param returnDate the return date
     */
    public void markReturned(LocalDate returnDate) {
        this.returnDate = returnDate;
    }
}
