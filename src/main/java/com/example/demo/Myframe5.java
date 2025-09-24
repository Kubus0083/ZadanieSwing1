package com.example.demo;
import java.awt.EventQueue;
import javax.swing.JFrame;

public class Myframe5 extends JFrame {
    public Myframe5() {
        super("MouseTest");

        add(new Myszka2());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        setSize(500, 500);
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Myframe5();
            }
        });
    }
}