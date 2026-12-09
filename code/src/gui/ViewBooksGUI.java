package gui;

import controller.LibraryController;
import controller.LibraryException;
import model.Book;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;


public class ViewBooksGUI extends JDialog {
    private final LibraryController libraryController;

    private final JTextField newBookTitle = new JTextField();
    private final JTextField newBookAuthor = new JTextField();
    private final JTextField newCopyAmount = new JTextField();

    private final JButton modifyBookButton = new JButton("Modify Book");
    private final JButton deleteBookButton = new JButton("Delete Book");
    private final JButton resetButton = new JButton("Reset");
    private final JButton cancelButton = new JButton("Cancel");

    private JTable bookTable;
    private DefaultTableModel bookTableModel;
    private final JFrame parent;


    public ViewBooksGUI(JFrame parent, LibraryController libraryController) {
        super(parent, "Book Management", true);
        this.parent = parent;
        this.libraryController = libraryController;

        initUI();
        bindEvents();
    }

    private void initUI() {
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1.0;
        gbc.gridy = 0;

        gbc.gridx = 0;
        gbc.weightx = 1.0;
        gbc.insets = new Insets(10, 10, 10, 5);
        add(createLeftPanel(), gbc);

        gbc.gridx = 1;
        gbc.weightx = 4.0;
        gbc.insets = new Insets(10, 5, 10, 10);
        add(createRightPanel(), gbc);

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(820, 480);
        setLocationRelativeTo(parent);
    }

    private JPanel createLeftPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Book Information (click table row to autofill)"));

        addLabeledRow(panel, 0, "New Book Title:", newBookTitle);
        addLabeledRow(panel, 1, "New Book Author:", newBookAuthor);
        addLabeledRow(panel, 2, "New Copy Amount", newCopyAmount);

        JPanel btnRow1 = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btnRow1.add(modifyBookButton);
        btnRow1.add(deleteBookButton);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(15, 5, 5, 5);
        panel.add(btnRow1, gbc);

        JPanel btnRow2 = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btnRow2.add(resetButton);
        btnRow2.add(cancelButton);

        gbc.gridy = 4;
        gbc.insets = new Insets(5, 5, 5, 5);
        panel.add(btnRow2, gbc);

        gbc.gridy = 5;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.VERTICAL;
        panel.add(Box.createVerticalGlue(), gbc);

        return panel;
    }

    private void addLabeledRow(JPanel panel, int row, String text, JTextField field) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy = row;
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        panel.add(new JLabel(text), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(field, gbc);
    }

    private JScrollPane createRightPanel() {
        bookTable = new JTable();
        bookTable.setRowHeight(26);
        bookTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        bookTable.setFillsViewportHeight(true);
        bookTable.getTableHeader().setReorderingAllowed(false);

        updateBookTable();

        bookTable.getColumnModel().getColumn(0).setPreferredWidth(160);
        bookTable.getColumnModel().getColumn(1).setPreferredWidth(120);
        bookTable.getColumnModel().getColumn(2).setPreferredWidth(140);
        bookTable.getColumnModel().getColumn(3).setPreferredWidth(70);

        return new JScrollPane(bookTable);
    }

    private void updateBookTable() {
        String[] columns = {"ISBN", "Title", "Author", "Amount"};
        List<Book> bookList = libraryController.getBookList();

        String[][] bookArray = new String[bookList.size()][columns.length];
        for (int i = 0; i < bookList.size(); i++) {
            Book book = bookList.get(i);
            bookArray[i][0] = book.getISBN();
            bookArray[i][1] = book.getTitle();
            bookArray[i][2] = book.getAuthor();
            bookArray[i][3] = String.valueOf(book.getAmount());
        }

        bookTableModel = new DefaultTableModel(bookArray, columns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        bookTable.setModel(bookTableModel);
    }

    private void bindEvents() {
        bookTable.getSelectionModel().addListSelectionListener(e -> {
            if (e.getValueIsAdjusting()) return;
            int row = bookTable.getSelectedRow();
            if (row >= 0) {
                newBookTitle.setText(String.valueOf(bookTableModel.getValueAt(row, 1)));
                newBookAuthor.setText(String.valueOf(bookTableModel.getValueAt(row, 2)));
                newCopyAmount.setText(String.valueOf(bookTableModel.getValueAt(row, 3)));
            }
        });


        cancelButton.addActionListener(this::onCancelClicked);
        resetButton.addActionListener(this::onResetClicked);
        modifyBookButton.addActionListener(this::onModifyClicked);
        deleteBookButton.addActionListener(this::onDeleteClicked);
    }

    public void onCancelClicked(ActionEvent e) {
        dispose();
    }

    public void onResetClicked(ActionEvent e) {
        newBookTitle.setText("");
        newBookAuthor.setText("");
        newCopyAmount.setText("");
    }

    public void onModifyClicked(ActionEvent e) {
        // get selected book
        int row = bookTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "No book selected", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // can't modify loaned book
        String isbn = String.valueOf(bookTableModel.getValueAt(row, 0));
        if (libraryController.isLoaned(isbn)) {
            JOptionPane.showMessageDialog(this, "Can't modify loaned book", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // nothing to modify
        String bookTitle = newBookTitle.getText().strip();
        String bookAuthor = newBookAuthor.getText().strip();
        String bookAmount = newCopyAmount.getText().strip();
        if (bookTitle.isEmpty() && bookAuthor.isEmpty() && bookAmount.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nothing to modify", "Warning",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        // same as original
        if (bookTitle.equals(bookTableModel.getValueAt(row, 1)) &&
                bookAuthor.equals(bookTableModel.getValueAt(row, 2)) &&
                bookAmount.equals(bookTableModel.getValueAt(row, 3))) {
            JOptionPane.showMessageDialog(this, "No need to modify", "Warning",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        // parse amount
        int newAmount = 0;
        try {
            newAmount = Integer.parseInt(bookAmount, 10);
            if (newAmount < 1) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid amount", "Warning",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        // confirm modification
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure to modify this book?", "Confirm Modification", JOptionPane.OK_CANCEL_OPTION);
        if (confirm != JOptionPane.OK_OPTION) {
            return;
        }

        // try to modify book
        try {
            libraryController.updateBook(isbn, bookTitle, bookAuthor, newAmount);
        } catch (LibraryException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // success, update book table
        updateBookTable();
        JOptionPane.showMessageDialog(this, "Book modified successfully", "Success",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public void onDeleteClicked(ActionEvent e) {
        // get selected book
        int row = bookTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "No book selected", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // can't delete loaned book
        String isbn = String.valueOf(bookTableModel.getValueAt(row, 0));
        if (libraryController.isLoaned(isbn)) {
            JOptionPane.showMessageDialog(this, "Can't delete loaned book", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // confirm for deletion
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure to delete this book?", "Confirm Deletion", JOptionPane.OK_CANCEL_OPTION);
        if (confirm != JOptionPane.OK_OPTION) {
            return;
        }

        // try to delete book
        try {
            libraryController.removeBook(isbn);
        } catch (LibraryException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // success, update book table
        updateBookTable();
        JOptionPane.showMessageDialog(this, "Book deleted successfully", "Success",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
