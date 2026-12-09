package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * Login GUI
 */
public class LoginGUI extends JFrame {
    // username/password CSV file
    private static final String PASSWORDS_FILE = "passwords.csv";
    // passwords map
    private final Map<String, String> passwords = new HashMap<>();
    // login GUI components
    private final JTextField usernameField = new JTextField(16);
    private final JPasswordField passwordField = new JPasswordField(16);
    private final JButton loginButton = new JButton("Login");
    private final JButton cancelButton = new JButton("Cancel");

    public LoginGUI() {
        super("SLDS Login");
        loadPasswords();
        initUI();
        bindEvents();
    }

    // Read usernames/passwords
    private void loadPasswords() {
        try (BufferedReader br = new BufferedReader(new FileReader(PASSWORDS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.strip().split("\t");
                if (parts.length != 2) {
                    continue;
                }

                // record username/password
                passwords.put(parts[0].strip(), parts[1].strip());
            }
        } catch (IOException ignored) {
        }

        // set default username/password
        for (Map.Entry<String, String> entry : passwords.entrySet()) {
            usernameField.setText(entry.getKey());
            passwordField.setText(entry.getValue());
            break;
        }
    }

    private void initUI() {
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 5, 20));
        formPanel.setPreferredSize(new Dimension(300, 100));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;

        // first row: user name
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Username:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        formPanel.add(usernameField, gbc);

        // second row: password
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        gbc.weightx = 0;
        formPanel.add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        formPanel.add(passwordField, gbc);

        // buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 12));
        buttonPanel.add(loginButton);
        buttonPanel.add(cancelButton);

        // pack panel
        setLayout(new BorderLayout());
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        getRootPane().setDefaultButton(loginButton);

        // pack login window
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
    }

    private void bindEvents() {
        loginButton.addActionListener(this::onLoginClicked);
        cancelButton.addActionListener(this::onCancelClicked);
    }

    public void onLoginClicked(ActionEvent e) {
        String username = usernameField.getText().strip();
        String password = new String(passwordField.getPassword()).strip();

        // check non-empty
        if (username.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter username!", "Tips",
                    JOptionPane.WARNING_MESSAGE);
            usernameField.requestFocusInWindow();
            return;
        }

        if (password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter password!", "Tips",
                    JOptionPane.WARNING_MESSAGE);
            passwordField.requestFocusInWindow();
            return;
        }

        // check password
        boolean ok = passwords.containsKey(username) && passwords.get(username).equals(password);
        if (ok) {
            JOptionPane.showMessageDialog(this, "Login success.\nWelcome " + username + "!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            dispose();
            // open main GUI
            new MainGUI().setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Wrong username or password!",
                    "Failure", JOptionPane.ERROR_MESSAGE);
            passwordField.setText("");
            passwordField.requestFocusInWindow();
        }
    }

    public void onCancelClicked(ActionEvent e) {
        dispose();
        System.exit(0);
    }
}
