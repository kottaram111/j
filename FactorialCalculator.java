import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FactorialCalculator extends JFrame implements ActionListener {

    JLabel label1, label2;
    JTextField inputField, resultField;
    JButton button;

    public FactorialCalculator() {

        setTitle("Factorial Calculator");
        setSize(800,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(3,2,10,10));

        label1 = new JLabel("Enter Number:");
        label2 = new JLabel("Factorial:");

        inputField = new JTextField();
        resultField = new JTextField();
        resultField.setEditable(false);

        button = new JButton("Calculate");

        button.addActionListener(this);

        add(label1);
        add(inputField);
        add(label2);
        add(resultField);
        add(new JLabel(""));
        add(button);
    }

    public void actionPerformed(ActionEvent e) {

        try {
            int num = Integer.parseInt(inputField.getText());

            long factorial = 1;

            for(int i = 1; i <= num; i++) {
                factorial *= i;
            }

            resultField.setText(String.valueOf(factorial));

        } catch(NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number");
        }
    }

    public static void main(String[] args) {

        FactorialCalculator frame = new FactorialCalculator();
        frame.setVisible(true);
    }
}