package view;

import controller.CurrencyController;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;
import java.util.Arrays;

public class CurrencyGUI extends JFrame {

    private final JTextField amountField;
    private final JComboBox<String> fromCombo;
    private final JComboBox<String> toCombo;
    private final JLabel resultLabel;
    private final JButton convertButton;
    private final CurrencyController controller;

    public CurrencyGUI() {
        controller = new CurrencyController();

        setTitle("Currency Converter");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 250);
        setResizable(false);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(230, 240, 255)); // Light blue
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel amountLabel = new JLabel("Amount:");
        JLabel fromLabel = new JLabel("From:");
        JLabel toLabel = new JLabel("To:");
        resultLabel = new JLabel("Result:");

        amountField = new JTextField(10);
        fromCombo = new JComboBox<>();
        toCombo = new JComboBox<>();

        List<String> currencies = controller.getAllCurrencyAbbreviations();
        if (currencies.isEmpty()) {

            currencies = Arrays.asList("USD", "EUR", "GBP", "JPY");
            resultLabel.setText("⚠️ Using fallback list (DB not available)");
        }
        for (String cur : currencies) {
            fromCombo.addItem(cur);
            toCombo.addItem(cur);
        }

        convertButton = new JButton("Convert");
        convertButton.setBackground(new Color(76, 175, 80)); // Green
        convertButton.setForeground(Color.WHITE);
        convertButton.setFocusPainted(false);
        convertButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        convertButton.addActionListener(this::convertCurrency);

        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(amountLabel, gbc);
        gbc.gridx = 1;
        panel.add(amountField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(fromLabel, gbc);
        gbc.gridx = 1;
        panel.add(fromCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(toLabel, gbc);
        gbc.gridx = 1;
        panel.add(toCombo, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(convertButton, gbc);

        gbc.gridx = 1; gbc.gridy = 3;
        panel.add(resultLabel, gbc);

        add(panel);
        setVisible(true);
    }

    private void convertCurrency(ActionEvent e) {
        try {
            double amount = Double.parseDouble(amountField.getText());
            String from = (String) fromCombo.getSelectedItem();
            String to = (String) toCombo.getSelectedItem();

            double converted = controller.convert(from, to, amount);

            if (converted == -1) {
                resultLabel.setText("❌ Database error");
            } else {
                resultLabel.setText(String.format("Result: %.2f %s", converted, to));
            }
        } catch (NumberFormatException ex) {
            resultLabel.setText("⚠️ Invalid amount");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CurrencyGUI::new);
    }
}
