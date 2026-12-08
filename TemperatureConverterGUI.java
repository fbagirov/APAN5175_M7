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
        switch (unit) {
            case "F": return (value - 32) * 5 / 9;
            case "K": return value - 273.15;
            default:  return value;
        }
    }

    static double fromCelsius(double celsius, String unit) {
        switch (unit) {
            case "F": return celsius * 9 / 5 + 32;
            case "K": return celsius + 273.15;
            default:  return celsius;
        }
    }

    static double convert(double value, String from, String to) {
        double celsius = toCelsius(value, from);
        if (celsius < -273.15) {
            throw new IllegalArgumentException("That is below absolute zero.");
        }
        return fromCelsius(celsius, to);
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
        form.add(new JLabel("From:"));
        form.add(fromBox);
        form.add(new JLabel("To:"));
        form.add(toBox);
        form.add(new JLabel());
        form.add(convertButton);
        form.add(new JLabel("Result:"));
        form.add(resultLabel);

        // ---------------- TASK 3: events ----------------
        convertButton.addActionListener(e -> doConvert());
        valueField.addActionListener(e -> doConvert());

        frame.add(form);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // ---------------- TASK 4: read, validate, show ----------------
    private void doConvert() {
        String from = (String) fromBox.getSelectedItem();
        String to = (String) toBox.getSelectedItem();

        try {
            double value = Double.parseDouble(valueField.getText());
            double result = convert(value, from, to);
            resultLabel.setForeground(Color.BLACK);
            resultLabel.setText(String.format("%.2f %s", result, to));
        } catch (NumberFormatException ex) {
            resultLabel.setForeground(Color.RED);
            resultLabel.setText("Please enter a number.");
        } catch (IllegalArgumentException ex) {
            resultLabel.setForeground(Color.RED);
            resultLabel.setText(ex.getMessage());
        }
    }
}
