package swing;

import java.awt.Color;
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

class MyFrame extends JFrame implements ActionListener {

    JLabel label;
    JButton b1, b2;

    public MyFrame() {

        // Frame settings
        this.setTitle("JFrame Practice by Erue");
        this.setSize(420, 520);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.getContentPane().setBackground(new Color(0x123456));

        // Set icon image
        ImageIcon image = new ImageIcon("logo.png");
        this.setIconImage(image.getImage());

        // Layout
        Container con = getContentPane();
        con.setLayout(null);

        // Label
        label = new JLabel("No Click");
        label.setBounds(150, 50, 200, 30);
        label.setForeground(Color.WHITE);
        con.add(label);

        // Button 1
        b1 = new JButton("Hello");
        b1.setBounds(100, 120, 100, 40);
        b1.addActionListener(this);
        con.add(b1);

        // Button 2
        b2 = new JButton("Clear");
        b2.setBounds(220, 120, 100, 40);
        b2.addActionListener(this);
        con.add(b2);

        // Make frame visible after components are added
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == b1) {
            label.setText("Hello Button Clicked!");
        } else if (ae.getSource() == b2) {
            label.setText("No Click");
        }
    }
}
