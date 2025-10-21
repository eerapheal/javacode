package com.swing.tutorial;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SimpleCalculator {
	JTextField text1;
    public static void main(String[] args) {
//    	Reusable variables
    	Container c ;
    	JTextField text1;
    	JTextField text2;
    	JLabel label1;
    	JLabel label2;
    	JButton addButton; 
    	JLabel resultLabel; 
    	 
        // Create frame
        JFrame frame = new JFrame("Simple Calculator By Erue");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Get the content pane (Container)
        c = frame.getContentPane();
        c.setLayout(null); // Disable layout manager for absolute positioning
        c.setBackground(new Color(0x123456)); // Background color for better appearance

        // Label 1
        label1 = new JLabel("Enter first number:");
        label1.setForeground(Color.WHITE);
        label1.setBounds(30, 30, 150, 25);

        // Text field 1
        text1 = new JTextField();
        text1.setBounds(180, 30, 150, 25);
        text1.setForeground(Color.BLACK);

        // Label 2
        label2 = new JLabel("Enter second number:");
        label2.setForeground(Color.WHITE);
        label2.setBounds(30, 70, 150, 25);

        // Text field 2
        text2 = new JTextField();
        text2.setBounds(180, 70, 150, 25);
        text2.setForeground(Color.BLACK);

        // Add Button
        addButton = new JButton("Add");
        addButton.setBounds(215, 110, 80, 30);
        addButton.setBackground(new Color(0, 128, 0)); // Custom dark green
        addButton.setForeground(Color.WHITE);

        // Result Label
        resultLabel = new JLabel("Result: ");
        resultLabel.setForeground(new Color(255,10,255));
        resultLabel.setBounds(150, 150, 150, 25);

        // Button event
        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int num1 = Integer.parseInt(text1.getText());
                    int num2 = Integer.parseInt(text2.getText());
                    int sum = num1 / num2;
                    resultLabel.setText("Result: " + sum);
                } catch (NumberFormatException ex) {
                    resultLabel.setText("Please enter valid numbers!");
                }
            }
        });

        // Add components to container
        c.add(label1);
        c.add(text1);
        c.add(label2);
        c.add(text2);
        c.add(addButton);
        c.add(resultLabel);

        // Make frame visible
        frame.setVisible(true);
    }
}
