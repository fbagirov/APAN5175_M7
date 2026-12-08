import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/*
 *  Module CALCULATOR KEYPAD
 * ---------------------------------------------------------------------
 *  Layout:   display (BorderLayout.NORTH)
 *            4 x 4 keypad (BorderLayout.CENTER, GridLayout)
 *                7 8 9 /
 *                4 5 6 *
 *                1 2 3 -
 *                C 0 = +
 *
 *  Compile & run:   javac Calculator.java   then   java Calculator
 *
 *  Finished, it should pass these tests:
 *    [ ] 12 + 7 =     shows 19
 *    [ ] 9 / 2 =      shows 4.5
 *    [ ] 9 / 0 =      shows Error  (and does not crash)
 *    [ ] 5 * 3 - 4 =  shows 11     (an operator finishes the previous step)
 *    [ ] C            shows 0
 * =====================================================================
 */
public class Calculator {

    private final JTextField display = new JTextField("0");

    // State that must survive BETWEEN clicks lives in fields
    private double firstNumber = 0;
    private String pendingOp = null;        // "+", "-", "*", "/" or null
    private boolean startNewNumber = true;  // true: the next digit REPLACES the display

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Calculator().buildWindow());
    }

    private void buildWindow() {
        JFrame frame = new JFrame("Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(5, 5));

        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font(Font.MONOSPACED, Font.BOLD, 28));
        frame.add(display, BorderLayout.NORTH);

        String[] labels = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "C", "0", "=", "+"
        };
        JPanel keypad = new JPanel(new GridLayout(4, 4, 5, 5));

        for (String label : labels) {
            JButton button = new JButton(label);
            button.addActionListener(this::onButton);
            keypad.add(button);
        }

        frame.add(keypad, BorderLayout.CENTER);
        frame.setSize(320, 400);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void onButton(ActionEvent e) {
        String key = e.getActionCommand();

        switch (key) {
            case "C":
                firstNumber = 0;
                pendingOp = null;
                startNewNumber = true;
                display.setText("0");
                break;
            case "+": case "-": case "*": case "/":
                if (pendingOp != null && !startNewNumber) {
                    calculate();
                }
                if (!display.getText().equals("Error")) {
                    firstNumber = Double.parseDouble(display.getText());
                }
                pendingOp = key;
                startNewNumber = true;
                break;
            case "=":
                if (pendingOp != null) {
                    calculate();
                }
                pendingOp = null;
                startNewNumber = true;
                break;
            default:
                if (startNewNumber || display.getText().equals("0")) {
                    display.setText(key);
                } else {
                    display.setText(display.getText() + key);
                }
                startNewNumber = false;
        }
    }

    private void calculate() {
        double second = Double.parseDouble(display.getText());

        if (pendingOp.equals("/") && second == 0) {
            display.setText("Error");
            pendingOp = null;
            return;
        }

        double result = 0;
        switch (pendingOp) {
            case "+": result = firstNumber + second; break;
            case "-": result = firstNumber - second; break;
            case "*": result = firstNumber * second; break;
            case "/": result = firstNumber / second; break;
        }

        display.setText(format(result));
        firstNumber = result;
    }

    /** Provided: shows 19 instead of 19.0, but keeps 4.5 as 4.5. */
    private static String format(double v) {
        if (v == Math.rint(v) && Math.abs(v) < 1e15) {
            return String.valueOf((long) v);
        }
        return String.valueOf(v);
    }
}
