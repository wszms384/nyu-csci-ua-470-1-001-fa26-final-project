package gui;

import controller.LibraryController;
import controller.LibraryException;
import model.Book;

import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import com.github.lgooddatepicker.components.DatePicker;

public class SearchBookGUI extends JDialog {
    private final LibraryController libraryController;

    private final JTextField bookISBN = new JTextField();
    private final JTextField bookTitle = new JTextField();
    private final JTextField bookAuthor = new JTextField();
    private final JTextField memberName = new JTextField();
    private final DatePicker dueDate = new DatePicker();
    private final JTextField borrowBookISBN = new JTextField();
    private final JTextField returnBookISBN = new JTextField();


    private final JButton searchBookButton = new JButton("Search Book");
    private final JButton loanBookButton = new JButton("Borrow Book");
    private final JButton resetButton = new JButton("Reset");
    private final JButton returnBookButton = new JButton("Return Book");

    private JTable bookTable;
    private DefaultTableModel bookTableModel;
    private final JFrame parent;

    public SearchBookGUI(JFrame parent, LibraryController libraryController) {
        super(parent, "Book Search And Loan", true);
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
        setSize(820, 510);
        setLocationRelativeTo(parent);
    }

    private JPanel createLeftPanel() {
        JPanel panel = new JPanel(new GridBagLayout());

        // Search panel
        JPanel searchPanel = new JPanel(new GridBagLayout());
        searchPanel.setBorder(BorderFactory.createTitledBorder("Search Book (support partial search)"));
        addLabeledRow(searchPanel, 0, "Book ISBN:", bookISBN);
        addLabeledRow(searchPanel, 1, "Book Title:", bookTitle);
        addLabeledRow(searchPanel, 2, "Book Author:", bookAuthor);

        JPanel btnRow1 = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btnRow1.add(searchBookButton);
        btnRow1.add(resetButton);

        GridBagConstraints searchBtnGbc = new GridBagConstraints();
        searchBtnGbc.gridx = 0;
        searchBtnGbc.gridy = 3;
        searchBtnGbc.gridwidth = 2;
        searchBtnGbc.weightx = 1.0;
        searchBtnGbc.fill = GridBagConstraints.NONE;
        searchBtnGbc.anchor = GridBagConstraints.CENTER;
        searchBtnGbc.insets = new Insets(15, 5, 5, 5);
        searchPanel.add(btnRow1, searchBtnGbc);

        // Borrow panel
        JPanel borrowPanel = new JPanel(new GridBagLayout());
        borrowPanel.setBorder(BorderFactory.createTitledBorder("Borrow Book (click table row to autofill ISBN)"));
        addLabeledRow(borrowPanel, 0, "Book ISBN:", borrowBookISBN);
        addLabeledRow(borrowPanel, 1, "Member Name:", memberName);
        addLabeledRow(borrowPanel, 2, "Due Date:", dueDate);

        JPanel btnRow2 = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btnRow2.add(loanBookButton);

        GridBagConstraints borrowBtnGbc = new GridBagConstraints();
        borrowBtnGbc.gridx = 0;
        borrowBtnGbc.gridy = 3;
        borrowBtnGbc.gridwidth = 2;
        borrowBtnGbc.weightx = 1.0;
        borrowBtnGbc.fill = GridBagConstraints.NONE;
        borrowBtnGbc.anchor = GridBagConstraints.CENTER;
        borrowBtnGbc.insets = new Insets(15, 5, 5, 5);
        borrowPanel.add(btnRow2, borrowBtnGbc);

        // Return Panel
        JPanel returnPanel = new JPanel(new GridBagLayout());
        returnPanel.setBorder(BorderFactory.createTitledBorder("Return Book (click table row to autofill ISBN)"));

        addLabeledRow(returnPanel, 0, "Book ISBN:", returnBookISBN);

        JPanel btnRow3 = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        btnRow3.add(returnBookButton);

        GridBagConstraints returnBtnGbc = new GridBagConstraints();
        returnBtnGbc.gridx = 0;
        returnBtnGbc.gridy = 1;
        returnBtnGbc.gridwidth = 2;
        returnBtnGbc.weightx = 1.0;
        returnBtnGbc.fill = GridBagConstraints.NONE;
        returnBtnGbc.anchor = GridBagConstraints.CENTER;
        returnBtnGbc.insets = new Insets(15, 5, 5, 5);
        returnPanel.add(btnRow3, returnBtnGbc);

        // pack panels
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.NORTH;
        gbc.insets = new Insets(6, 6, 6, 6);

        gbc.gridy = 0;
        panel.add(searchPanel, gbc);

        gbc.gridy = 1;
        panel.add(borrowPanel, gbc);

        gbc.gridy = 2;
        panel.add(returnPanel, gbc);

        gbc.gridy = 3;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.VERTICAL;
        panel.add(Box.createVerticalGlue(), gbc);

        return panel;
    }

