/*
Author: Sophia Xu
Date: 2025-12-31
Version: 1.0
Description: Handle porkgriller panel, initialization, cooking the pork ingredient based on time passed
*/

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class PorkGriller extends JPanel {
    GUISeq gui;
    Timer timer;
    BufferedImage backgroundImage;
    long startTime;
    Pork pork;
    // anytime later
    double secondsElapsed;
    private int cooked = 1;
    private boolean timerInitialized = false;
    java.util.List<Ingredient> newIngs;
    public PorkGriller(GUISeq gui, Pork ing) {
        this.pork = (Pork) ing;
        this.gui = gui;
        setLayout(null);
        backgroundImage = Assets.image("images/Griller.png");

        startTime = System.currentTimeMillis();

        startGrilling();

        setupUI();
        repaint();
        revalidate();
    }




    private void setupUI() {

        // Add buttons on top of the image
        JButton stopTimer= new JButton("Done!");
        stopTimer.setFocusPainted(false);
        stopTimer.setBackground(Constant.BEIGE);
        stopTimer.setForeground(Color.WHITE);
        stopTimer.setFont(new Font("Arial", Font.BOLD, 30));
        int buttonW = 150;
        int buttonH = 75;
        int buttonX = Constant.WIDTH/2 +buttonW;
        int buttonY = Constant.HEIGHT/2 + buttonH;
        stopTimer.setBounds(buttonX, buttonY, buttonW, buttonH);
        stopTimer.addActionListener(e -> {
            timer.stop();

            pork.setCooked(cooked);
            if (null==gui.getIngredientList()){
                newIngs = new ArrayList<>();
                newIngs.add(pork);
            }
            else{
                newIngs = gui.getIngredientList();
                newIngs.add(pork);
            }
            gui.setIngredientList(newIngs);
            gui.show(GUISeq.COOK2);
            secondsElapsed = 0;
            repaint();
            this.stopGrilling();
        });

        add(stopTimer);

    }
    protected void drawPork(double time, int amount, Graphics g){
        Color porkColor;
        if (time > 15){
            porkColor = Color.black;
            cooked = 5;
        }
        else if (time >10){
            porkColor = new Color(78, 45, 26);
            cooked = 4;
        }
        else if (time > 6){
            porkColor = new Color(184, 142, 114);
            cooked = 3;
        }
        else if (time>5){
            porkColor = new Color(228,223,220);
            cooked = 2;
        }
        else{
            porkColor=Color.pink;
        }
        g.setColor(porkColor);
        int width = amount * 100;
        g.fillRect((Constant.WIDTH -width)/2, 250, width, 150);

    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Draw the background image
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
        drawPork(secondsElapsed,pork.getFilling(),g );

    }
    public void startGrilling() {
        startTime = System.currentTimeMillis();
        secondsElapsed = 0;

        // Stop timer if already running
        if (timer != null && timer.isRunning()) {
            timer.stop();
        }

        // Restart timer
        timer = new Timer(100, e -> {   // 100 ms = 0.1 sec
            secondsElapsed = (System.currentTimeMillis() - startTime) / 1000.0;
            repaint();
        });
        timer.start();

        cooked = 1;
        repaint();
    }
    public void stopGrilling() {
        timer.stop();
    }


}
