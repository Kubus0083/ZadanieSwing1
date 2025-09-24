package com.example.demo;
import java.awt.*;
import java.awt.geom.*;

import javax.swing.*;

public class ObrazPanel extends JPanel {
    public ObrazPanel() {
        setPreferredSize(new Dimension(400, 400));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;


        Rectangle2D rectangle = new Rectangle2D.Double(10, 10, 380, 380);

        Ellipse2D circle = new Ellipse2D.Double(10, 10, 380, 380);

        g2d.draw(rectangle);
        g2d.draw(circle);
    }
}

