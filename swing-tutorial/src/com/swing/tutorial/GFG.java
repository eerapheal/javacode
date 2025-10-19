package com.swing.tutorial;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class GFG extends JFrame implements ActionListener {

    JButton button;
    JLabel label;

    // Constructor
    public GFG() {
        // Frame setup
        setTitle("GFG WebSite Click Example");
        setSize(500, 600);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Label setup
        label = new JLabel("No Click");
        label.setBounds(170, 150, 200, 30);
        add(label);

        // Button setup
        button = new JButton("GFG WebSite Click");
        button.setBounds(100, 250, 250, 50);
        button.addActionListener(this); // 👈 Attach ActionListener
        add(button);

        setVisible(true);
    }

//    @Override
    public void actionPerformed(ActionEvent e) {
        // When button is clicked, change label text
        if (e.getSource() == button) {
            label.setText("Ralph did it!");
        }
    }

    // Main method
    public static void main(String[] args) {
        new GFG(); // 👈 Create instance (constructor sets everything)
    }
}
