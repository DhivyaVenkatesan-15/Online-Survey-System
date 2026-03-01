import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {

    private JTextField nameField;
    private JRadioButton q1a, q1b, q1c;
    private JRadioButton q2a, q2b, q2c;
    private JButton submitButton;

    public Calculator() {
        setTitle("Online Survey System");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(8, 1));

        panel.add(new JLabel("Enter Your Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        // Question 1
        panel.add(new JLabel("1. How do you rate our service?"));
        q1a = new JRadioButton("Excellent");
        q1b = new JRadioButton("Good");
        q1c = new JRadioButton("Average");

        ButtonGroup group1 = new ButtonGroup();
        group1.add(q1a);
        group1.add(q1b);
        group1.add(q1c);

        panel.add(q1a);
        panel.add(q1b);
        panel.add(q1c);

        // Question 2
        panel.add(new JLabel("2. Would you recommend us?"));
        q2a = new JRadioButton("Yes");
        q2b = new JRadioButton("Maybe");
        q2c = new JRadioButton("No");

        ButtonGroup group2 = new ButtonGroup();
        group2.add(q2a);
        group2.add(q2b);
        group2.add(q2c);

        panel.add(q2a);
        panel.add(q2b);
        panel.add(q2c);

        submitButton = new JButton("Submit");
        submitButton.addActionListener(this);
        panel.add(submitButton);

        add(panel);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String name = nameField.getText();
        String answer1 = "";
        String answer2 = "";

        if (q1a.isSelected()) answer1 = "Excellent";
        else if (q1b.isSelected()) answer1 = "Good";
        else if (q1c.isSelected()) answer1 = "Average";

        if (q2a.isSelected()) answer2 = "Yes";
        else if (q2b.isSelected()) answer2 = "Maybe";
        else if (q2c.isSelected()) answer2 = "No";

        if (name.isEmpty() || answer1.isEmpty() || answer2.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please answer all questions!");
        } else {
            JOptionPane.showMessageDialog(this,
                    "Thank You " + name + "!\n\n" +
                    "Your Responses:\n" +
                    "Service Rating: " + answer1 + "\n" +
                    "Recommend: " + answer2);
        }
    }

    public static void main(String[] args) {
        new Calculator();
    }
}