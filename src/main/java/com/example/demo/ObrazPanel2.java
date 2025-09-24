package com.example.demo;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JPanel;

import static javax.imageio.ImageIO.*;

public class ObrazPanel2 extends JPanel {

    private BufferedImage image;

    public ObrazPanel2() {
        super();

        File imageFile1 = new File("src/main/java/com/example/demo/java.png");
        try {
            image = read(imageFile1);
        } catch (IOException e) {
            System.err.println("Blad odczytu obrazka");
            e.printStackTrace();
        }

        Dimension dimension = new Dimension(image.getWidth(), image.getHeight());
        setPreferredSize(dimension);
    }

    @Override
    public void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.drawImage(image, 0, 0, this);
    }
}