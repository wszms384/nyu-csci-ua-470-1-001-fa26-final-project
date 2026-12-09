package storage;

import model.Book;
import model.Loan;

import java.io.*;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * The CSV file Storage
 */
public class CsvFileStorage implements Storage {
    // Loan field number
    private static final int LOAN_FIELD_NUMBER_PARTIAL = 4;
    private static final int LOAN_FIELD_NUMBER_FULL = 5;
    // Book field member
    private static final int BOOK_FIELD_NUMBER = 4;

    private final String bookFilePath;
    private final String loanFilePath;


    public CsvFileStorage(String bookFilePath, String loanFilePath) {
        this.bookFilePath = bookFilePath;
        this.loanFilePath = loanFilePath;
    }


    @Override
    public List<Loan> loadLoans() {
        List<Loan> loans = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(loanFilePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                Loan loan = parseLoan(line);
                if (loan != null) {
                    loans.add(loan);
                }
            }
        } catch (IOException e) {
            return loans;
        }

        return loans;
    }

    @Override
    public List<Book> loadBooks() {
        List<Book> books = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(bookFilePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                Book book = parseBook(line);
                if (book != null) {
                    books.add(book);
                }
            }
        } catch (IOException e) {
            return books;
        }

        return books;
    }

    @Override
    public void saveLoans(List<Loan> loans) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(loanFilePath))) {
            for (Loan loan : loans) {
                bw.write(loanToString(loan));
                bw.newLine();
            }
        } catch (IOException ignore) {
        }
    }

    @Override
    public void saveBooks(List<Book> books) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(bookFilePath))) {
            for (Book book : books) {
                bw.write(bookToString(book));
                bw.newLine();
            }
        } catch (IOException ignore) {
        }
    }

    // Convert book to CSV string
    private static String bookToString(Book book) {
        return book.getISBN() +
                "\t" +
                book.getTitle() +
                "\t" +
                book.getAuthor() +
                "\t" +
                book.getAmount();
    }

    // Parse book from CSV String
    private static Book parseBook(String bookString) {
        String[] parts = bookString.strip().split("\t");
        if (parts.length != BOOK_FIELD_NUMBER) {
            return null;
        }

        String isbn = parts[0].strip().toUpperCase();
        String title = parts[1].strip();
        String author = parts[2].strip();
        int amount = Integer.parseInt(parts[3].strip());
        return new Book(isbn, title, author, amount);
    }

    // Convert loan record to CSV string
    private static String loanToString(Loan loan) {
        StringBuilder sb = new StringBuilder();
        sb.append(loan.getISBN());
        sb.append(",");
        sb.append(loan.getMember());
        sb.append(",");
        sb.append(loan.getBorrowDate());
        sb.append(",");
        sb.append(loan.getDueDate());
        if (loan.isReturned()) {
            sb.append(",");
            sb.append(loan.getReturnDate());
        }

        return sb.toString();
    }

    // Parse loan from CSV string
    private static Loan parseLoan(String loanString) {
        String[] parts = loanString.strip().split(",");
        if (parts.length != LOAN_FIELD_NUMBER_PARTIAL && parts.length != LOAN_FIELD_NUMBER_FULL) {
            return null;
        }

        String isbn = parts[0].strip();
        String member = parts[1].strip();
        try {
            LocalDate borrowDate = LocalDate.parse(parts[2].strip());
            LocalDate dueDate = LocalDate.parse(parts[3].strip());

            if (parts.length == LOAN_FIELD_NUMBER_FULL) {
                String returnDateString = parts[4].strip();
                return new Loan(isbn, member, borrowDate, dueDate, LocalDate.parse(returnDateString));
            } else {
                return new Loan(isbn, member, borrowDate, dueDate);
            }
        } catch (DateTimeException e) {
            return null;
        }
    }
}
