package model;

import java.util.Date;
import java.util.Locale;

/**
 * Book Loan Record
 */
public class Loan {
    // ISBN
    private final String isbn;
    // borrow member
    private final String member;
    // borrow date
    private final Date borrowDate;
    // due date
    private final Date dueDate;
    // return date
    private Date returnDate;

    /**
     * Construct a loan record
     *
     * @param isbn       the book ISBN
     * @param member     the borrower
     * @param borrowDate the borrow date
     * @param dueDate    the due date
     */
    public Loan(String isbn, String member, Date borrowDate, Date dueDate) {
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
    public Loan(String isbn, String member, Date borrowDate, Date dueDate, Date returnDate) {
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

    public Date getBorrowDate() {
        return borrowDate;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public Date getReturnDate() {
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
        return returnDate.getTime() > dueDate.getTime();
    }

    /**
     * Mark loan as returned
     *
     * @param returnDate the return date
     */
    public void markReturned(Date returnDate) {
        this.returnDate = returnDate;
    }
}
