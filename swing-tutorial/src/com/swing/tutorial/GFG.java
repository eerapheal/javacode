package com.swing.tutorial;

import java.awt.Checkbox;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class GFG extends JFrame implements ActionListener {

    JButton button;
    JLabel label, labels;
    Checkbox check;

    // Constructor
    public GFG() {
        // Frame setup
        setTitle("GFG WebSite Click Example");
        setSize(500, 600);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Label setup
        label = new JLabel("Swing with Java");
        label.setBounds(170, 150, 200, 30);
        add(label);
        
//        checkBox
        labels = new JLabel("Select known Languages");
        labels.setBounds(150, 200, 200, 30);
        add(labels);
        check = new Checkbox("Agbor");
        check.setBounds(160, 220,150,50);
        add(check);

        // Button setup
        button = new JButton("Erue WebSite Click");
        button.setBounds(100, 280, 300, 50);
        button.addActionListener(this); // 👈 Attach ActionListener
        add(button);

        setVisible(true);
    }

    @Override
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
