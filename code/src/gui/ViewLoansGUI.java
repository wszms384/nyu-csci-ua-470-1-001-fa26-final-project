package gui;

import controller.LibraryController;
import model.Loan;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import java.time.LocalDate;

public class ViewLoansGUI extends JDialog {
    private static final Color COLOR_RETURNED = new Color(220, 245, 220);
    private static final Color COLOR_OVERDUE_RETURNED = new Color(255, 250, 205);
    private static final Color COLOR_OVERDUE = new Color(255, 220, 220);
    private static final Color COLOR_NORMAL = Color.WHITE;

    private final LibraryController libraryController;
    private LoanTableModel model;

    public ViewLoansGUI(JFrame parent, LibraryController libraryController) {
        super(parent, "Loan Records", true);
        this.libraryController = libraryController;
        initUI();
        setSize(780, 430);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    }

    private void initUI() {
        model = new LoanTableModel(libraryController.getLoanList());

        JTable table = createTable();
        table.getTableHeader().setReorderingAllowed(false);

        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable t, Object value,
                    boolean isSelected, boolean hasFocus,
                    int row, int column) {
                Component c = super.getTableCellRendererComponent(
                        t, value, isSelected, hasFocus, row, column);
                setBorder(null);
                return c;
            }
        });

        table.getColumnModel().getColumn(0).setPreferredWidth(150);
        table.getColumnModel().getColumn(1).setPreferredWidth(100);
        table.getColumnModel().getColumn(2).setPreferredWidth(110);
        table.getColumnModel().getColumn(3).setPreferredWidth(110);
        table.getColumnModel().getColumn(4).setPreferredWidth(110);

        JPanel legend = new JPanel(new FlowLayout(FlowLayout.LEFT, 14, 6));
        legend.add(createLegendItem(COLOR_RETURNED, "Returned"));
        legend.add(createLegendItem(COLOR_OVERDUE_RETURNED, "Overdue Returned"));
        legend.add(createLegendItem(COLOR_OVERDUE, "Overdue"));
        legend.add(createLegendItem(COLOR_NORMAL, "Normal"));

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(new JScrollPane(table), BorderLayout.CENTER);
        getContentPane().add(legend, BorderLayout.SOUTH);
    }

    private JTable createTable() {
        JTable table = new JTable(model) {
            @Override
            public Component prepareRenderer(TableCellRenderer renderer, int row, int column) {
                Component c = super.prepareRenderer(renderer, row, column);
                if (!isRowSelected(row)) {
                    c.setBackground(getRowColor(model.getRecord(row)));
                }
                return c;
            }
        };
        table.setRowHeight(28);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setFillsViewportHeight(true);
        return table;
    }

    // Get row background color
    private static Color getRowColor(Loan r) {
        // returned
        if (r.isReturned()) {
            // overdue returned
            if (r.getReturnDate().isAfter(r.getDueDate())) {
                return COLOR_OVERDUE_RETURNED;
            }

            return COLOR_RETURNED;
        }

        // overdue
        LocalDate today = LocalDate.now();
        if (today.isAfter(r.getDueDate())) {
            return COLOR_OVERDUE;
        }

        // normal
        return COLOR_NORMAL;
    }

    private static JPanel createLegendItem(Color color, String text) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        JLabel swatch = new JLabel();
        swatch.setOpaque(true);
        swatch.setBackground(color);
        swatch.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        swatch.setPreferredSize(new Dimension(16, 16));
        p.add(swatch);
        p.add(new JLabel(text));
        return p;
    }
}
