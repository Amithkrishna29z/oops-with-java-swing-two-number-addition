import javax.swing.*;
import java.awt.event.*;

public class AdditionSwing {
    static JTextField textField1;
    static JTextField textField2;
    static JLabel resultLabel;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Addition of Two Numbers");

        JLabel label1 = new JLabel("First Number: ");
        JLabel label2 = new JLabel("Second Number: ");
        resultLabel = new JLabel("Result: ");

        textField1 = new JTextField();
        textField2 = new JTextField();

        JButton addButton = new JButton("Add");

        label1.setBounds(30, 30, 100, 25);
        textField1.setBounds(140, 30, 150, 25);

        label2.setBounds(30, 70, 100, 25);
        textField2.setBounds(140, 70, 150, 25);

        addButton.setBounds(110, 110, 100, 30);
        resultLabel.setBounds(30, 160, 250, 25);

        addButton.addActionListener(AdditionSwing::handleAddition);

        frame.add(label1);
        frame.add(textField1);
        frame.add(label2);
        frame.add(textField2);
        frame.add(addButton);
        frame.add(resultLabel);

        frame.setSize(350, 250);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private static void handleAddition(ActionEvent e) {
        int num1 = Integer.parseInt(textField1.getText());
        int num2 = Integer.parseInt(textField2.getText());

        int sum = num1 + num2;

        resultLabel.setText("Result: " + sum);
    }

}
