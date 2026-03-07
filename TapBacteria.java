/*
Author: Sophia Xu
Date: 2025-12-31
Version: 1.0
Description: Begins tapbacteria minigame and handles speed variables and mounts
*/

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

public class TapBacteria extends JPanel implements MouseListener {
    GUISeq gui;
    BufferedImage backgroundImage;
    int bacteriaNum = 10;
    Random rand = new Random();
    String[] paths = new String[bacteriaNum];
    int[] xValues = new int[bacteriaNum];
    int[] yValues = new int[bacteriaNum];
    int[] speeds = new int[bacteriaNum];
    boolean[] deleted = new boolean[bacteriaNum];
    BufferedImage currentBacteria;
    int points;
    int spawnSpeed = 30;
    // Timer for periodic spawning
    private Timer spawnTimer;

    // Animation thread for smoother updates
    private Thread animationThread;
    private final AtomicBoolean running = new AtomicBoolean(false);
    private final int TARGET_FPS = 60; // Target 60 FPS
    private final long FRAME_TIME_NS = 1000000000 / TARGET_FPS; // nanoseconds per frame
    Seaweed seaweed;
    private boolean isRunning = false;

    // Spawn interval in milliseconds (e.g., 1000ms = 1 second)
    private final int SPAWN_INTERVAL = 1500; // 1.5 seconds

    public TapBacteria(GUISeq gui, Ingredient seaweed) {
        this.gui = gui;
        this.seaweed = (Seaweed)seaweed;
        points = 0;
        setLayout(null);

        // Load image
        backgroundImage = Assets.image("images/SeaweedProtect.png");

        addMouseListener(this);
        setupSpawnTimer();
        startAnimationThread();  // Start the animation thread
        startSpawning();
    }

    private void startAnimationThread() {
        running.set(true);
        animationThread = new Thread(() -> {
            long lastTime = System.nanoTime();
            long timer = System.currentTimeMillis();
            int frames = 0;

            while (running.get()) {
                long now = System.nanoTime();
                long elapsed = now - lastTime;

                if (elapsed >= FRAME_TIME_NS) {
                    // Update bacteria positions
                    updateBacteriaPositions();

                    // Schedule repaint on the Event Dispatch Thread
                    SwingUtilities.invokeLater(() -> repaint());

                    frames++;
                    lastTime = now;
                }

                // Sleep for a bit to prevent CPU hogging
                try {
                    Thread.sleep(1); // 1ms sleep
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }

        });

        animationThread.setDaemon(true); // Don't prevent JVM exit
        animationThread.start();
    }

    private void updateBacteriaPositions() {
        for (int i = 0; i < bacteriaNum; i++) {
            if (!(paths[i] == null || paths[i].isEmpty())) {
                if (!deleted[i]) {
                    if (yValues[i] < getHeight()) {
                        // Update position based on time for smoother movement
                        yValues[i] = yValues[i] + speeds[i];
                    }
                }
                if (yValues[i] >= getHeight()) {
                    deleted[i] = true;
                }
            }
        }

        // Check if game is complete (all bacteria deleted)
        checkGameCompletion();
    }

    private void checkGameCompletion() {
        // if all delted (if all of them don't meet below requirement_)
        boolean allSpawnedDeleted = true;

        for (int i = 0; i < bacteriaNum; i++) {
            // Only consider bacteria that have been spawned
            if (!deleted[i]) { //if a single item is not null, not deleted
                allSpawnedDeleted = false;

            }
        }

        if (allSpawnedDeleted) { //figure this out broooooo T-T
            stopSpawning();
            stopAnimationThread();
            clearAllBacteria();
            SwingUtilities.invokeLater(() -> {
                java.util.List<Ingredient> newIngs;
                if (null == gui.getIngredientList()) {
                    newIngs = new ArrayList<>();
                } else {
                    newIngs = gui.getIngredientList();
                }
                // Add the seaweed ingredient to the list
                seaweed.setQuality((int)(points/3));
                newIngs.add(seaweed);
                gui.setIngredientList(newIngs);
                gui.show(GUISeq.COOK2);
            });
        }
    }
    private void setupSpawnTimer() {
        // Create timer that spawns bacteria at regular intervals
        spawnTimer = new Timer(SPAWN_INTERVAL, e -> {
            if (isRunning && isShowing()) {
                int randomX = rand.nextInt(getWidth() - 100); // Random x position
                int randomSpeed = rand.nextInt(3, 10); // Random speed
                int nextAvailableIndex = spawnNum();

                if (nextAvailableIndex < bacteriaNum) {
                    bacteriaSpawn(randomX, randomSpeed, nextAvailableIndex);
                }
                SwingUtilities.invokeLater(() -> repaint());
            }
        });
    }

    // Start spawning when panel becomes visible
    @Override
    public void addNotify() {
        super.addNotify();
        if (isShowing()) {
            startSpawning();
        }
    }

    @Override
    public void removeNotify() {
        stopSpawning();
        stopAnimationThread();
        super.removeNotify();
    }

    private void stopAnimationThread() {
        running.set(false);
        if (animationThread != null) {
            try {
                animationThread.join(100); // Wait up to 100ms for thread to finish
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    // Methods to control the spawn timer
    public void startSpawning() {
        if (!isRunning) {
            isRunning = true;
            spawnTimer.start();
        }
    }

    public void stopSpawning() {
        if (isRunning) {
            spawnTimer.stop();
            isRunning = false;
        }
    }

    // Clean up all bacteria
    public void clearAllBacteria() {
        Arrays.fill(paths, null);
        Arrays.fill(xValues, 0);
        Arrays.fill(yValues, 0);
        Arrays.fill(speeds, 0);
        Arrays.fill(deleted, false);
        SwingUtilities.invokeLater(this::repaint);
    }


    private void bacteriaSpawn(int x, int speed, int i) {
        int n = rand.nextInt(1, 4);
        String path = "images/bacteria" + n + ".png";
        paths[i] = path;
        xValues[i] = x;
        yValues[i] = 0; // Start at top
        speeds[i] = speed;
        deleted[i] = false;
    }

    private int spawnNum() {
        for (int i = 0; i < bacteriaNum; i++) {
            if (paths[i] == null || paths[i].isEmpty()) {
                return i;
            }
        }
        return bacteriaNum; // No available slots
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw the background image
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }

        for (int i = 0; i < bacteriaNum; i++) {
            if (!(paths[i] == null || paths[i].isEmpty())) {
                if (!deleted[i]) {
                    currentBacteria = Assets.image(paths[i]);
                    g.drawImage(currentBacteria, xValues[i], yValues[i], this);

                }
            }
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        int x = e.getX();
        int y = e.getY();
        for (int i = 0; i < bacteriaNum; i++) {
            if (!(paths[i] == null || paths[i].isEmpty())) {
                if (!deleted[i]) {
                    int baseSize = 100;

// Expand hitbox upward based on speed
                    int extraHeight = Math.max(0, speeds[i] - 7) * 12;
// speeds 8–10 → +12 to +36 px forgiveness

                    Rectangle bacteria = new Rectangle(
                            xValues[i],
                            yValues[i] ,
                            baseSize,
                            baseSize + extraHeight
                    );                    if (bacteria.contains(x, y)) {
                        deleted[i] = true;
                        spawnSpeed = (int) (spawnSpeed * 0.9);
                        if (spawnSpeed < bacteriaNum) spawnSpeed = bacteriaNum; //Prevents spawn being blocked by requirement in spawn
                        points++;
                    }
                }
            }
        }
        repaint();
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