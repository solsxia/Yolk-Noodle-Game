/*
Author: Sophia Xu
Date: 2025-12-31
Version: 1.0
Description: Handle the selection of amount of any given kind of ingredient, as well as the transition to next state of ingredient (if any)
*/
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import javax.swing.*;

public class SelectAmount extends JPanel implements MouseListener {
    private int amount;
    private BufferedImage backgroundImage;
    private Ingredient ing;
    private boolean showKnife = false;
    private BufferedImage knifeImage;
    private GUISeq gui;
    private int triangleX = 0; // Current triangle X position
    private int triangleDirection = 1; // 1 for right, -1 for left
    private final int TRIANGLE_SPEED = 8; // Pixels per frame
    private final int TRIANGLE_WIDTH = 30; // Width of the triangle
    private Timer animationTimer;
    int startY = 230;
    int topStartY = 150;
    // Animation state variables
    private boolean isFrozen = false;
    private boolean showLine = false;
    private int lineY = 0; // Current line height for animation
    private int lineTargetY = 0; // Target Y position for the line
    private Timer lineAnimationTimer;

    public SelectAmount(GUISeq gui, Ingredient ing) {
        this.gui = gui;
        this.ing = ing;
        amount = Constant.pork.getFilling();
        backgroundImage = Assets.image("images/CuttingBoard.png");
        knifeImage = Assets.image("images/knife.png");
        // Set up triangle animation timer
        animationTimer = new Timer(16, e -> {
            updateTrianglePosition();
            repaint();
        });
        animationTimer.start();
        addMouseListener(this);

    }

    private void updateTrianglePosition() {
        // Update triangle position only if not frozen
        if (!isFrozen) {
            triangleX += TRIANGLE_SPEED * triangleDirection;

            // Check boundaries and reverse direction if needed
            if (triangleX <= 0) {
                triangleX = 0;
                triangleDirection = 1; // Move right
            } else if (triangleX + TRIANGLE_WIDTH >= getWidth()) {
                triangleX = getWidth() - TRIANGLE_WIDTH;
                triangleDirection = -1; // Move left
            }
        }
    }

    private void cutBoard() {
        SoundPlayer.playOnce("audio/cut.wav");

        // Freeze and hide triangle
        isFrozen = true;
        if (animationTimer != null && animationTimer.isRunning()) {
            animationTimer.stop();
        }

        showKnife = true;
        repaint();

        int triangleCenterX = triangleX + TRIANGLE_WIDTH / 2;

        // Pause for 1 second, then continue logic
        Timer pauseTimer = new Timer(1000, e -> {
            showKnife = false;

            amount = (int) Math.round((triangleCenterX / (double) getWidth()) * 5);
            ing.setFilling(amount);

            if (ing instanceof Pork) {
                gui.setPorkGriller(new PorkGriller(gui, (Pork) ing));
                gui.show(GUISeq.GRILLER);
            }
            if (ing instanceof Seaweed) {
                gui.setBacteriaTapper(new TapBacteria(gui, ing));
                gui.show(GUISeq.BACTERIA);
            }
            if (ing instanceof Egg) {
                gui.setEggSelect(new EggSelect(gui, ing));
                gui.show(GUISeq.SELECT);
            }
            if (ing instanceof ShrimpBalls) {
                java.util.List<Ingredient> newIngs;
                if (gui.getIngredientList() == null) {
                    newIngs = new ArrayList<>();
                    newIngs.add(ing);
                } else {
                    newIngs = gui.getIngredientList();
                    newIngs.add(ing);
                }
                gui.setIngredientList(newIngs);
                gui.show(GUISeq.COOK2);
            }

            ((Timer) e.getSource()).stop();
        });

        pauseTimer.setRepeats(false);
        pauseTimer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }

        // Draw ingredients
        for (int i = 0; i < 8; i++) {
            ing.draw(i * 100, 250, g);
        }
        if (knifeImage != null && showKnife){
            g.drawImage(knifeImage, triangleX-TRIANGLE_WIDTH, 0, this);
        }

        // Draw moving triangle above the line
        drawTriangle(g);

        // Draw line if animation is active
        if (showLine) {
            drawLine(g);
        }
    }

    private void drawTriangle(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Make triangle semi-transparent
        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.8f));

        // Draw triangle with a nice color
        g2d.setColor(new Color(255, 255, 255, 200)); // Red with transparency
        int[] xPoints = {
                triangleX,
                triangleX + TRIANGLE_WIDTH,
                triangleX + TRIANGLE_WIDTH / 2
        };
        int[] yPoints = {
                topStartY,
                topStartY,
                230        };

        g2d.fillPolygon(xPoints, yPoints, 3);

        // Draw outline
        g2d.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(2));
        g2d.drawPolygon(xPoints, yPoints, 3);

        // Reset transparency
        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f));
    }

    private void drawLine(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw the line
        g2d.setColor(Color.BLUE);
        g2d.setStroke(new BasicStroke(3)); // Thicker line

        int triangleCenterX = triangleX + TRIANGLE_WIDTH / 2;
        // Draw from triangle center (where it's pointing) down to current lineY
         // Bottom of the triangle (where it points from)
        g2d.drawLine(triangleCenterX, startY, triangleCenterX, lineY);

    }



    private void restart(Ingredient ing) {
        this.ing = ing;
        // Reset animation state
        isFrozen = false;
        showLine = false;
        lineY = 0;
        triangleX = 0;
        triangleDirection = 1;

        // Restart the animation timer
        if (animationTimer != null && !animationTimer.isRunning()) {
            animationTimer.start();
        }
        repaint();
    }
    @Override
    public void mouseClicked(MouseEvent e) {
        if (isFrozen) return;
        isFrozen = true;
        cutBoard();
    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }

}