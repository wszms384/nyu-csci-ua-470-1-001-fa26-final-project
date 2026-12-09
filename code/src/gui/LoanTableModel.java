package gui;

import model.Loan;

import javax.swing.table.AbstractTableModel;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Table model for Loan table
 */
public class LoanTableModel extends AbstractTableModel {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("uuuu-MM-dd");
    private static final String[] COLUMNS = {"ISBN", "Borrower", "Borrow Date", "Due Date", "Return Date"};

    private final List<Loan> data;

    public LoanTableModel(List<Loan> data) {
        this.data = data;
    }

    public Loan getRecord(int row) {
        return data.get(row);
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return COLUMNS.length;
    }

    @Override
    public String getColumnName(int col) {
        return COLUMNS[col];
    }

    @Override
    public Object getValueAt(int row, int col) {
        Loan r = data.get(row);
        switch (col) {
            case 0:
                return r.getISBN();
            case 1:
                return r.getMember();
            case 2:
                return r.getBorrowDate().format(FMT);
            case 3:
                return r.getDueDate().format(FMT);
            case 4:
                return r.getReturnDate() == null ? "" : r.getReturnDate().format(FMT);
            default:
                return null;
        }
    }
}