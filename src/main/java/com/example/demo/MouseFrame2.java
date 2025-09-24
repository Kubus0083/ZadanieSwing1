package com.example.demo;

import java.awt.EventQueue;
import javax.swing.JFrame;

public class MouseFrame2 extends JFrame {
    public MouseFrame2() {
        super("MouseTest");

        add(new Myszka1());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setVisible(true);
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MouseFrame2();
            }
        });
    }
}
