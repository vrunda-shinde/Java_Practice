import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class IEEERegistrationForm extends JFrame implements ActionListener {

    // Components
    JLabel labelTitle, labelName, labelEmail, labelContact, labelMembership;
    JTextField textName, textEmail, textContact;
    JComboBox<String> membershipType;
    JButton submitButton;

    public IEEERegistrationForm() {
        setTitle("IEEE Registration Form");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // center the frame

        // Panel setup
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 2, 10, 10));

        // Title
        labelTitle = new JLabel("IEEE Registration Form", SwingConstants.CENTER);
        labelTitle.setFont(new Font("Arial", Font.BOLD, 16));
        add(labelTitle, BorderLayout.NORTH);

        // Name
        labelName = new JLabel("Name:");
        textName = new JTextField();

        // Email
        labelEmail = new JLabel("Email:");
        textEmail = new JTextField();

        // Contact
        labelContact = new JLabel("Contact Number:");
        textContact = new JTextField();

        // Membership Type
        labelMembership = new JLabel("Membership Type:");
        String[] types = {"Student", "Professional", "Lifetime"};
        membershipType = new JComboBox<>(types);

        // Submit Button
        submitButton = new JButton("Submit");
        submitButton.addActionListener(this);

        // Add components to panel
        panel.add(labelName);
        panel.add(textName);
        panel.add(labelEmail);
        panel.add(textEmail);
        panel.add(labelContact);
        panel.add(textContact);
        panel.add(labelMembership);
        panel.add(membershipType);
        panel.add(new JLabel("")); // Empty label for spacing
        panel.add(submitButton);

        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    // Handle button click
    public void actionPerformed(ActionEvent e) {
        String name = textName.getText();
        String email = textEmail.getText();
        String contact = textContact.getText();
        String membership = (String) membershipType.getSelectedItem();

        if (name.isEmpty() || email.isEmpty() || contact.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields", "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            String message = String.format(
                "Registration Successful!\n\nName: %s\nEmail: %s\nContact: %s\nMembership: %s",
                name, email, contact, membership
            );
            JOptionPane.showMessageDialog(this, message, "Success", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new IEEERegistrationForm());
    }
}
