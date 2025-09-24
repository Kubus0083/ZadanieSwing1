package com.example.demo;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class ObrazFrame extends JFrame {

    public ObrazFrame() {
        super("Program obrazkowy");

        JPanel obrazPanel2 = new ObrazPanel2();
        add(obrazPanel2);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setVisible(true);
    }
}
