/*
Author: Sophia Xu
Date: 2025-12-31
Version: 1.0
Description: Set noodle type through buttons and transition to ingredient selection screen
*/

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class CookScreen1 extends JPanel {
    private BufferedImage backgroundImage;
    GUISeq gui;
    private JButton riceN;
    private JButton eggN;
    private JButton udon;
    JButton cook;
    Noodle noodle;
    CookScreen1(GUISeq gui){
        setLayout(null);
        //setup background
        this.gui = gui;
        backgroundImage = Assets.image("images/NoodleSelect.png");
        noodle = new Noodle(Noodle.EGG_NOODLES);
        setupUI();

    }
    private void setupUI() {


        udon = new JButton();
        udon.setOpaque(false);
        udon.setContentAreaFilled(false);
        udon.setBorderPainted(false);
        udon.setFocusPainted(false);
        udon.setText("");

        riceN = new JButton();
        riceN.setOpaque(false);
        riceN.setContentAreaFilled(false);
        riceN.setBorderPainted(false);
        riceN.setFocusPainted(false);
        riceN.setText("");

        eggN = new JButton();
        eggN.setOpaque(false);
        eggN.setContentAreaFilled(false);
        eggN.setBorderPainted(false);
        eggN.setFocusPainted(false);
        eggN.setText("");
        int buttonW = 190;
        int buttonH = 200;
        int udonX = 390;
        int udonEggY = 10;
        int noodleX = 590;
        int riceY = 250;
        udon.setBounds(udonX, udonEggY, buttonW, buttonH);
        riceN.setBounds(noodleX, riceY, buttonW, buttonH);
        eggN.setBounds(noodleX, udonEggY, buttonW, buttonH);
        cook=  new JButton("Next");
        cook.setBackground(Constant.BEIGE);
        cook.setForeground(Color.WHITE);
        cook.setFont(new Font("Arial", Font.BOLD, 30));
        int cookButtonW = 150;
        int cookButtonH = 75;
        int cookButtonY = riceY+ 30;
        cook.setBounds(udonX, cookButtonY, cookButtonW, cookButtonH);
        cook.setVisible(false);
        udon.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                udon.setBorder(BorderFactory.createLineBorder(Color.WHITE));
                udon.setBorderPainted(true);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                udon.setBorderPainted(false);
            }
        });
        riceN.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                riceN.setBorder(BorderFactory.createLineBorder(Color.WHITE));
                riceN.setBorderPainted(true);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                riceN.setBorderPainted(false);
            }
        });
        eggN.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                eggN.setBorder(BorderFactory.createLineBorder(Color.WHITE));
                eggN.setBorderPainted(true);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                eggN.setBorderPainted(false);
            }
        });
        cook.addActionListener(_ ->
        {
            gui.show(GUISeq.COOK2);
            gui.setNoodle(noodle);
        });
        udon.addActionListener(_ -> {
            cook.setVisible(true);
            noodle.setType(Noodle.UDON);
        });
        riceN.addActionListener(_ ->{
            cook.setVisible(true);
            noodle.setType(Noodle.RICE_NOODLES);
        });
        eggN.addActionListener(_ -> {
            noodle.setType(Noodle.EGG_NOODLES);
            cook.setVisible(true);
        });
        add(cook);
        add(udon);
        add(riceN);
        add(eggN);
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}
