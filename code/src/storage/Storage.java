package storage;

import model.Book;
import model.Loan;

import java.util.List;

/**
 * Storage interface
 */
public interface Storage {
    /**
     * Load loans from storage
     *
     * @return loans
     */
    List<Loan> loadLoans();

    /**
     * Load book from storage
     *
     * @return books
     */
    List<Book> loadBooks();

    /**
     * Save loans to storage
     *
     * @param loans loans to save
     */
    void saveLoans(List<Loan> loans);

    /**
     * Save books to storage
     *
     * @param books books to save
     */
    void saveBooks(List<Book> books);
}
