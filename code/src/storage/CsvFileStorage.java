package storage;

import model.Book;
import model.Loan;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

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


    @Override
    public List<Loan> loadLoans() {
        return List.of();
    }

    @Override
    public List<Book> loadBooks() {
        return List.of();
    }

    @Override
    public void saveLoans(List<Loan> loans) {

    }

    @Override
    public void saveBooks(List<Book> books) {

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
