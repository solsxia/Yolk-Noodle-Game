/*
Author: Sophia Xu
Date: 2025-12-31
Version: 1.0
Description: Store public constant variables to use throughout project
*/

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Random;

public class EggSelect extends JPanel {
    private BufferedImage backgroundImage;
    private BufferedImage goodEgg;
    private BufferedImage badEggOne;
    private BufferedImage badEggTwo;

    private ArrayList<Boolean> eggRottenStatus;
    private ArrayList<BufferedImage> eggImages;
    private int selectedEggIndex = -1;

    GUISeq gui;
    JButton leftEgg;
    JButton middleEgg;
    JButton rightEgg;
    JButton select;

    private int buttonW = 150;  // Increased for better hit detection
    private int buttonH = 150;

    private int leftEggX = 150;
    private int midEggX = 350;
    private int rightEggX = 550;
    private int eggY = 250;

    final int LEFT_EGG = 0;
    final int MID_EGG = 1;
    final int RIGHT_EGG = 2;

    Egg egg;

    public EggSelect(GUISeq gui, Ingredient egg){
        this.gui = gui;
        this.egg = (Egg) egg;

        // Set layout to null for absolute positioning
        setLayout(null);

        // Load images
        loadImages();

        // Initialize eggs
        setEggs();

        // Setup UI
        setupUI();
    }
    private void loadImages() {
        backgroundImage = Assets.image("images/EggSelect.png");

        goodEgg = Assets.image("images/Egg.png");
        if (goodEgg == null) {
            System.err.println("Could not load good egg image");
            goodEgg = createFallbackImage(Color.GREEN, "Good");
        }
        badEggOne = Assets.image("images/badEgg1.png");
        if (badEggOne == null) {
            System.err.println("Could not load bad egg 1 image");
            badEggOne = createFallbackImage(Color.RED, "Bad1");
        }
        badEggTwo = Assets.image("images/badEgg2.png");
        if (badEggTwo == null) {
            System.err.println("Could not load bad egg 2 image");
            badEggTwo = createFallbackImage(Color.ORANGE, "Bad2");
        }
    }

