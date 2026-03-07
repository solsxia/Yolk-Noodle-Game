/*
Author: Sophia Xu
Date: 2025-12-31
Version: 1.0
Description: Shows path to tutorial and initializes game timer
*/

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;

public class StartScreen extends JPanel {
    private GUISeq guiSeq;
    private BufferedImage backgroundImage;
    private BufferedImage music;
    private BufferedImage musicOn;
    private BufferedImage musicOff;
    private int musicX = Constant.WIDTH - 80;;
    private int musicY = 5;
    public StartScreen(GUISeq guiSeq) {
        this.guiSeq = guiSeq;
        setLayout(null);
        // Load image
        backgroundImage = Assets.image("images/StartScreen.png");
        musicOn = Assets.image("images/on.png");
        musicOff = Assets.image("images/off.png");
        music = musicOn;
        setupUI();
    }



    private void setupUI() {

        // Add buttons on top of the image
        JButton startButton = new JButton("Start");
        startButton.setFocusPainted(false);
        startButton.setBackground(Constant.BEIGE);
        startButton.setForeground(Color.WHITE);
        startButton.setFont(new Font("Arial", Font.BOLD, 30));
        int buttonW = 150;
        int buttonH = 75;
        int buttonX = Constant.WIDTH/2 +buttonW;
        int buttonY = Constant.HEIGHT/2 - buttonH;
        startButton.setBounds(buttonX, buttonY, buttonW, buttonH);
        startButton.addActionListener(e -> {
            guiSeq.show(GUISeq.SERVE);
            guiSeq.startTimer();
        });

        JButton tutorialButton = new JButton("Tutorial");
        tutorialButton.setFocusPainted(false);
        tutorialButton.setBackground(Constant.BEIGE);
        tutorialButton.setForeground(Color.WHITE);
        tutorialButton.setFont(new Font("Arial", Font.BOLD, 30));
        tutorialButton.setBounds(buttonX, buttonY+buttonH + 20, buttonW, buttonH);
        tutorialButton.addActionListener(e -> guiSeq.show(GUISeq.TUTORIAL));



        add(startButton);
        add(tutorialButton);
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw the background image
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}