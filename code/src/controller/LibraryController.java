package controller;

import model.Book;
import model.Loan;
import storage.Storage;

import java.time.LocalDate;
import java.util.*;

/**
 * Library Controller
 */
public class LibraryController {
    // Storage instance
    private final Storage storage;
    // Book map
    private final Map<String, Book> bookMap = new HashMap<>();
    // Loan records
    private final List<Loan> loanList = new ArrayList<>();
    // Loan history
    private final List<Loan> loanHistory = new ArrayList<>();

    /**
     * Construct controller
     *
     * @param storage storage
     */
    public LibraryController(Storage storage) {
        this.storage = storage;

        for (Book book : storage.loadBooks()) {
            bookMap.put(book.getISBN(), book);
        }

        // split loans to records and history
        for (Loan loan : storage.loadLoans()) {
            if (loan.isReturned()) {
                loanHistory.add(loan);
            } else {
                loanList.add(loan);
            }
        }
    }

    /**
     * Check book is loaned or not
     *
     * @param isbn the ISBN of book
     * @return loaned or not
     */
    public boolean isLoaned(String isbn) {
        for (Loan loan : loanList) {
            // found loan record
            if (loan.getISBN().equals(isbn)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Add book
     *
     * @param book the book to add
     * @throws LibraryException error happens
     */
    public void addBook(Book book) throws LibraryException {
        // duplicate book
        if (bookMap.containsKey(book.getISBN())) {
            throw new LibraryException("Book with ISBN " + book.getISBN() + " is already exists");
        }

        bookMap.put(book.getISBN(), book);
        // save book list
        saveBookList();
    }

    /**
     * Update book
     *
     * @param isbn   the ISBN of book
     * @param title  the new title
     * @param author the new author
     * @param amount the available amount
     * @throws LibraryException error happens
     */
    public void updateBook(String isbn, String title, String author, int amount) throws LibraryException {
        isbn = isbn.toUpperCase();
        // no such book
        if (!bookMap.containsKey(isbn)) {
            throw new LibraryException("Book with ISBN " + isbn + " does not exist");
        }

        Book book = bookMap.get(isbn);
        // update title
        if (title != null && !title.isEmpty()) {
            book.setTitle(title);
        }

        // update author
        if (author != null && !author.isEmpty()) {
            book.setAuthor(author);
        }

        // update amount
        if (amount > 0) {
            book.setAmount(amount);
        }

        // save book list
        saveBookList();
    }

    /**
     * Remove book from library
     *
     * @param isbn the book ISBN
     * @throws LibraryException error happens
     */
    public void removeBook(String isbn) throws LibraryException {
        isbn = isbn.toUpperCase();
        // no such book
        if (!bookMap.containsKey(isbn)) {
            throw new LibraryException("Book with ISBN " + isbn + " does not exist");
        }

        // remove book
        bookMap.remove(isbn);
        // save book list
        saveBookList();
    }

    /**
     * Get all books
     *
     * @return book list
     */
    public List<Book> getBookList() {
        return new ArrayList<>(bookMap.values());
    }

    /**
     * Search book by condition
     *
     * @param isbn   the ISBN (can be partial)
     * @param title  the title (can be partial)
     * @param author the author (can be partial)
     * @return book list
     */
    public List<Book> searchBook(String isbn, String title, String author) {
        List<Book> bookList = new ArrayList<>();

        isbn = isbn.toUpperCase();
        title = title.toUpperCase();
        author = author.toUpperCase();

        for (Book book : bookMap.values()) {
            // Find a book match condition
            if ((!isbn.isEmpty() && book.getISBN().contains(isbn)) ||
                    (!title.isEmpty() && book.getTitle().toUpperCase().contains(title)) ||
                    (!author.isEmpty() && book.getAuthor().toUpperCase().contains(author))) {
                bookList.add(book);
            }
        }

        return bookList;
    }

    /**
     * Return book to library
     *
     * @param isbn       the ISBN
     * @param returnDate return date
     * @throws LibraryException error happens
     */
    public void returnBook(String isbn, LocalDate returnDate) throws LibraryException {
        isbn = isbn.toUpperCase();
        // no such book
        if (!bookMap.containsKey(isbn)) {
            throw new LibraryException("Book with ISBN " + isbn + " does not exist");
        }

        int index = -1;
        for (int i = 0; i < loanList.size(); i++) {
            // find loan record
            if (loanList.get(i).getISBN().equals(isbn)) {
                index = i;
                break;
            }
        }

        // no loaned
        if (index < 0) {
            throw new LibraryException("Book with ISBN " + isbn + " is not loaned");
        }

        // remove loan from loan records
        Loan loan = loanList.remove(index);
        // get book
        Book book = bookMap.get(isbn);

        // return book
        book.returnBook();
        // mark as returned
        loan.markReturned(returnDate);
        // record to history
        loanHistory.add(loan);

        // save books and loans
        saveBookList();
        saveLoanList();
    }

    /**
     * Loan a book
     *
     * @param isbn       the ISBN
     * @param member     borrower name
     * @param borrowDate borrow date
     * @param dueDate    due date
     * @throws LibraryException error happens
     */
    public void loanBook(String isbn, String member, LocalDate borrowDate, LocalDate dueDate) throws LibraryException {
        isbn = isbn.toUpperCase();
        // no such book
        if (!bookMap.containsKey(isbn)) {
            throw new LibraryException("Book with ISBN " + isbn + " does not exist");

        }

        Book book = bookMap.get(isbn);
        // book is not available
        if (!book.isAvailable()) {
            throw new LibraryException("Book with ISBN " + isbn + " is not available");
        }

        // invalid due date
        if (dueDate.isBefore(borrowDate)) {
            throw new LibraryException("Invalid due date");
        }

        // borrow book
        book.borrowBook();
        // record a loan
        Loan loan = new Loan(isbn, member, borrowDate, dueDate);
        loanList.add(loan);

        // save books and loans
        saveBookList();
        saveLoanList();
    }

    /**
     * Get loan list
     *
     * @return loan list (records and history)
     */
    public List<Loan> getLoanList() {
        List<Loan> loanRecords = new ArrayList<>(loanList);
        loanRecords.addAll(loanHistory);
        return loanRecords;
    }

    // save books to storage
    private void saveBookList() {
        storage.saveBooks(getBookList());
    }

    // save loans to storage
    private void saveLoanList() {
        storage.saveLoans(getLoanList());
    }
}
