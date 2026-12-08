package model;

/**
 * The Book
 */
public class Book {
    // Book ISBN
    private final String isbn;
    // Book Title
    private String title;
    // Book author
    private String author;
    // Book available amount
    private int amount;

    /**
     * Construct a book
     *
     * @param isbn   the ISBN
     * @param title  the title
     * @param author the author
     * @param amount the available amount
     */
    public Book(String isbn, String title, String author, int amount) {
        this.isbn = isbn.toUpperCase();
        this.title = title;
        this.author = author;
        this.amount = amount;
    }

    public String getISBN() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    /**
     * Check the book is available or not
     *
     * @return true/false
     */
    public boolean isAvailable() {
        return amount > 0;
    }

    /**
     * Borrow a copy
     *
     * @return success/failure
     */
    public boolean borrowBook() {
        if (!isAvailable()) {
            return false;
        }

        --amount;
        return true;
    }

    /**
     * Return the book
     */
    public void returnBook() {
        ++amount;
    }
}
