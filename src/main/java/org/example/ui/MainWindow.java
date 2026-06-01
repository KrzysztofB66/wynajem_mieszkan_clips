package org.example.ui;

import org.example.clips.ClipsService;
import org.example.model.Mieszkanie;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainWindow extends JFrame {

    private JTextField minMetrazField;
    private JTextField maxMetrazField;
    private JTextField pokojeField;
    private JComboBox<String> garazComboBox;
    private JTextField minCenaField;
    private JTextField maxCenaField;

    private JTextArea resultArea;

    private ClipsService service;

    public MainWindow() {

        service = new ClipsService();

        Font globalFont = new Font("Arial", Font.PLAIN, 18);

        UIManager.put("Label.font", globalFont);
        UIManager.put("TextField.font", globalFont);
        UIManager.put("Button.font", globalFont);
        UIManager.put("ComboBox.font", globalFont);
        UIManager.put("TextArea.font", globalFont);
        UIManager.put("OptionPane.messageFont", globalFont);
        UIManager.put("OptionPane.buttonFont", globalFont);

        try {
            service.init();
        } catch (Exception e) {
            e.printStackTrace();
        }

        setTitle("Wynajem Mieszkań");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(7, 2, 5, 5));

        formPanel.add(new JLabel("Min metraż:"));
        minMetrazField = new JTextField();
        formPanel.add(minMetrazField);

        formPanel.add(new JLabel("Max metraż:"));
        maxMetrazField = new JTextField();
        formPanel.add(maxMetrazField);

        formPanel.add(new JLabel("Liczba pokoi:"));
        pokojeField = new JTextField();
        formPanel.add(pokojeField);

        formPanel.add(new JLabel("Garaż:"));
        garazComboBox = new JComboBox<>(new String[]{"TRUE", "FALSE"});
        formPanel.add(garazComboBox);

        formPanel.add(new JLabel("Min cena:"));
        minCenaField = new JTextField();
        formPanel.add(minCenaField);

        formPanel.add(new JLabel("Max cena:"));
        maxCenaField = new JTextField();
        formPanel.add(maxCenaField);

        JButton searchButton = new JButton("Szukaj mieszkań");
        formPanel.add(searchButton);

        mainPanel.add(formPanel, BorderLayout.NORTH);

        resultArea = new JTextArea();
        resultArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(resultArea);

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        add(mainPanel);

        searchButton.addActionListener(e -> searchApartments());
    }

    private void searchApartments() {

        try {

            int minMetraz = Integer.parseInt(minMetrazField.getText());
            int maxMetraz = Integer.parseInt(maxMetrazField.getText());
            int pokoje = Integer.parseInt(pokojeField.getText());
            String garaz = (String) garazComboBox.getSelectedItem();
            int minCena = Integer.parseInt(minCenaField.getText());
            int maxCena = Integer.parseInt(maxCenaField.getText());

            if (minMetraz > maxMetraz) {
                JOptionPane.showMessageDialog(
                        this,
                        "Min metraz nie moze byc wiekszy od max metraz",
                        "Blad danych",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            if (minCena > maxCena) {
                JOptionPane.showMessageDialog(
                        this,
                        "Min cena nie może być większa od max cena",
                        "Błąd danych",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }
            service.resetPreferencje();

            service.setPreferencje(
                    minMetraz,
                    maxMetraz,
                    pokoje,
                    garaz,
                    minCena,
                    maxCena
            );

            service.run();

            List<Mieszkanie> wyniki = service.getWyniki();

            resultArea.setText("");

            if (wyniki.isEmpty()) {
                resultArea.setText("Brak wyników");
                return;
            }

            for (Mieszkanie m : wyniki) {
                resultArea.append(m.toString() + "\n");
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Błąd",
                    JOptionPane.ERROR_MESSAGE
            );

            ex.printStackTrace();
        }
    }
}