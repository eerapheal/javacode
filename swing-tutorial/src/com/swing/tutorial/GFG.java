package com.swing.tutorial;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class GFG extends JFrame implements ActionListener {

    JButton button, fileButton, showProgressButton;
    JLabel label, labels, imageLabel;
    Checkbox check;
    JRadioButton rb;
    JList<String> list;
    JComboBox<String> comboBox;
    JTextField textField;
    JPasswordField passwordField;
    JTextArea textArea;
    JScrollBar scrollBar;
    JProgressBar progressBar;
    JSlider slider;
    JSpinner spinner;

    public GFG() {
        // Frame setup
        setTitle("Java Swing Components Example");
        setSize(650, 800);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Label setup
        label = new JLabel("Swing Components Demo");
        label.setBounds(200, 20, 300, 30);
        add(label);

        // Checkbox
        labels = new JLabel("Select known Languages");
        labels.setBounds(50, 60, 200, 30);
        add(labels);
        check = new Checkbox("Java");
        check.setBounds(50, 90, 100, 30);
        add(check);

        // Radio Button
        rb = new JRadioButton("Python");
        rb.setBounds(160, 90, 100, 30);
        add(rb);

        // JComboBox
        String[] choices = {"C++", "Java", "Python", "JavaScript"};
        comboBox = new JComboBox<>(choices);
        comboBox.setBounds(50, 130, 150, 30);
        add(comboBox);

        // JList
        String[] countries = {"Nigeria", "Ghana", "Kenya", "USA", "UK"};
        list = new JList<>(countries);
        JScrollPane listScroll = new JScrollPane(list);
        listScroll.setBounds(220, 130, 120, 80);
        add(listScroll);

        // JTextField
        textField = new JTextField("Enter Username");
        textField.setBounds(50, 220, 200, 30);
        add(textField);

        // JPasswordField
        passwordField = new JPasswordField();
        passwordField.setBounds(50, 260, 200, 30);
        add(passwordField);

        // JTextArea
        textArea = new JTextArea("Enter your address here...");
        JScrollPane textScroll = new JScrollPane(textArea);
        textScroll.setBounds(50, 300, 200, 70);
        add(textScroll);

        // ImageIcon
        ImageIcon icon = new ImageIcon("your-image.png"); // replace with your image path
        imageLabel = new JLabel(icon);
        imageLabel.setBounds(400, 60, 150, 150);
        add(imageLabel);

        // JScrollBar
        scrollBar = new JScrollBar(JScrollBar.HORIZONTAL);
        scrollBar.setBounds(50, 380, 200, 20);
        add(scrollBar);

        // JProgressBar
        progressBar = new JProgressBar(0, 100);
        progressBar.setBounds(50, 420, 200, 30);
        progressBar.setStringPainted(true);
        add(progressBar);

        // JSlider
        slider = new JSlider(0, 100, 50);
        slider.setBounds(50, 460, 200, 50);
        add(slider);

        // JSpinner
        spinner = new JSpinner(new SpinnerNumberModel(1, 0, 10, 1));
        spinner.setBounds(50, 520, 100, 30);
        add(spinner);

        // JFileChooser Button
        fileButton = new JButton("Select File");
        fileButton.setBounds(50, 560, 200, 30);
        fileButton.addActionListener(e -> openFileChooser());
        add(fileButton);

        // Progress Button
        showProgressButton = new JButton("Show Progress");
        showProgressButton.setBounds(270, 420, 150, 30);
        showProgressButton.addActionListener(e -> showProgress());
        add(showProgressButton);

        // Main Button
        button = new JButton("Submit");
        button.setBounds(50, 600, 200, 40);
        button.addActionListener(this);
        add(button);

        setVisible(true);
    }

    // File chooser example
    private void openFileChooser() {
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            JOptionPane.showMessageDialog(this, "Selected File: " + fileChooser.getSelectedFile().getName());
        }
    }

    // Progress simulation
    private void showProgress() {
        for (int i = 0; i <= 100; i += 20) {
            try {
                Thread.sleep(200);
            } catch (InterruptedException ignored) {}
            progressBar.setValue(i);
        }
        JOptionPane.showMessageDialog(this, "Task Completed!");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == button) {
            String user = textField.getText();
            String country = list.getSelectedValue();
            int value = (int) spinner.getValue();
            JOptionPane.showMessageDialog(this, 
                "Username: " + user + 
                "\nSelected Language: " + comboBox.getSelectedItem() +
                "\nCountry: " + country +
                "\nSpinner Value: " + value +
                "\nSlider Value: " + slider.getValue());
        }
    }

    public static void main(String[] args) {
        new GFG();
    }
}
