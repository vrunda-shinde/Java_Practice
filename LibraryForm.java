import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

public class LibraryForm extends JFrame {
    private Image backgroundImage;
    private JTextField isbnField, titleField, authorField, yearField, copiesField;

    public LibraryForm() {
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
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                } else {
                    g.setColor(new Color(30, 60, 90));
                    g.fillRect(0, 0, getWidth(), getHeight());
                }
            }
        };
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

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
        JButton clearButton = createButton("Clear Fields");

        buttonPanel.add(addButton);
        buttonPanel.add(clearButton);

        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addBook());
        clearButton.addActionListener(e -> clearFields());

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
        field.setPreferredSize(new Dimension(120, 25)); // Smaller size for the text fields
        return field;
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(new Color(70, 130, 180));
        button.setForeground(Color.BLACK);
        return button;
    }

    private void addBook() {
        String isbn = isbnField.getText();
        String title = titleField.getText();
        String author = authorField.getText();
        String yearText = yearField.getText();
        String copiesText = copiesField.getText();
    
        if (isbn.isEmpty() || title.isEmpty() || author.isEmpty() || yearText.isEmpty() || copiesText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
    
        try {
            int year = Integer.parseInt(yearText);
            int copies = Integer.parseInt(copiesText);
    
            // Display book details
            String message = String.format(
                "Book added successfully!\n\nDetails:\nISBN: %s\nTitle: %s\nAuthor: %s\nYear: %d\nAvailable Copies: %d",
                isbn, title, author, year, copies
            );
            JOptionPane.showMessageDialog(this, message, "Book Added", JOptionPane.INFORMATION_MESSAGE);
    
            clearFields();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Year and Copies must be numbers", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void clearFields() {
        isbnField.setText("");
        titleField.setText("");
        authorField.setText("");
        yearField.setText("");
        copiesField.setText("");

        // Revalidate and repaint the frame to clear any overlapping text or data
        revalidate();
        repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                new LibraryForm().setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}
