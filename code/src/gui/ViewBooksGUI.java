package gui;

import controller.LibraryController;

import javax.swing.*;

public class ViewBooksGUI extends JDialog {
    private final LibraryController libraryController;

    public ViewBooksGUI(JFrame parent, LibraryController libraryController) {
        super(parent);
        this.libraryController = libraryController;
    }
}
