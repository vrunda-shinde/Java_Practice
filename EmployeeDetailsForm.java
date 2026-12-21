import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class EmployeeDetailsForm extends JFrame implements ActionListener {

    // Labels and fields
    JLabel labelName, labelAge, labelDepartment;
    JTextField textName, textAge;
    JComboBox<String> departmentBox;
    JButton submitButton;

    public EmployeeDetailsForm() {
        setTitle("Employee Details Form");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // center window

        // Panel with GridLayout
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));

        // Name
        labelName = new JLabel("Name:");
        textName = new JTextField();

        // Age
        labelAge = new JLabel("Age:");
        textAge = new JTextField();

        // Department
        labelDepartment = new JLabel("Department:");
        String[] departments = {"HR", "Finance", "Engineering", "Sales", "Marketing"};
        departmentBox = new JComboBox<>(departments);

        // Submit Button
        submitButton = new JButton("Submit");
        submitButton.addActionListener(this);

        // Add components to panel
        panel.add(labelName);
        panel.add(textName);
        panel.add(labelAge);
        panel.add(textAge);
        panel.add(labelDepartment);
        panel.add(departmentBox);
        panel.add(new JLabel()); // Spacer
        panel.add(submitButton);

        add(panel);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String name = textName.getText();
        String ageStr = textAge.getText();
        String department = (String) departmentBox.getSelectedItem();

        if (name.isEmpty() || ageStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int age = Integer.parseInt(ageStr);
            String message = String.format("Employee Details:\n\nName: %s\nAge: %d\nDepartment: %s", name, age, department);
            JOptionPane.showMessageDialog(this, message, "Details Submitted", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Age must be a number", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EmployeeDetailsForm());
    }
}
