package gui;

import controller.LibraryController;

import javax.swing.*;

public class SearchBookGUI extends JDialog {
    private final LibraryController libraryController;

    public SearchBookGUI(JFrame parent, LibraryController libraryController) {
        super(parent);
        this.libraryController = libraryController;
    }
}
