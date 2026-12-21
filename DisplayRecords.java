import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class DisplayRecords extends JFrame {
    private JTable table;
    private JScrollPane scrollPane;
    private DefaultTableModel tableModel;

    public DisplayRecords() {
        setTitle("Display Records from Database");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Create a table with no data initially
        tableModel = new DefaultTableModel();
        table = new JTable(tableModel);
        scrollPane = new JScrollPane(table);

        // Add scroll pane to the frame
        add(scrollPane, BorderLayout.CENTER);

        // Load data from the database
        loadDataFromDatabase();
    }

    private void loadDataFromDatabase() {
        // Database connection settings
        String url = "jdbc:mysql://localhost:3306/library";
        String user = "root"; // Your MySQL username
        String password = System.getenv().getOrDefault("DB_PASSWORD", "YOUR_MYSQL_PASSWORD"); // Your MySQL password

        // Query to get data from the "books" table
        String query = "SELECT id, title, author, year FROM books";

        // Set table headers
        tableModel.addColumn("ID");
        tableModel.addColumn("Title");
        tableModel.addColumn("Author");
        tableModel.addColumn("Year");

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            // Loop through the result set and add rows to the table model
            while (rs.next()) {
                int id = rs.getInt("id");
                String title = rs.getString("title");
                String author = rs.getString("author");
                int year = rs.getInt("year");

                // Add a row of data to the table
                tableModel.addRow(new Object[]{id, title, author, year});
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error fetching data from database: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new DisplayRecords().setVisible(true);
        });
    }
}
