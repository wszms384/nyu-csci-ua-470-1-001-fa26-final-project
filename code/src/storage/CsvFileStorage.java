package storage;

import model.Book;
import model.Loan;

import java.io.*;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * The CSV file Storage
 */
public class CsvFileStorage implements Storage {
    // Date format
    private static final String DATE_FORMAT = "dd/MM/yyyy";
    // Loan field number
    private static final int LOAN_FIELD_NUMBER = 5;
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

        try (BufferedReader br = new BufferedReader(new FileReader(loanFilePath))) {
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
                bw.write(loan.toString());
                bw.newLine();
            }
        } catch (IOException ignore) {
        }
    }

    @Override
    public void saveBooks(List<Book> books) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(bookFilePath))) {
            for (Book book : books) {
                bw.write(book.toString());
                bw.newLine();
            }
        } catch (IOException ignore) {
        }
    }

    // Convert book to CSV string
    private static String bookToString(Book book) {
        return book.getISBN() +
                "," +
                book.getTitle() +
                "," +
                book.getAuthor() +
                "," +
                book.getAmount();
    }

    // Parse book from CSV String
    private static Book parseBook(String bookString) {
        String[] parts = bookString.strip().split(",");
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
        DateFormat df = new SimpleDateFormat(DATE_FORMAT);

        StringBuilder sb = new StringBuilder();
        sb.append(loan.getISBN());
        sb.append(",");
        sb.append(loan.getMember());
        sb.append(",");
        sb.append(df.format(loan.getBorrowDate()));
        sb.append(",");
        sb.append(df.format(loan.getDueDate()));
        sb.append(",");
        if (loan.isReturned()) {
            sb.append(df.format(loan.getReturnDate()));
        }

        return sb.toString();
    }

    // Parse loan from CSV string
    private static Loan parseLoan(String loanString) {
        DateFormat df = new SimpleDateFormat(DATE_FORMAT);
        String[] parts = loanString.strip().split(",");
        if (parts.length != LOAN_FIELD_NUMBER) {
            return null;
        }

        String isbn = parts[0].strip();
        String member = parts[1].strip();
        try {
            Date borrowDate = df.parse(parts[2].strip());
            Date dueDate = df.parse(parts[3].strip());
            String returnDateString = parts[4].strip();

            if (returnDateString.isEmpty()) {
                return new Loan(isbn, member, borrowDate, dueDate);
            } else {
                return new Loan(isbn, member, borrowDate, dueDate, df.parse(returnDateString));
            }
        } catch (ParseException e) {
            return null;
        }
    }
}
