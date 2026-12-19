import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class StudentFrame extends JFrame {

    private JTable catalogTable;
    private DefaultTableModel catalogModel;
    private JTable historyTable;
    private DefaultTableModel historyModel;
    private JTextField searchField;
    private JComboBox<String> filterCombo;
    private JComboBox<String> categoryCombo;
    private JLabel statsLabel;
    private ArrayList<Book> displayedBooks = new ArrayList<>();

    public StudentFrame() {
        setTitle("Computer Science E-Library - Student Portal");
        setSize(980, 580);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(12, 12));

        Color bgColor = new Color(244, 247, 250);
        getContentPane().setBackground(bgColor);

        // Header + Stats
        JPanel headerPanel = new JPanel(new BorderLayout(10, 8));
        headerPanel.setBackground(bgColor);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 14, 0, 14));

        JPanel titleBox = new JPanel(new GridLayout(2, 1));
        titleBox.setBackground(bgColor);
        JLabel titleLabel = new JLabel("Computer Science - Student Portal");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        titleLabel.setForeground(new Color(28, 110, 164));

        statsLabel = new JLabel();
        statsLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        statsLabel.setForeground(new Color(90, 105, 120));

        titleBox.add(titleLabel);
        titleBox.add(statsLabel);
        headerPanel.add(titleBox, BorderLayout.WEST);
        add(headerPanel, BorderLayout.NORTH);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("SansSerif", Font.BOLD, 13));

        // Tab 1: Catalog
        JPanel catalogTab = new JPanel(new BorderLayout(10, 10));
        catalogTab.setBackground(bgColor);
        catalogTab.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        searchPanel.setBackground(bgColor);

        JLabel searchLabel = new JLabel("Search:");
        searchLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        searchPanel.add(searchLabel);

        searchField = new JTextField(15);
        searchField.setFont(new Font("SansSerif", Font.PLAIN, 13));
        searchField.setToolTipText("Type title, author, or category");
        searchPanel.add(searchField);

        categoryCombo = new JComboBox<>(LibraryData.CATEGORIES);
        categoryCombo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        searchPanel.add(categoryCombo);

        filterCombo = new JComboBox<>(new String[]{"All Books", "Available Only", "Borrowed Only", "Reserved Only"});
        filterCombo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        searchPanel.add(filterCombo);

        JButton resetBtn = new JButton("Reset");
        resetBtn.setFont(new Font("SansSerif", Font.BOLD, 12));
        resetBtn.setFocusPainted(false);
        searchPanel.add(resetBtn);

        catalogTab.add(searchPanel, BorderLayout.NORTH);

        String[] columns = {"Title", "Author", "Category", "Rating", "Status", "Reservation"};
        catalogModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        catalogTable = new JTable(catalogModel);
        catalogTable.setRowHeight(28);
        catalogTable.setFont(new Font("SansSerif", Font.PLAIN, 13));
        catalogTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        catalogTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        catalogTable.getColumnModel().getColumn(0).setPreferredWidth(250);
        catalogTable.getColumnModel().getColumn(1).setPreferredWidth(150);
        catalogTable.getColumnModel().getColumn(2).setPreferredWidth(140);
        catalogTable.getColumnModel().getColumn(3).setPreferredWidth(100);
        catalogTable.getColumnModel().getColumn(4).setPreferredWidth(110);
        catalogTable.getColumnModel().getColumn(5).setPreferredWidth(150);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        catalogTable.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
        catalogTable.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
        catalogTable.getColumnModel().getColumn(5).setCellRenderer(centerRenderer);

        catalogTable.getColumnModel().getColumn(4).setCellRenderer(new DefaultTableCellRenderer() {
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

        catalogTab.add(new JScrollPane(catalogTable), BorderLayout.CENTER);

        JPanel catalogBtnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 6));
        catalogBtnPanel.setBackground(bgColor);

        JButton borrowBtn = new JButton("Borrow Selected Book");
        borrowBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        borrowBtn.setBackground(new Color(46, 155, 85));
        borrowBtn.setForeground(Color.WHITE);
        borrowBtn.setFocusPainted(false);

        JButton reserveBtn = new JButton("Reserve Book");
        reserveBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        reserveBtn.setBackground(new Color(180, 115, 20));
        reserveBtn.setForeground(Color.WHITE);
        reserveBtn.setFocusPainted(false);

        JButton returnBtn = new JButton("Return & Rate Book");
        returnBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        returnBtn.setBackground(new Color(28, 110, 164));
        returnBtn.setForeground(Color.WHITE);
        returnBtn.setFocusPainted(false);

        catalogBtnPanel.add(borrowBtn);
        catalogBtnPanel.add(reserveBtn);
        catalogBtnPanel.add(returnBtn);
        catalogTab.add(catalogBtnPanel, BorderLayout.SOUTH);

        tabbedPane.addTab("Book Catalog", catalogTab);

        // Tab 2: Borrow History & Reviews
        JPanel historyTab = new JPanel(new BorderLayout(10, 10));
        historyTab.setBackground(bgColor);
        historyTab.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));

        String[] histCols = {"Student", "Book Title", "Borrowed", "Due Date", "Return Status", "Rating", "Review"};
        historyModel = new DefaultTableModel(histCols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        historyTable = new JTable(historyModel);
        historyTable.setRowHeight(26);
        historyTable.setFont(new Font("SansSerif", Font.PLAIN, 13));
        historyTable.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        historyTab.add(new JScrollPane(historyTable), BorderLayout.CENTER);

        tabbedPane.addTab("Borrow History & Reviews", historyTab);

        add(tabbedPane, BorderLayout.CENTER);

        // Bottom Bar
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 14, 8));
        bottomPanel.setBackground(bgColor);

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        logoutBtn.setBackground(new Color(198, 55, 55));
        logoutBtn.setForeground(Color.WHITE);
        logoutBtn.setFocusPainted(false);

        bottomPanel.add(logoutBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        applyFilters();
        refreshHistoryTable();

        searchField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) { applyFilters(); }
            @Override
            public void removeUpdate(DocumentEvent e) { applyFilters(); }
            @Override
            public void changedUpdate(DocumentEvent e) { applyFilters(); }
        });

        categoryCombo.addActionListener(e -> applyFilters());
        filterCombo.addActionListener(e -> applyFilters());

        resetBtn.addActionListener(e -> {
            searchField.setText("");
            categoryCombo.setSelectedIndex(0);
            filterCombo.setSelectedIndex(0);
            applyFilters();
        });

        borrowBtn.addActionListener(e -> {
            int row = catalogTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please select a book first.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            Book selected = displayedBooks.get(row);
            if (!selected.isAvailable()) {
                JOptionPane.showMessageDialog(this, "This book is currently borrowed. You can reserve it instead.", "Info", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            String studentName = JOptionPane.showInputDialog(this, "Enter Student Name:", "Student");
            if (studentName == null) {
                return;
            }
            studentName = studentName.trim();
            if (studentName.isEmpty()) {
                studentName = "Student";
            }

            if (selected.hasReservation() && !selected.getReservedBy().equalsIgnoreCase(studentName)) {
                JOptionPane.showMessageDialog(
                        this,
                        "This book is reserved for: " + selected.getReservedBy(),
                        "Reserved Book",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            LibraryData.borrowBook(selected, studentName, 14);
            JOptionPane.showMessageDialog(
                    this,
                    "Borrowed \"" + selected.getTitle() + "\" for " + studentName + " (14 days).",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );
            applyFilters();
            refreshHistoryTable();
        });

        reserveBtn.addActionListener(e -> {
            int row = catalogTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please select a book first.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            Book selected = displayedBooks.get(row);
            if (selected.isAvailable()) {
                JOptionPane.showMessageDialog(this, "This book is available right now. Click Borrow instead!", "Info", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            if (selected.hasReservation()) {
                JOptionPane.showMessageDialog(this, "Already reserved by: " + selected.getReservedBy(), "Info", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            String studentName = JOptionPane.showInputDialog(this, "Enter your name to reserve this book:", "Student");
            if (studentName == null || studentName.trim().isEmpty()) {
                return;
            }
            selected.setReservedBy(studentName.trim());
            LibraryData.saveToFile();
            JOptionPane.showMessageDialog(this, "Reservation saved for " + studentName.trim() + ".", "Reserved", JOptionPane.INFORMATION_MESSAGE);
            applyFilters();
        });

        returnBtn.addActionListener(e -> {
            int row = catalogTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Please select a book first.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            Book selected = displayedBooks.get(row);
            if (selected.isAvailable()) {
                JOptionPane.showMessageDialog(this, "This book is already available in the library.", "Info", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            JComboBox<Integer> ratingBox = new JComboBox<>(new Integer[]{5, 4, 3, 2, 1});
            JTextField reviewField = new JTextField();
            JPanel ratePanel = new JPanel(new GridLayout(2, 2, 8, 8));
            ratePanel.add(new JLabel("Rate Book (1-5):"));
            ratePanel.add(ratingBox);
            ratePanel.add(new JLabel("Short Review (Optional):"));
            ratePanel.add(reviewField);

            int choice = JOptionPane.showConfirmDialog(
                    this, ratePanel, "Return & Rate \"" + selected.getTitle() + "\"",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE
            );
            int rating = 0;
            String review = "-";
            if (choice == JOptionPane.OK_OPTION) {
                rating = (Integer) ratingBox.getSelectedItem();
                if (!reviewField.getText().trim().isEmpty()) {
                    review = reviewField.getText().trim();
                }
            }

            LibraryData.returnBook(selected, rating, review);
            JOptionPane.showMessageDialog(this, "Returned \"" + selected.getTitle() + "\" successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
            applyFilters();
            refreshHistoryTable();
        });

        logoutBtn.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });
    }

    private void applyFilters() {
        String query = searchField.getText().trim().toLowerCase();
        String selectedCategory = (String) categoryCombo.getSelectedItem();
        String filter = (String) filterCombo.getSelectedItem();

        ArrayList<Book> filtered = new ArrayList<>();
        int availableCount = 0;
        int reservedCount = 0;

        for (Book b : LibraryData.books) {
            if (b.isAvailable()) availableCount++;
            if (b.hasReservation()) reservedCount++;

            boolean matchesQuery = query.isEmpty()
                    || b.getTitle().toLowerCase().contains(query)
                    || b.getAuthor().toLowerCase().contains(query)
                    || b.getCategory().toLowerCase().contains(query);

            boolean matchesCategory = "All Categories".equals(selectedCategory)
                    || b.getCategory().equalsIgnoreCase(selectedCategory);

            boolean matchesStatus = "All Books".equals(filter)
                    || ("Available Only".equals(filter) && b.isAvailable())
                    || ("Borrowed Only".equals(filter) && !b.isAvailable())
                    || ("Reserved Only".equals(filter) && b.hasReservation());

            if (matchesQuery && matchesCategory && matchesStatus) {
                filtered.add(b);
            }
        }

        displayedBooks = filtered;
        catalogModel.setRowCount(0);
        for (Book b : displayedBooks) {
            double avg = LibraryData.getAverageRating(b.getTitle());
            int count = LibraryData.getRatingCount(b.getTitle());
            String ratingText = (count > 0) ? String.format("%.1f ★ (%d)", avg, count) : "No rating";
            String resText = b.hasReservation() ? "Reserved (" + b.getReservedBy() + ")" : "-";

            catalogModel.addRow(new Object[]{
                    b.getTitle(),
                    b.getAuthor(),
                    b.getCategory(),
                    ratingText,
                    b.isAvailable() ? "Available" : "Borrowed",
                    resText
            });
        }

        int total = LibraryData.books.size();
        int borrowedCount = total - availableCount;
        statsLabel.setText("Total: " + total + " | Available: " + availableCount
                + " | Borrowed: " + borrowedCount + " | Reserved: " + reservedCount
                + " | Showing: " + displayedBooks.size());
    }

    private void refreshHistoryTable() {
        historyModel.setRowCount(0);
        for (BorrowRecord r : LibraryData.borrowRecords) {
            String statusText;
            if (r.isActive()) {
                statusText = r.isOverdue() ? "OVERDUE (Active)" : "Active";
            } else {
                statusText = "Returned (" + r.getReturnDate() + ")";
            }
            String rateText = (r.getRating() >= 1) ? (r.getRating() + " ★") : "-";
            historyModel.addRow(new Object[]{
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