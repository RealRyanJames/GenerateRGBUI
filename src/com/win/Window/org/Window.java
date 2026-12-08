package com.win.Window.org;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class Window extends JFrame {

    public Window() {

        setTitle("Random Color Solver");
        JButton button = new JButton("Generate");

        var pane = (JPanel) getContentPane();
        pane.add(button, BorderLayout.SOUTH);
        button.setBorder(new EmptyBorder(5, 5, 5, 5));

        setResizable(false);
        button.setFocusPainted(false);
        setSize(new Dimension(400, 600));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}