package gui;

import controller.LibraryController;

import javax.swing.*;

public class AddBookGUI extends JDialog {
    private final LibraryController libraryController;

    public AddBookGUI(JFrame parent, LibraryController libraryController) {
        super(parent);
        this.libraryController = libraryController;
    }
}
