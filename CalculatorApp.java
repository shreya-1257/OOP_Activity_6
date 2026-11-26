import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorApp extends JFrame implements ActionListener {
    private JTextField display;
    private double firstNumber = 0;
    private String operator = "";
    private boolean startNewNumber = true;

    public CalculatorApp() {
        setTitle("Simple Calculator");
        setSize(340, 470);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel main = new JPanel(new BorderLayout(12, 12));
        main.setBackground(new Color(245, 247, 250));
        main.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        display = new JTextField("0");
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font("SansSerif", Font.BOLD, 30));
        display.setBackground(Color.WHITE);
        display.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(210, 216, 225)),
            BorderFactory.createEmptyBorder(12, 10, 12, 10)));
        main.add(display, BorderLayout.NORTH);

        JPanel buttons = new JPanel(new GridLayout(5, 4, 8, 8));
        buttons.setBackground(main.getBackground());

        String[] labels = {
            "C", "⌫", "%", "÷",
            "7", "8", "9", "×",
            "4", "5", "6", "−",
            "1", "2", "3", "+",
            "±", "0", ".", "="
        };

        for (String label : labels) {
            JButton button = new JButton(label);
            button.setFont(new Font("SansSerif", Font.BOLD, 20));
            button.setFocusPainted(false);
            button.setBorder(BorderFactory.createEmptyBorder(10, 5, 10, 5));
            button.setOpaque(true);

            if ("÷×−+=".contains(label) && label.length() == 1) {
                button.setBackground(new Color(52, 112, 210));
                button.setForeground(Color.WHITE);
            } else if (label.equals("C") || label.equals("⌫") || label.equals("%") || label.equals("±")) {
                button.setBackground(new Color(225, 231, 239));
                button.setForeground(new Color(35, 45, 60));
            } else {
                button.setBackground(Color.WHITE);
                button.setForeground(new Color(35, 45, 60));
            }

            button.addActionListener(this);
            buttons.add(button);
        }

        main.add(buttons, BorderLayout.CENTER);
        add(main);
    }

    @Override
    public void actionPerformed(ActionEvent event) {
        String command = event.getActionCommand();

        if (command.matches("[0-9]")) {
            if (startNewNumber || display.getText().equals("0")) {
                display.setText(command);
            } else {
                display.setText(display.getText() + command);
            }
            startNewNumber = false;
            return;
        }

        switch (command) {
            case ".":
                if (startNewNumber) {
                    display.setText("0.");
                    startNewNumber = false;
                } else if (!display.getText().contains(".")) {
                    display.setText(display.getText() + ".");
                }
                break;
            case "C":
                display.setText("0");
                firstNumber = 0;
                operator = "";
                startNewNumber = true;
                break;
            case "⌫":
                if (!startNewNumber && display.getText().length() > 1) {
                    display.setText(display.getText().substring(0, display.getText().length() - 1));
                } else {
                    display.setText("0");
                    startNewNumber = true;
                }
                break;
            case "%":
                display.setText(format(Double.parseDouble(display.getText()) / 100));
                startNewNumber = true;
                break;
            case "±":
                display.setText(format(-Double.parseDouble(display.getText())));
                break;
            case "+":
            case "−":
            case "×":
            case "÷":
                firstNumber = Double.parseDouble(display.getText());
                operator = command;
                startNewNumber = true;
                break;
            case "=":
                calculate();
                break;
        }
    }

    private void calculate() {
        if (operator.isEmpty()) return;
        double secondNumber = Double.parseDouble(display.getText());
        double result;

        switch (operator) {
            case "+": result = firstNumber + secondNumber; break;
            case "−": result = firstNumber - secondNumber; break;
            case "×": result = firstNumber * secondNumber; break;
            case "÷":
                if (secondNumber == 0) {
                    display.setText("Cannot divide by zero");
                    operator = "";
                    startNewNumber = true;
                    return;
                }
                result = firstNumber / secondNumber;
                break;
            default: return;
        }

        display.setText(format(result));
        operator = "";
        startNewNumber = true;
    }

    private String format(double value) {
        if (value == (long) value) return String.valueOf((long) value);
        return String.valueOf(value);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CalculatorApp().setVisible(true));
    }
}
