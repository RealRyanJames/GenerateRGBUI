package com.win.Window.org;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Random;

interface IUIStyles {}

public class Window extends JFrame implements  IUIStyles{


    void addButton(JPanel frame, JButton button, JLabel r_label, JLabel g_label, JLabel b_label) {
        button.addActionListener(new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {

                Random r = new Random();
                int red = r.nextInt(1, 254 + 1);
                int green = r.nextInt(1, 254 + 1);
                int blue = r.nextInt(1, 254 + 1);
                r_label.setText("R: " + red);
                g_label.setText("G: " + green);
                b_label.setText("B: " + blue);

                frame.add(r_label);
                frame.add(g_label);
                frame.add(b_label);

                frame.setBackground(new Color(red, green, blue));
            }
        });
    }

    void SetBackground(JButton button) {

        button.setBackground(Color.BLACK);
        button.setForeground(Color.white);
    }

    public Window() {

        int SIZE = 10 * 2;
        JPanel panel = new JPanel(new GridLayout());

        setTitle("Random Color Solver");
        JButton button = new JButton("Generate");
        JLabel label_r = new JLabel("R: 0", SwingConstants.CENTER);
        JLabel label_g = new JLabel("G: 0", SwingConstants.CENTER);
        JLabel label_b = new JLabel("B: 0", SwingConstants.CENTER);

        int SIZES = (SIZE / 2) + 7;
        var pane = (JPanel) getContentPane();
        panel.add(label_r);
        panel.add(label_g);
        panel.add(label_b);

        pane.add(panel);

        addButton(panel, button, label_r, label_g, label_b);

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