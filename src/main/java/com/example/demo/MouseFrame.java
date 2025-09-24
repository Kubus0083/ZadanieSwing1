package com.example.demo;

import java.awt.EventQueue;
import javax.swing.JFrame;

public class MouseFrame extends JFrame {
    public MouseFrame() {
        super("MouseTest");

        add(new MouseTestPanel());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MouseFrame();
            }
        });
    }
}
