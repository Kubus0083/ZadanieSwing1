package com.example.demo;

import javax.swing.*;

public class MyFrame extends JFrame {

    public MyFrame() {
        super("Hello World");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500,200);
        setVisible(true);

        ObrazPanel ob = new ObrazPanel();
        add(ob);


    }
}
