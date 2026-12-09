import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

/*
 * =====================================================================
 *  Module 7 CLICK COUNTER
 * ---------------------------------------------------------------------
 *  Build a window with a counter label and three buttons:  +1   -1   Reset
 *
 *  Compile & run:   javac ClickCounter.java   then   java ClickCounter
 *  It already opens a window. Complete the TODOs so that:
 *    [ ] +1 increases the count, and the label shows it ("Count: 3")
 *    [ ] -1 decreases it, but NEVER below 0
 *    [ ] Reset sets it back to 0
 *    [ ] The number turns RED at 10 or more, and back to black below 10
 * =====================================================================
 */
public class ClickCounter {

    private int count = 0;
    private final JLabel countLabel = new JLabel("Count: 0");

    public static void main(String[] args) {
        // Swing code must run on the Event Dispatch Thread. Leave this as is.
        SwingUtilities.invokeLater(() -> new ClickCounter().buildWindow());
    }

    private void buildWindow() {
        JFrame frame = new JFrame("Click Counter");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 15));

        countLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 24));
        JButton plusButton = new JButton("+1");

        frame.add(countLabel);
        frame.add(plusButton);

        // TODO 1: Create the "-1" and "Reset" buttons and ADD them to the
        //         frame, after plusButton.
        JButton minusButton = new JButton("-1");
        JButton resetButton = new JButton("Reset");
        frame.add(minusButton);
        frame.add(resetButton);

        // TODO 2: Add an ActionListener to each button with a lambda:
        //             plusButton.addActionListener(e -> { ... });
        //         Inside it, change count, then call updateLabel().
        plusButton.addActionListener(e -> {
            count++;
            updateLabel();
        });

        // TODO 3: In the -1 listener, do not let count go below 0.
        minusButton.addActionListener(e -> {
            if (count > 0) {
                count--;
            }
            updateLabel();
        });

        resetButton.addActionListener(e -> {
            count = 0;
            updateLabel();
        });

        frame.setSize(380, 130);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);       // keep this LAST
    }

    // TODO 4: Complete this method. It is the ONLY place that changes the label.
    //   - set the text to "Count: " + count
    //   - setForeground(Color.RED) when count >= 10, otherwise Color.BLACK
    private void updateLabel() {
        countLabel.setText("Count: " + count);
        countLabel.setForeground(count >= 10 ? Color.RED : Color.BLACK);
    }
}

