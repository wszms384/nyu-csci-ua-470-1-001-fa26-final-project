package gui;

import controller.LibraryController;
import controller.LibraryException;
import model.Book;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class AddBookGUI extends JDialog {
    private final LibraryController libraryController;

    private final JTextField bookISBNField = new JTextField(16);
    private final JTextField bookTitleField = new JTextField(16);
    private final JTextField bookAuthorField = new JTextField(16);
    private final JTextField copyAmountField = new JTextField(16);
    private final JButton addButton = new JButton("Add Book");
    private final JButton cancelButton = new JButton("Cancel");

    public AddBookGUI(JFrame parent, LibraryController libraryController) {
        super(parent, "Add Book To Library");
        this.libraryController = libraryController;
        initUI();
        bindEvents();
    }

    private void initUI() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(25, 60, 25, 60));
        formPanel.setPreferredSize(new Dimension(400, 200));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;

        // first row: ISBN
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Book ISBN:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        formPanel.add(bookISBNField, gbc);

        // second row: title
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        formPanel.add(new JLabel("Book Title:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        formPanel.add(bookTitleField, gbc);

        // third row: author
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        formPanel.add(new JLabel("Book Author:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        formPanel.add(bookAuthorField, gbc);

        // fourth row: copy amount
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        formPanel.add(new JLabel("Copy Amount:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        formPanel.add(copyAmountField, gbc);

        // buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 25));
        buttonPanel.add(addButton);
        buttonPanel.add(cancelButton);

        // pack panel
        setLayout(new BorderLayout());
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        getRootPane().setDefaultButton(addButton);

        // pack login window
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
    }

    private void bindEvents() {
        addButton.addActionListener(this::onAddClicked);
        cancelButton.addActionListener(this::onCancelClicked);
    }

    public void onAddClicked(ActionEvent e) {
        String isbn = bookISBNField.getText().strip();
        String title = bookTitleField.getText().strip();
        String author = bookAuthorField.getText().strip();
        String copyAmountStr = copyAmountField.getText().strip();

        // check fields
        if (isbn.isEmpty() || title.isEmpty() || author.isEmpty() || copyAmountStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all the fields!", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // parse copy amount
        int copyAmount;
        try {
            copyAmount = Integer.parseInt(copyAmountStr, 10);
            // invalid amount number
            if (copyAmount < 1) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please input a valid copy amount!", "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // create a book
        Book book = new Book(isbn, title, author, copyAmount);
        try {
            // add book to library
            libraryController.addBook(book);
        } catch (LibraryException ex) {
            // add book failed
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // add book success
        JOptionPane.showMessageDialog(this, "Add book succeed!", "Info",
                JOptionPane.INFORMATION_MESSAGE);

        // clear inputs
        bookISBNField.setText("");
        bookTitleField.setText("");
        bookAuthorField.setText("");
        copyAmountField.setText("");
    }

    public void onCancelClicked(ActionEvent e) {
        dispose();
    }
}
