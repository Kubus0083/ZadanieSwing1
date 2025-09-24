package com.example.demo;

import javax.swing.*;

public class MyFrame4 extends JFrame {

    public MyFrame4() {
        super("Hello World");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500,200);
        setVisible(true);

        ButtonPanel pb = new ButtonPanel();
        add(pb);


    }
}
