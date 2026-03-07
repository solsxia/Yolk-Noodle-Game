/*
Author: Sophia Xu
Date: 2025-12-31
Version: 1.0
Description: Direct to different ingredients minigames/activity
*/

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class CookScreen2 extends JPanel {
    private final GUISeq gui;
    private BufferedImage backgroundImage;
    CookScreen2(GUISeq gui){//constructor
        setLayout(null);
        backgroundImage = Assets.image("images/IngredientSelect.png");

        this.gui = gui;
        setupUI();

    }
    private void setupUI(){
        // Add H button to top right corner
        JButton hButton = new JButton("H");
        hButton.setFocusPainted(false);
        hButton.setBackground(Constant.BEIGE);
        hButton.setForeground(Color.WHITE);
        hButton.setFont(new Font("Arial", Font.BOLD, 20));
        int hButtonSize = 50;
        int hButtonX = Constant.WIDTH - hButtonSize - 20;
        int hButtonY = 20;
        hButton.setBounds(hButtonX, hButtonY, hButtonSize, hButtonSize);
        hButton.addActionListener(_ -> {
            gui.updateHistory();
            gui.show(GUISeq.HISTORY);
        });
        add(hButton);
        //add finish button
        JButton finish = new JButton("Finish");
        finish.setFocusPainted(false);
        finish.setBackground(Constant.BEIGE);
        finish.setForeground(Color.WHITE);
        finish.setFont(new Font("Arial", Font.BOLD, 30));
        int buttonW = 150;
        int buttonH = 75;
        int buttonX = Constant.WIDTH/2 +buttonW;
        int buttonY = Constant.HEIGHT/2 - buttonH;
        finish.setBounds(buttonX, buttonY, buttonW, buttonH);
        finish.addActionListener(_ -> {
            gui.show(GUISeq.SERVE);
            gui.setServeOrder(new Order(gui.getNoodle(), gui.getIngredientList()));
        });
        //variabilization
        int eggX = 70;
        int eggY = 360;
        int eggW = 275;
        int eggH = 460;

        int ballsX = 575;
        int ballsY = 375;
        int ballsW = 745;
        int ballsH = 450;

        int weedX = 330;
        int weedY = 410;
        int weedW = 500;
        int weedH = 530;

        int pigX = 350;
        int pigY = 250;
        int pigW = 490;
        int pigH = 370;
        //names are entirely for reference
        addInvisibleButton(eggX, eggY, eggW, eggH, Constant.egg);
        addInvisibleButton( ballsX, ballsY, ballsW, ballsH, Constant.shrimpBalls);
        addInvisibleButton( weedX, weedY, weedW, weedH, Constant.seaweed);
        addInvisibleButton(pigX, pigY, pigW, pigH, Constant.pork);

        add(finish);

    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
    //add invisible button method
    private void addInvisibleButton(int x1, int y1, int x2, int y2, Ingredient ing) {
        JButton btn = new JButton();

        btn.setBounds(x1, y1, x2 - x1, y2 - y1);

        // Make button invisible
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);

        btn.addActionListener(_ -> {
            if (gui.getIngredientList().size() < 3){
                gui.setSelectAmountScreen(new SelectAmount(gui, ing));
                gui.show(GUISeq.AMOUNT);
            }

        });

        add(btn);
    }

}