    private BufferedImage createFallbackImage(Color color, String text) {
        BufferedImage img = new BufferedImage(buttonW, buttonH, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setColor(color);
        g.fillOval(10, 10, buttonW-20, buttonH-20);
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 16));
        g.drawString(text, buttonW/2-20, buttonH/2);
        g.dispose();
        return img;
    }

    private void setupUI() {
        // Create select button
        select = new JButton("Select");
        select.setBackground(Constant.BEIGE);
        select.setForeground(Color.WHITE);
        select.setFont(new Font("Arial", Font.BOLD, 30));
        int selectButtonW = 150;
        int selectButtonH = 75;
        int selectButtonX = getWidth()/2 + selectButtonW/2;
        int selectButtonY = 450;
        select.setBounds(selectButtonX, selectButtonY, selectButtonW, selectButtonH);
        select.setVisible(false);
        select.setEnabled(false);

        // Create egg buttons
        leftEgg = createEggButton(LEFT_EGG);
        middleEgg = createEggButton(MID_EGG);
        rightEgg = createEggButton(RIGHT_EGG);

        // Set button bounds
        leftEgg.setBounds(leftEggX, eggY, buttonW, buttonH);
        middleEgg.setBounds(midEggX, eggY, buttonW, buttonH);
        rightEgg.setBounds(rightEggX, eggY, buttonW, buttonH);

        // Add mouse listeners for hover effects
        setupHoverEffects();

        // Add action listeners
        setupActionListeners();

        // Add components
        add(select);
        add(leftEgg);
        add(middleEgg);
        add(rightEgg);
    }
    //create egg buttons
    private JButton createEggButton(int eggIndex) {
        JButton button = new JButton() {
            @Override
            protected void paintComponent(Graphics g) {
                //Make button completely transparent
                g.setColor(new Color(0, 0, 0, 0));
                g.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setText("");
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }
    //handle invisible buttons
    private void setupHoverEffects() {
        leftEgg.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (selectedEggIndex == -1 || selectedEggIndex == LEFT_EGG) {
                    leftEgg.setBorder(BorderFactory.createLineBorder(Constant.BEIGE, 3));
                    leftEgg.setBorderPainted(true);
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (selectedEggIndex != LEFT_EGG) {
                    leftEgg.setBorderPainted(false);
                }
            }
        });

        middleEgg.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (selectedEggIndex == -1 || selectedEggIndex == MID_EGG) {
                    middleEgg.setBorder(BorderFactory.createLineBorder(Constant.BEIGE, 3));
                    middleEgg.setBorderPainted(true);
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (selectedEggIndex != MID_EGG) {
                    middleEgg.setBorderPainted(false);
                }
            }
        });

        rightEgg.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (selectedEggIndex == -1 || selectedEggIndex == RIGHT_EGG) {
                    rightEgg.setBorder(BorderFactory.createLineBorder(Constant.BEIGE, 3));
                    rightEgg.setBorderPainted(true);
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (selectedEggIndex != RIGHT_EGG) {
                    rightEgg.setBorderPainted(false);
                }
            }
        });
    }

    private void setupActionListeners() {
        select.addActionListener(e -> {
            if (selectedEggIndex != -1) {
                java.util.List<Ingredient> newIngs;
                if (null == gui.getIngredientList()) {
                    newIngs = new ArrayList<>();
                    newIngs.add(egg);
                } else {
                    newIngs = gui.getIngredientList();
                    newIngs.add(egg);
                }
                gui.setIngredientList(newIngs);
                gui.show(GUISeq.COOK2);
            }
        });

        leftEgg.addActionListener(e -> {
            selectEgg(LEFT_EGG);
        });

        middleEgg.addActionListener(e -> {
            selectEgg(MID_EGG);
        });

        rightEgg.addActionListener(e -> {
            selectEgg(RIGHT_EGG);
        });
    }

    private void selectEgg(int eggIndex) {
        // Reset previous selection
        if (selectedEggIndex != -1) {
            JButton prevButton = getButtonForIndex(selectedEggIndex);
            if (prevButton != null) {
                prevButton.setBorderPainted(false);
            }
        }

        // Set new selection
        selectedEggIndex = eggIndex;
        JButton selectedButton = getButtonForIndex(eggIndex);
        if (selectedButton != null) {
            selectedButton.setBorder(BorderFactory.createLineBorder(Color.YELLOW, 3));
            selectedButton.setBorderPainted(true);
        }

        // Update egg rotten status
        egg.setRotten(eggRottenStatus.get(eggIndex));

        // Enable select button
        select.setVisible(true);
        select.setEnabled(true);
    }

    private JButton getButtonForIndex(int index) {
        switch (index) {
            case LEFT_EGG: return leftEgg;
            case MID_EGG: return middleEgg;
            case RIGHT_EGG: return rightEgg;
            default: return null;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
        drawEggs(g);
    }

    protected void drawEggs(Graphics g) {
        if (eggImages != null && eggImages.size() >= 3) {
            g.drawImage(eggImages.get(LEFT_EGG), leftEggX, eggY, buttonW, buttonH, this);
            g.drawImage(eggImages.get(MID_EGG), midEggX, eggY, buttonW, buttonH, this);
            g.drawImage(eggImages.get(RIGHT_EGG), rightEggX, eggY, buttonW, buttonH, this);
        }
    }

    protected void setEggs() {
        eggRottenStatus = new ArrayList<>();
        eggImages = new ArrayList<>();
        Random random = new Random();

        // Create one good egg and two bad eggs randomly positioned
        int goodEggPosition = random.nextInt(3);

        for (int i = 0; i < 3; i++) {
            if (i == goodEggPosition) {
                eggRottenStatus.add(false); // Good egg
                eggImages.add(goodEgg);
            } else {
                eggRottenStatus.add(true); // Bad egg
                int badEggType = random.nextInt(2);
                if (badEggType == 0) {
                    eggImages.add(badEggOne);
                } else {
                    eggImages.add(badEggTwo);
                }
            }
        }
    }

    // Ensure proper resizing if needed
    @Override
    public Dimension getPreferredSize() {
        return new Dimension(800, 600); // Set a reasonable default size
    }
}