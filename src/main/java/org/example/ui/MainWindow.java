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

        try {
            service.init();

            service.addMieszkanie(1, 55, 2, "TRUE", 2500);
            service.addMieszkanie(2, 70, 3, "FALSE", 4000);
            service.addMieszkanie(3, 52, 2, "TRUE", 2800);
            service.addMieszkanie(4, 40, 1, "FALSE", 1800);
            service.addMieszkanie(5, 58, 2, "TRUE", 3200);

        } catch (Exception e) {
            e.printStackTrace();
        }

        setTitle("System Wynajmu Mieszkan - CLIPS");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(7, 2, 5, 5));

        formPanel.add(new JLabel("Min metraz:"));
        minMetrazField = new JTextField();
        formPanel.add(minMetrazField);

        formPanel.add(new JLabel("Max metraz:"));
        maxMetrazField = new JTextField();
        formPanel.add(maxMetrazField);

        formPanel.add(new JLabel("Liczba pokoi:"));
        pokojeField = new JTextField();
        formPanel.add(pokojeField);

        formPanel.add(new JLabel("Garaz:"));
        garazComboBox = new JComboBox<>(new String[]{"TRUE", "FALSE"});
        formPanel.add(garazComboBox);

        formPanel.add(new JLabel("Min cena:"));
        minCenaField = new JTextField();
        formPanel.add(minCenaField);

        formPanel.add(new JLabel("Max cena:"));
        maxCenaField = new JTextField();
        formPanel.add(maxCenaField);

        JButton searchButton = new JButton("Szukaj mieszkan");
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
                        "Min cena nie moze byc wieksza od max cena",
                        "Blad danych",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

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

            for (Mieszkanie m : wyniki) {
                resultArea.append(m.toString() + "\n");
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Blad",
                    JOptionPane.ERROR_MESSAGE
            );

            ex.printStackTrace();
        }
    }
}