package gui;

import controller.LibraryController;
import storage.CsvFileStorage;
import storage.Storage;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class MainGUI extends JFrame {
    // book list CSV file
    private static final String BOOK_LIST_FILE = "booklist.csv";
    // loan list CSV file
    private static final String LOAN_LIST_FILE = "loanlist.csv";

    // storage
    private final Storage storage = new CsvFileStorage(BOOK_LIST_FILE, LOAN_LIST_FILE);
    // library controller
    private final LibraryController libraryController = new LibraryController(storage);

    // window cache
    private final Map<String, JDialog> windows = new HashMap<>();
    // GUI components
    private final JButton addBookButton = new JButton("Add Book");
    private final JButton viewBooksButton = new JButton("View Books");
    private final JButton searchBookButton = new JButton("Search Book");
    private final JButton viewLoansButton = new JButton("View Loans");

    public MainGUI() {
        super("Simple Library Desk System");
        initUI();
        bindEvents();
    }

    private void initUI() {
        // pack buttons
        JPanel buttonPanel = new JPanel(new GridLayout(4, 1, 12, 12));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(25, 60, 25, 60));
        buttonPanel.setPreferredSize(new Dimension(400, 300));

        buttonPanel.add(addBookButton);
        buttonPanel.add(viewBooksButton);
        buttonPanel.add(searchBookButton);
        buttonPanel.add(viewLoansButton);

        // pack panel
        setLayout(new BorderLayout());
        add(buttonPanel, BorderLayout.CENTER);

        // pack self
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setMaximumSize(getSize());
        setLocationRelativeTo(null);
    }

    private void bindEvents() {
        addBookButton.addActionListener(this::onAddBookClicked);
        viewBooksButton.addActionListener(this::onViewBooksClicked);
        searchBookButton.addActionListener(this::onSearchBookClicked);
        viewLoansButton.addActionListener(this::onViewLoansBookClicked);
    }

    public void onAddBookClicked(ActionEvent e) {
        showWindow("addBook", () -> new AddBookGUI(this, libraryController));
    }

    public void onViewBooksClicked(ActionEvent e) {
        showWindow("viewBooks", () -> new ViewBooksGUI(this, libraryController));
    }

    public void onSearchBookClicked(ActionEvent e) {
        showWindow("searchBook", () -> new SearchBookGUI(this, libraryController));
    }

    public void onViewLoansBookClicked(ActionEvent e) {
        showWindow("viewLoans", () -> new ViewLoansGUI(this, libraryController));
    }

    private void showWindow(String key, Supplier<JDialog> factory) {
        JDialog dialog = windows.get(key);
        // check cached dialog
        if (dialog == null || !dialog.isDisplayable()) {
            // create new
            dialog = factory.get();
            windows.put(key, dialog);
        }
        // show dialog
        dialog.setVisible(true);
        dialog.toFront();
    }
}
