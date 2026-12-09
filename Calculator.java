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

        // TODO 1: Loop over labels. For each one:
        //   - create a JButton with that label
        //   - (optional) b.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 22));
        //   - add the SAME listener to every button:  b.addActionListener(this::onButton);
        //   - add the button to keypad
        // 16 buttons, but you write the code ONCE.
        for (String label : labels) {
            JButton b = new JButton(label);
            b.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 22));
            b.addActionListener(this::onButton);
            keypad.add(b);
        }

        frame.add(keypad, BorderLayout.CENTER);
        frame.setSize(320, 400);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // TODO 2: One listener for all 16 buttons. e.getActionCommand() returns
    // the clicked button's text ("7", "+", "C", ...). Use a switch on it.
    private void onButton(ActionEvent e) {
        String key = e.getActionCommand();

        switch (key) {
            case "C":
                // TODO: reset firstNumber, pendingOp, startNewNumber and the display to "0"
                firstNumber = 0;
                pendingOp = null;
                startNewNumber = true;
                display.setText("0");
                break;
            case "+": case "-": case "*": case "/":
                // TODO:
                //   - if an operation is already pending AND the user has typed a
                //     second number (!startNewNumber), call calculate() first
                //   - remember the display's number in firstNumber
                //     (skip this if the display shows "Error")
                //   - remember key in pendingOp
                //   - set startNewNumber = true
                if (pendingOp != null && !startNewNumber) {
                    calculate();
                }
                if (!isError()) {
                    firstNumber = Double.parseDouble(display.getText());
                }
                pendingOp = key;
                startNewNumber = true;
                break;
            case "=":
                // TODO: if an operation is pending, calculate(), then clear
                //       pendingOp and set startNewNumber = true
                if (pendingOp != null && !isError()) {
                    calculate();
                }
                pendingOp = null;
                startNewNumber = true;
                break;
            default:
                // A digit. If startNewNumber is true, or the display shows "0",
                // REPLACE the display with the digit (and set startNewNumber = false).
                // Otherwise APPEND the digit to the display.
                // TODO
                if (startNewNumber || display.getText().equals("0")) {
                    display.setText(key);
                    startNewNumber = false;
                } else {
                    display.setText(display.getText() + key);
                }
        }
    }

    // TODO 3: Do the arithmetic with firstNumber, pendingOp and the display's number.
    //   - Division by zero: show "Error", set pendingOp = null, and return.
    //   - Otherwise show the result with format(result), and store it in firstNumber
    //     so the user can keep calculating.
    private void calculate() {
        double second = Double.parseDouble(display.getText());
        double result;
        switch (pendingOp) {
            case "+": result = firstNumber + second; break;
            case "-": result = firstNumber - second; break;
            case "*": result = firstNumber * second; break;
            case "/":
                if (second == 0) {
                    display.setText("Error");
                    pendingOp = null;
                    return;
                }
                result = firstNumber / second;
                break;
            default:
                return;
        }
        display.setText(format(result));
        firstNumber = result;
    }

    /** True after a division by zero, until a digit or C replaces "Error". */
    private boolean isError() {
        return display.getText().equals("Error");
    }

    /** Provided: shows 19 instead of 19.0, but keeps 4.5 as 4.5. */
    private static String format(double v) {
        if (v == Math.rint(v) && Math.abs(v) < 1e15) {
            return String.valueOf((long) v);
        }
        return String.valueOf(v);
    }
}
