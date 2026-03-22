import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CalculatorFrame frame = new CalculatorFrame();
            frame.setVisible(true);
        });
    }
}

class CalculatorFrame extends JFrame {

    public CalculatorFrame() {
        setTitle("Simple Calculator");
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        add(new CalculatorPanel());
    }
}

class CalculatorPanel extends JPanel {

    JTextField display;
    CalculatorLogic logic = new CalculatorLogic();

    public CalculatorPanel() {
        setLayout(new BorderLayout());

        display = new JTextField();
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 20));
        add(display, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(5,4,5,5));

        String[] buttons = {
                "7","8","9","/",
                "4","5","6","*",
                "1","2","3","-",
                "0","%","=","+",
                "C"
        };

        ButtonHandler handler = new ButtonHandler(display, logic);

        for(String text : buttons) {
            JButton btn = new JButton(text);
            btn.addActionListener(handler);
            buttonPanel.add(btn);
        }

        add(buttonPanel, BorderLayout.CENTER);
    }
}

class CalculatorLogic {

    private double num1;
    private String operator;

    public void setNumber(double num) {
        num1 = num;
    }

    public void setOperator(String op) {
        operator = op;
    }

    public double calculate(double num2) {

        return switch (operator) {
            case "+" -> num1 + num2;
            case "-" -> num1 - num2;
            case "*" -> num1 * num2;
            case "/" -> {
                if (num2 == 0)
                    throw new ArithmeticException("Divide by zero");
                yield num1 / num2;
            }
            case "%" -> {
                if (num2 == 0)
                    throw new ArithmeticException("Divide by zero");
                yield num1 % num2;
            }
            default -> 0;
        };
    }
}

class ButtonHandler implements ActionListener {

    JTextField display;
    CalculatorLogic logic;

    public ButtonHandler(JTextField display, CalculatorLogic logic) {
        this.display = display;
        this.logic = logic;
    }

    public void actionPerformed(ActionEvent e) {

        String command = e.getActionCommand();

        try {

            if(command.matches("[0-9]")) {
                display.setText(display.getText() + command);
            }

            else if(command.matches("[+\\-*/%]")) {
                double num = Double.parseDouble(display.getText());
                logic.setNumber(num);
                logic.setOperator(command);
                display.setText("");
            }

            else if(command.equals("=")) {
                double num2 = Double.parseDouble(display.getText());
                double result = logic.calculate(num2);
                display.setText(String.valueOf(result));
            }

            else if(command.equals("C")) {
                display.setText("");
            }

        }
        catch(ArithmeticException ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            display.setText("");
        }
        catch(Exception ex) {
            JOptionPane.showMessageDialog(null, "Invalid Input");
            display.setText("");
        }
    }
}