    private void addLabeledRow(JPanel panel, int row, String text, JComponent comp) {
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
        panel.add(comp, gbc);
    }

    private JScrollPane createRightPanel() {
        bookTable = new JTable();
        bookTable.setRowHeight(26);
        bookTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        bookTable.setFillsViewportHeight(true);
        bookTable.getTableHeader().setReorderingAllowed(false);

        updateBookTable(null);

        bookTable.getColumnModel().getColumn(0).setPreferredWidth(160);
        bookTable.getColumnModel().getColumn(1).setPreferredWidth(120);
        bookTable.getColumnModel().getColumn(2).setPreferredWidth(140);
        bookTable.getColumnModel().getColumn(3).setPreferredWidth(70);

        return new JScrollPane(bookTable);
    }

    private void updateBookTable(List<Book> bookList) {
        String[] columns = {"ISBN", "Title", "Author", "Amount"};

        String[][] bookArray;
        if (bookList != null) {
            bookArray = new String[bookList.size()][columns.length];
            for (int i = 0; i < bookList.size(); i++) {
                Book book = bookList.get(i);
                bookArray[i][0] = book.getISBN();
                bookArray[i][1] = book.getTitle();
                bookArray[i][2] = book.getAuthor();
                bookArray[i][3] = String.valueOf(book.getAmount());
            }
        } else {
            bookArray = new String[0][columns.length];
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
                borrowBookISBN.setText(String.valueOf(bookTableModel.getValueAt(row, 0)));
                returnBookISBN.setText(String.valueOf(bookTableModel.getValueAt(row, 0)));
            }
        });

        searchBookButton.addActionListener(this::onSearchClicked);
        resetButton.addActionListener(this::onResetClicked);
        loanBookButton.addActionListener(this::onLoanClicked);
        returnBookButton.addActionListener(this::onReturnClicked);
    }

    public void onSearchClicked(ActionEvent e) {
        String isbn = bookISBN.getText().strip();
        String title = bookTitle.getText().strip();
        String author = bookAuthor.getText().strip();

        if (isbn.isEmpty() && title.isEmpty() && author.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No condition for searching", "Warning",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        List<Book> bookList = libraryController.searchBook(isbn, title, author);
        updateBookTable(bookList);
        JOptionPane.showMessageDialog(this, "Searching Done", "Success",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public void onResetClicked(ActionEvent e) {
        bookISBN.setText("");
        bookTitle.setText("");
        bookAuthor.setText("");
    }

    public void onLoanClicked(ActionEvent e) {
        // get selected book
        String isbn = borrowBookISBN.getText().strip();
        String member = memberName.getText().strip();
        LocalDate due = dueDate.getDate();

        // lack borrow information
        if (isbn.isEmpty() || member.isEmpty() || due == null) {
            JOptionPane.showMessageDialog(this, "Please fill borrow information",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        LocalDate borrowDate = LocalDate.now();
        // borrow book
        try {
            libraryController.loanBook(isbn, member, borrowDate, due);
        } catch (LibraryException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // borrow success, update table
        List<Book> bookList = libraryController.searchBook(isbn, "", "");
        updateBookTable(bookList);
        JOptionPane.showMessageDialog(this, "Borrow book success", "Success",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public void onReturnClicked(ActionEvent e) {
        // get selected book
        String isbn = returnBookISBN.getText().strip();

        // lack borrow information
        if (isbn.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill book ISBN",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        LocalDate returnDate = LocalDate.now();
        // return book
        try {
            libraryController.returnBook(isbn, returnDate);
        } catch (LibraryException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // borrow success, update table
        List<Book> bookList = libraryController.searchBook(isbn, "", "");
        updateBookTable(bookList);
        JOptionPane.showMessageDialog(this, "Return book success", "Success",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
