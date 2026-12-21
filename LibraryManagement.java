// Your imports remain unchanged
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.sql.*;
import javax.imageio.ImageIO;

public class LibraryManagement extends JFrame {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/librarydb";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = System.getenv().getOrDefault("DB_PASSWORD", "YOUR_MYSQL_PASSWORD");

    private Image backgroundImage;
    private DefaultTableModel tableModel;
    private JTable bookTable;
    private JTextField isbnField, titleField, authorField, yearField, copiesField;
    private JLabel totalBooksLabel;
    private int totalAvailableBooks = 0;

    public LibraryManagement() {
        setTitle("Library Book Management");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        loadBackgroundImage("library.jpg");

        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (backgroundImage != null) {
                    Graphics2D g2d = (Graphics2D) g.create();
                    g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                    g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2d.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                    g2d.dispose();
                } else {
                    g.setColor(getBackground());
                    g.fillRect(0, 0, getWidth(), getHeight());
                }
            }
        };
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setOpaque(false);

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        formPanel.setOpaque(false);

        isbnField = createTextField();
        titleField = createTextField();
        authorField = createTextField();
        yearField = createTextField();
        copiesField = createTextField();

        formPanel.add(createLabel("ISBN:"));
        formPanel.add(isbnField);
        formPanel.add(createLabel("Title:"));
        formPanel.add(titleField);
        formPanel.add(createLabel("Author:"));
        formPanel.add(authorField);
        formPanel.add(createLabel("Year:"));
        formPanel.add(yearField);
        formPanel.add(createLabel("Available Copies:"));
        formPanel.add(copiesField);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setOpaque(false);
        JButton addButton = createButton("Add Book");
        JButton updateButton = createButton("Update Book");
        JButton deleteButton = createButton("Delete Book");
        JButton clearButton = createButton("Clear Fields");
        JButton viewAllButton = createButton("View All Books");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(viewAllButton);

        String[] columns = {"ISBN", "Title", "Author", "Year", "Available Copies"};
        tableModel = new DefaultTableModel(columns, 0);
        bookTable = new JTable(tableModel);
        styleTable(bookTable);
        JScrollPane tableScrollPane = new JScrollPane(bookTable);
        tableScrollPane.setOpaque(false);
        tableScrollPane.getViewport().setOpaque(false);

        totalBooksLabel = new JLabel("Total Available Books: 0");
        totalBooksLabel.setForeground(Color.WHITE);
        totalBooksLabel.setFont(new Font("Arial", Font.BOLD, 16));
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.setOpaque(false);
        bottomPanel.add(totalBooksLabel);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(tableScrollPane, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addBook());
        updateButton.addActionListener(e -> updateBook());
        deleteButton.addActionListener(e -> deleteBook());
        clearButton.addActionListener(e -> clearFields());
        viewAllButton.addActionListener(e -> viewAllBooks());

        bookTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = bookTable.getSelectedRow();
                if (row >= 0) {
                    isbnField.setText(tableModel.getValueAt(row, 0).toString());
                    titleField.setText(tableModel.getValueAt(row, 1).toString());
                    authorField.setText(tableModel.getValueAt(row, 2).toString());
                    yearField.setText(tableModel.getValueAt(row, 3).toString());
                    copiesField.setText(tableModel.getValueAt(row, 4).toString());
                }
            }
        });

        add(mainPanel);
    }

    private void loadBackgroundImage(String path) {
        try {
            backgroundImage = ImageIO.read(new File(path));
        } catch (IOException e) {
            System.err.println("Could not load background image: " + e.getMessage());
            backgroundImage = null;
        }
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        return label;
    }

    private JTextField createTextField() {
        JTextField field = new JTextField();
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setBackground(new Color(255, 255, 255, 220));
        return field;
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(new Color(70, 130, 180));
        button.setForeground(Color.BLACK);
        return button;
    }

    private void styleTable(JTable table) {
        table.setFillsViewportHeight(true);
        table.setBackground(new Color(255, 255, 255, 180));
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(70, 130, 180));
        table.getTableHeader().setForeground(Color.BLACK);

        // Fix overlapping issues
        table.setRowHeight(25);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        table.getColumnModel().getColumn(0).setPreferredWidth(100);  // ISBN
        table.getColumnModel().getColumn(1).setPreferredWidth(200);  // Title
        table.getColumnModel().getColumn(2).setPreferredWidth(150);  // Author
        table.getColumnModel().getColumn(3).setPreferredWidth(60);   // Year
        table.getColumnModel().getColumn(4).setPreferredWidth(100);  // Copies
    }

    private boolean validateInputs() {
        String isbn = isbnField.getText().trim();
        String title = titleField.getText().trim();
        String author = authorField.getText().trim();
        String yearText = yearField.getText().trim();
        String copiesText = copiesField.getText().trim();

        if (!isbn.matches("\\d{10}|\\d{13}")) {
            JOptionPane.showMessageDialog(this, "Invalid ISBN. It must be exactly 10 or 13 digits.");
            return false;
        }
        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Title cannot be empty.");
            return false;
        }
        if (author.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Author cannot be empty.");
            return false;
        }
        if (!yearText.matches("\\d{4}")) {
            JOptionPane.showMessageDialog(this, "Year must be a 4-digit number.");
            return false;
        }
        int year = Integer.parseInt(yearText);
        if (year < 1000 || year > java.time.Year.now().getValue()) {
            JOptionPane.showMessageDialog(this, "Enter a valid year.");
            return false;
        }
        if (!copiesText.matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "Copies must be a non-negative integer.");
            return false;
        }

        return true;
    }

    private void addBook() {
        if (!validateInputs()) return;

        String isbn = isbnField.getText().trim();
        String title = titleField.getText().trim();
        String author = authorField.getText().trim();
        int year = Integer.parseInt(yearField.getText().trim());
        int copies = Integer.parseInt(copiesField.getText().trim());

        insertBookIntoDatabase(isbn, title, author, year, copies);
        tableModel.addRow(new Object[]{isbn, title, author, year, copies});
        totalAvailableBooks += copies;
        updateTotalBooksLabel();
        JOptionPane.showMessageDialog(this, "Book added successfully!");
        clearFields();
    }

    private void updateBook() {
        int selectedRow = bookTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row to update.");
            return;
        }

        if (!validateInputs()) return;

        String isbn = isbnField.getText().trim();
        String title = titleField.getText().trim();
        String author = authorField.getText().trim();
        int year = Integer.parseInt(yearField.getText().trim());
        int copies = Integer.parseInt(copiesField.getText().trim());

        totalAvailableBooks -= Integer.parseInt(tableModel.getValueAt(selectedRow, 4).toString());
        totalAvailableBooks += copies;

        tableModel.setValueAt(isbn, selectedRow, 0);
        tableModel.setValueAt(title, selectedRow, 1);
        tableModel.setValueAt(author, selectedRow, 2);
        tableModel.setValueAt(year, selectedRow, 3);
        tableModel.setValueAt(copies, selectedRow, 4);

        updateBookInDatabase(isbn, title, author, year, copies);
        updateTotalBooksLabel();
        JOptionPane.showMessageDialog(this, "Book updated successfully!");
    }

    private void deleteBook() {
        int selectedRow = bookTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row to delete.");
            return;
        }

        String isbn = tableModel.getValueAt(selectedRow, 0).toString();
        int copies = Integer.parseInt(tableModel.getValueAt(selectedRow, 4).toString());
        totalAvailableBooks -= copies;
        updateTotalBooksLabel();

        tableModel.removeRow(selectedRow);
        deleteBookFromDatabase(isbn);
    }

    private void clearFields() {
        isbnField.setText("");
        titleField.setText("");
        authorField.setText("");
        yearField.setText("");
        copiesField.setText("");
    }

    private void insertBookIntoDatabase(String isbn, String title, String author, int year, int copies) {
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            String sql = "INSERT INTO books (isbn, title, author, year, available_copies) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, isbn);
                stmt.setString(2, title);
                stmt.setString(3, author);
                stmt.setInt(4, year);
                stmt.setInt(5, copies);
                stmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error inserting data: " + e.getMessage());
        }
    }

    private void updateBookInDatabase(String isbn, String title, String author, int year, int copies) {
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            String sql = "UPDATE books SET title = ?, author = ?, year = ?, available_copies = ? WHERE isbn = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, title);
                stmt.setString(2, author);
                stmt.setInt(3, year);
                stmt.setInt(4, copies);
                stmt.setString(5, isbn);
                stmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error updating data: " + e.getMessage());
        }
    }

    private void deleteBookFromDatabase(String isbn) {
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            String sql = "DELETE FROM books WHERE isbn = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, isbn);
                stmt.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error deleting data: " + e.getMessage());
        }
    }

    private void updateTotalBooksLabel() {
        totalBooksLabel.setText("Total Available Books: " + totalAvailableBooks);
    }

    private void viewAllBooks() {
        try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            String sql = "SELECT * FROM books";
            try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
                tableModel.setRowCount(0);
                totalAvailableBooks = 0;
                while (rs.next()) {
                    String isbn = rs.getString("isbn");
                    String title = rs.getString("title");
                    String author = rs.getString("author");
                    int year = rs.getInt("year");
                    int copies = rs.getInt("available_copies");
                    totalAvailableBooks += copies;
                    tableModel.addRow(new Object[]{isbn, title, author, year, copies});
                }
                updateTotalBooksLabel();
                JOptionPane.showMessageDialog(this, "Books loaded successfully!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading data: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                new LibraryManagement().setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
