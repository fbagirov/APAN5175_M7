import java.awt.Color;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/*
 *  Module 7 TEMPERATURE CONVERTER GUI
 * ---------------------------------------------------------------------
 *  Your Module 3 temperature converter, now with a window.
 *
 *  Compile & run:   javac TemperatureConverterGUI.java   then   java TemperatureConverterGUI
 *
 *  Finished, it should pass these tests:
 *    [ ] 100 C -> F  shows  212.00 F
 *    [ ]  32 F -> C  shows    0.00 C
 *    [ ]   0 K -> C  shows -273.15 C
 *    [ ]  20 C -> C  shows   20.00 C
 *    [ ] -300 C (any target) shows a RED "below absolute zero" message
 *    [ ] "abc"  shows a RED "Please enter a number." message
 *    [ ] Pressing Enter in the text box converts, just like the button
 * =====================================================================
 */
public class TemperatureConverterGUI {

    private static final String[] UNITS = {"C", "F", "K"};

    private final JTextField valueField = new JTextField(10);
    private final JComboBox<String> fromBox = new JComboBox<>(UNITS);
    private final JComboBox<String> toBox = new JComboBox<>(UNITS);
    private final JLabel resultLabel = new JLabel(" ");

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TemperatureConverterGUI().buildWindow());
    }

    // ---------------- TASK 1: conversion logic (NO Swing in here) ----------------
    // Strategy: convert ANY unit to Celsius first, then Celsius to the target.
    //   C = (F - 32) * 5 / 9        F = C * 9 / 5 + 32
    //   C = K - 273.15              K = C + 273.15
    // Careful with integer division (Module 2): 5 / 9 == 0 !

    static double toCelsius(double value, String unit) {
        // TODO: return value converted to Celsius. Use a switch on unit ("C", "F", "K").
        return 0;
    }

    static double fromCelsius(double celsius, String unit) {
        // TODO: return celsius converted to the given unit.
        return 0;
    }

    static double convert(double value, String from, String to) {
        // TODO: 1) convert to Celsius
        //       2) if the Celsius value is below -273.15, throw
        //          new IllegalArgumentException("That is below absolute zero.");
        //       3) return the Celsius value converted to "to"
        return 0;
    }

    // ---------------- TASK 2: the window (5 rows x 2 columns) ----------------
    private void buildWindow() {
        JFrame frame = new JFrame("Temperature Converter");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel form = new JPanel(new GridLayout(5, 2, 8, 8));
        form.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        JButton convertButton = new JButton("Convert");
        toBox.setSelectedItem("F");

        form.add(new JLabel("Temperature:"));
        form.add(valueField);
        // TODO: add the remaining 8 cells, LEFT to RIGHT, row by row:
        //   "From:" label | fromBox
        //   "To:" label   | toBox
        //   empty label   | convertButton
        //   "Result:"     | resultLabel

        // ---------------- TASK 3: events ----------------
        // TODO: call doConvert() when convertButton is clicked
        //       AND when Enter is pressed in valueField.

        frame.add(form);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // ---------------- TASK 4: read, validate, show ----------------
    private void doConvert() {
        String from = (String) fromBox.getSelectedItem();
        String to = (String) toBox.getSelectedItem();
        // TODO:
        //   - read valueField.getText() and parse it with Double.parseDouble
        //   - call convert(...) and show the result with 2 decimals, e.g. "212.00 F"
        //     (hint: String.format("%.2f %s", result, to))
        //   - catch NumberFormatException -> red "Please enter a number."
        //   - catch IllegalArgumentException -> red message from ex.getMessage()
        //   - on success, set the label color back to black
        //   Which catch block must come FIRST, and why?
    }
}
