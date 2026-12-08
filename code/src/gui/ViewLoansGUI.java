package gui;

import controller.LibraryController;

import javax.swing.*;

public class ViewLoansGUI extends JDialog {
    private final LibraryController libraryController;

    public ViewLoansGUI(JFrame parent, LibraryController libraryController) {
        super(parent);
        this.libraryController = libraryController;
    }
}
