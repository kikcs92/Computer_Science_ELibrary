import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class LibrarianFrame extends JFrame {

    private JTable table;
    private DefaultTableModel model;
    private JTable loansTable;
    private DefaultTableModel loansModel;
    private JTextField titleField, authorField;
    private JComboBox<String> categoryField;
    private JLabel summaryLabel;
    private ArrayList<Book> currentBooks = new ArrayList<>();

    public LibrarianFrame() {
        setTitle("Computer Science E-Library - Librarian");
        setSize(980, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(12, 12));

        Color bgColor = new Color(244, 247, 250);
        getContentPane().setBackground(bgColor);

        // Top Header
        JPanel headerRow = new JPanel(new BorderLayout());
        headerRow.setBackground(bgColor);
        headerRow.setBorder(BorderFactory.createEmptyBorder(10, 14, 0, 14));

        JLabel heading = new JLabel("Computer Science - Librarian Dashboard");
        heading.setFont(new Font("SansSerif", Font.BOLD, 18));
        heading.setForeground(new Color(28, 110, 164));

        summaryLabel = new JLabel();
        summaryLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        summaryLabel.setForeground(new Color(90, 105, 120));

        headerRow.add(heading, BorderLayout.WEST);
        headerRow.add(summaryLabel, BorderLayout.EAST);
        add(headerRow, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("SansSerif", Font.BOLD, 13));

        // Tab 1: Catalog Management
        JPanel manageTab = new JPanel(new BorderLayout(10, 10));
        manageTab.setBackground(bgColor);
        manageTab.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 8));
        formPanel.setBorder(BorderFactory.createTitledBorder("Add New Book"));
        formPanel.setBackground(bgColor);

        JLabel tLbl = new JLabel("Book Title:");
        tLbl.setFont(new Font("SansSerif", Font.BOLD, 13));
        formPanel.add(tLbl);

        titleField = new JTextField();
        titleField.setFont(new Font("SansSerif", Font.PLAIN, 13));
        formPanel.add(titleField);

        JLabel aLbl = new JLabel("Author Name:");
        aLbl.setFont(new Font("SansSerif", Font.BOLD, 13));
        formPanel.add(aLbl);

        authorField = new JTextField();
        authorField.setFont(new Font("SansSerif", Font.PLAIN, 13));
        formPanel.add(authorField);

        JLabel cLbl = new JLabel("Category:");
        cLbl.setFont(new Font("SansSerif", Font.BOLD, 13));
        formPanel.add(cLbl);

        categoryField = new JComboBox<>(LibraryData.BOOK_CATEGORIES);
        categoryField.setFont(new Font("SansSerif", Font.PLAIN, 13));
        formPanel.add(categoryField);

        manageTab.add(formPanel, BorderLayout.NORTH);

        String[] columns = {"Title", "Author", "Category", "Rating", "Status", "Reserved By"};
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        table.getColumnModel().getColumn(0).setPreferredWidth(250);
        table.getColumnModel().getColumn(1).setPreferredWidth(150);
        table.getColumnModel().getColumn(2).setPreferredWidth(140);
        table.getColumnModel().getColumn(3).setPreferredWidth(100);
        table.getColumnModel().getColumn(4).setPreferredWidth(110);
        table.getColumnModel().getColumn(5).setPreferredWidth(140);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        table.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
        table.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
        table.getColumnModel().getColumn(5).setCellRenderer(centerRenderer);

        table.getColumnModel().getColumn(4).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tbl, Object value,
                                                           boolean isSelected, boolean hasFocus, int row, int col) {
                Component c = super.getTableCellRendererComponent(tbl, value, isSelected, hasFocus, row, col);
                setHorizontalAlignment(SwingConstants.CENTER);
                setFont(new Font("SansSerif", Font.BOLD, 12));
                if (!isSelected) {
                    if ("Available".equals(value)) {
                        c.setForeground(new Color(27, 138, 66));
                    } else {
                        c.setForeground(new Color(204, 85, 0));
                    }
                }
                return c;
            }
        });

        manageTab.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        btnPanel.setBackground(bgColor);

        JButton addBtn = new JButton("Add Book");
        addBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        addBtn.setBackground(new Color(46, 155, 85));
        addBtn.setForeground(Color.WHITE);
        addBtn.setFocusPainted(false);

        JButton editBtn = new JButton("Edit Selected");
        editBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        editBtn.setBackground(new Color(28, 110, 164));
        editBtn.setForeground(Color.WHITE);
        editBtn.setFocusPainted(false);

        JButton deleteBtn = new JButton("Delete Selected");
        deleteBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        deleteBtn.setBackground(new Color(198, 55, 55));
        deleteBtn.setForeground(Color.WHITE);
        deleteBtn.setFocusPainted(false);

        JButton exportBtn = new JButton("Export Report (.txt)");
        exportBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        exportBtn.setBackground(new Color(70, 90, 115));
        exportBtn.setForeground(Color.WHITE);
        exportBtn.setFocusPainted(false);

        btnPanel.add(addBtn);
        btnPanel.add(editBtn);
        btnPanel.add(deleteBtn);
        btnPanel.add(exportBtn);
        manageTab.add(btnPanel, BorderLayout.SOUTH);

        tabs.addTab("Catalog Management", manageTab);

        // Tab 2: Borrow Records & Reviews
        JPanel recordsTab = new JPanel(new BorderLayout(10, 10));
        recordsTab.setBackground(bgColor);
        recordsTab.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));

        String[] loanCols = {"Student", "Book Title", "Borrow Date", "Due Date", "Status", "Rating", "Review"};
        loansModel = new DefaultTableModel(loanCols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        loansTable = new JTable(loansModel);
        loansTable.setRowHeight(26);
        loansTable.setFont(new Font("SansSerif", Font.PLAIN, 13));
        loansTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        recordsTab.add(new JScrollPane(loansTable), BorderLayout.CENTER);

        tabs.addTab("Borrow Records & Reviews", recordsTab);

        add(tabs, BorderLayout.CENTER);

        // Bottom Logout
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 14, 8));
        bottomPanel.setBackground(bgColor);

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        logoutBtn.setBackground(new Color(100, 110, 120));
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setFocusPainted(false);

        bottomPanel.add(logoutBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        loadBooks();
        refreshLoansTable();

        addBtn.addActionListener(e -> {
            String title = titleField.getText().trim();
            String author = authorField.getText().trim();
            String category = (String) categoryField.getSelectedItem();

            if (!isValidInput(title, author, null)) {
                return;
            }

            LibraryData.books.add(new Book(title, author, category));
            LibraryData.saveToFile();
            JOptionPane.showMessageDialog(this, "Book added successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
            titleField.setText("");
            authorField.setText("");
            categoryField.setSelectedIndex(0);
            loadBooks();
        });

        editBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please select a book to edit.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Book target = currentBooks.get(row);
            JTextField editTitleField = new JTextField(target.getTitle());
            JTextField editAuthorField = new JTextField(target.getAuthor());
            JComboBox<String> editCategoryCombo = new JComboBox<>(LibraryData.BOOK_CATEGORIES);
            editCategoryCombo.setSelectedItem(target.getCategory());

            JPanel editPanel = new JPanel(new GridLayout(3, 2, 8, 8));
            editPanel.add(new JLabel("New Title:"));
            editPanel.add(editTitleField);
            editPanel.add(new JLabel("New Author:"));
            editPanel.add(editAuthorField);
            editPanel.add(new JLabel("Category:"));
            editPanel.add(editCategoryCombo);

            int result = JOptionPane.showConfirmDialog(
                    this, editPanel, "Edit Book", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE
            );

            if (result == JOptionPane.OK_OPTION) {
                String newTitle = editTitleField.getText().trim();
                String newAuthor = editAuthorField.getText().trim();
                String newCategory = (String) editCategoryCombo.getSelectedItem();
                if (!isValidInput(newTitle, newAuthor, target)) {
                    return;
                }
                target.setTitle(newTitle);
                target.setAuthor(newAuthor);
                target.setCategory(newCategory);
                LibraryData.saveToFile();
                JOptionPane.showMessageDialog(this, "Book updated successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                loadBooks();
            }
        });

        deleteBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please select a book first.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Book bookToRemove = currentBooks.get(row);
            if (!bookToRemove.isAvailable()) {
                JOptionPane.showMessageDialog(
                        this,
                        "Cannot delete a currently borrowed book.",
                        "Action Blocked",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete \"" + bookToRemove.getTitle() + "\"? ",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                LibraryData.books.remove(bookToRemove);
                LibraryData.saveToFile();
                loadBooks();
            }
        });

        exportBtn.addActionListener(e -> {
            String path = LibraryData.exportReport();
            JOptionPane.showMessageDialog(
                    this,
                    "Report exported to: " + path,
                    "Export Complete",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });

        logoutBtn.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });
    }

    private boolean isValidInput(String title, String author, Book excludeBook) {
        if (title.isEmpty() || author.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both book title and author name.", "Warning", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (!title.matches(".*[\\p{L}].*") || !author.matches(".*[\\p{L}].*")) {
            JOptionPane.showMessageDialog(this, "Title and author must contain letters.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (LibraryData.bookExists(title, author, excludeBook)) {
            JOptionPane.showMessageDialog(this, "A book with the same title and author already exists.", "Duplicate Book", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private void loadBooks() {
        currentBooks = new ArrayList<>(LibraryData.books);
        model.setRowCount(0);
        int available = 0;
        int reserved = 0;
        for (Book b : currentBooks) {
            if (b.isAvailable()) available++;
            if (b.hasReservation()) reserved++;

            double avg = LibraryData.getAverageRating(b.getTitle());
            int count = LibraryData.getRatingCount(b.getTitle());
            String ratingText = (count > 0) ? String.format("%.1f ★ (%d)", avg, count) : "No rating";
            String resText = b.hasReservation() ? b.getReservedBy() : "-";

            model.addRow(new Object[]{
                    b.getTitle(),
                    b.getAuthor(),
                    b.getCategory(),
                    ratingText,
                    b.isAvailable() ? "Available" : "Borrowed",
                    resText
            });
        }
        int total = currentBooks.size();
        int borrowed = total - available;
        double occupancy = (total == 0) ? 0.0 : (borrowed * 100.0) / total;
        summaryLabel.setText(String.format(
                "Total: %d | Available: %d | Borrowed: %d | Reserved: %d | Occupancy: %.1f%%",
                total, available, borrowed, reserved, occupancy
        ));
    }

    private void refreshLoansTable() {
        loansModel.setRowCount(0);
        for (BorrowRecord r : LibraryData.borrowRecords) {
            String statusText;
            if (r.isActive()) {
                statusText = r.isOverdue() ? "OVERDUE (Active)" : "Active";
            } else {
                statusText = "Returned (" + r.getReturnDate() + ")";
            }
            String rateText = (r.getRating() >= 1) ? (r.getRating() + " ★") : "-";
            loansModel.addRow(new Object[]{
                    r.getStudentName(),
                    r.getBookTitle(),
                    r.getBorrowDate(),
                    r.getDueDate(),
                    statusText,
                    rateText,
                    r.getReview()
            });
        }
    }
}