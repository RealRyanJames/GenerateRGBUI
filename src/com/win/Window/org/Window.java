package com.win.Window.org;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class Window extends JFrame {

    void SetBackground(JButton button) {

        button.setBackground(Color.BLACK);
        button.setForeground(Color.white);
    }

    public Window() {

        int SIZE = 10 * 2;

        setTitle("Random Color Solver");
        JButton button = new JButton("Generate");

        int SIZES = (SIZE / 2) + 7;

        var pane = (JPanel) getContentPane();
        pane.add(button, BorderLayout.SOUTH);
        button.setBorder(new EmptyBorder(SIZES, SIZES, SIZES, SIZES));
        SetBackground(button);

        setResizable(false);
        button.setFocusPainted(false);
        setSize(new Dimension(400, 600));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}