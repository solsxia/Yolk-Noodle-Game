/*
Author: Sophia Xu
Date: 2026-01-18
Version: 1.0
Description: A slideshow explaining game mechanics
*/

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;

public class TutorialScreen extends JPanel {

    private BufferedImage backgroundImage;
    private final GUISeq gui;
    private static final int MAX_TUTORIAL = 13;
    private int currentTutorial = 1;

    public TutorialScreen(GUISeq gui) {
        this.gui = gui;

        // Start at tutorial 1
        showTutorial(1);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                showTutorial(currentTutorial + 1);
            }
        });
    }

    // Advances tutorial or exits to start screen
    private void showTutorial(int tutorialNumber) {
        if (tutorialNumber > MAX_TUTORIAL) {
            currentTutorial = 1;
            gui.show(GUISeq.START);
            return;
        }

        currentTutorial = tutorialNumber;
        loadTutorialImage(tutorialNumber);
        repaint();
    }

    // Loads tutorial image via Assets helper
    private void loadTutorialImage(int tutorialNumber) {
        String imagePath = "images/tutorial" + tutorialNumber + ".png";
        backgroundImage = Assets.image(imagePath);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        } else {
            // Optional fallback so missing assets don’t hard-crash
            g.setColor(Color.BLACK);
            g.drawString("Tutorial image missing.", 20, 20);
        }
    }
}
