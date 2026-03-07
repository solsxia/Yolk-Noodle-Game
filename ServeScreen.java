/*
Author: Sophia Xu
Date: 2025-12-31
Version: 1.0
Description: Alters customer dialogue, transfers between cook button, serves customer, and inputs feed back.
*/

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class ServeScreen extends JPanel implements MouseListener {
    private final BufferedImage noodleImage;
    BufferedImage backgroundImage;
    GUISeq gui;
    int orderNum;
    int dialogueProg;
    boolean dialogueDone = false;
    JButton cook;
    ArrayList<String> dialogues = new ArrayList<>();
    String[] customerG = new String[3];
    Customer currentCustomer;
    BufferedImage customerImage;
    int i;
    boolean serving = false;
    boolean served = false;
    Random rand = new Random();
    ServeScreen(GUISeq gui){
        setLayout(null);
        this.gui = gui;
        orderNum = 1;
            backgroundImage =Assets.image("images/ServeBackground.png");

            noodleImage = Assets.image("images/noodle.png");
        try {
            PrintWriter writer = new PrintWriter("OrderHolder.txt");
            writer.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        dialogueProg = 0;
        addMouseListener(this);

        setupUI();
        newCustomer();

    }
    private void setupUI() {
        cook = new JButton("Cook");
        cook.setFocusPainted(false);
        cook.setBackground(Constant.BEIGE);
        cook.setForeground(Color.WHITE);
        cook.setFont(new Font("Arial", Font.BOLD, 30));
        int buttonW = 150;
        int buttonH = 75;
        int buttonX = Constant.WIDTH/2 +buttonW;
        int buttonY = Constant.HEIGHT/2;
        cook.setBounds(buttonX, buttonY, buttonW, buttonH);
        cook.setEnabled(false);
        cook.setVisible(false);
        cook.addActionListener(_ -> {
            if (serving){
                cook.setText("Cook");
                cook.setVisible(false);
                cook.setEnabled(false);
                dialogueProg = 0;
                Order servedOrder = gui.getServeOrder();

                currentCustomer.setSatisfied(servedOrder);
                currentCustomer.inputCustomer(orderNum);
                orderNum++;
                setDialogues(currentCustomer.satisfactionLine(), true);
                served = true;
                serving = false;
                gui.setIngredientList(new ArrayList<>());

            }
            else{
                cook.setText("Serve");
                gui.show(GUISeq.COOK1);
                serving = true;

            }
            repaint();
            revalidate();
        });
        add(cook);
    }
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        String dialogue = dialogues.get(dialogueProg);
        // Draw the background image
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
        if (serving && !served){
            g.drawImage(noodleImage, 100, 350, this);
        }
        g.setColor(Color.black);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        drawDialogue(dialogue, g);
        // customer
        if (customerImage != null) {
            g.drawImage(customerImage, 150, -20, this);
        }
    }
    public void drawDialogue(String dialogue, Graphics g) {
        int x = 400; // Start from left margin instead of center
        int y = 50;
        int maxWidth = getWidth()/2 - 20; // Leave margin on both sides
        int lineHeight = g.getFontMetrics().getHeight();
        FontMetrics fm = g.getFontMetrics();

        java.util.List<String> lines = new java.util.ArrayList<>();
        if (fm.stringWidth(dialogue) <= maxWidth) {
            lines.add(dialogue);
        } else {
            String[] words = dialogue.split("\\s+");
            StringBuilder currentLine = new StringBuilder();

            for (String word : words) {
                String testLine = currentLine.toString() + (!currentLine.isEmpty() ? " " : "") + word;

                if (fm.stringWidth(testLine) <= maxWidth) {
                    currentLine = new StringBuilder(testLine);
                } else {
                    // If the line has content, add it to lines
                    if (!currentLine.isEmpty()) {
                        lines.add(currentLine.toString());
                    }

                    // If even a single word is too long, break it
                    if (fm.stringWidth(word) > maxWidth) {
                        // Break the long word
                        lines.addAll(breakLongWord(word, fm, maxWidth));
                        currentLine = new StringBuilder();
                    } else {
                        currentLine = new StringBuilder(word);
                    }
                }
            }

            // Add the last line
            if (!currentLine.isEmpty()) {
                lines.add(currentLine.toString());
            }
        }

        // Draw all lines, aligned to left (no centering)
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            g.drawString(line, x, y + (i * lineHeight));
        }
    }

    private java.util.List<String> breakLongWord(String word, FontMetrics fm, int maxWidth) {
        java.util.List<String> brokenLines = new java.util.ArrayList<>();
        StringBuilder currentPart = new StringBuilder();

        for (char c : word.toCharArray()) {
            String testPart = currentPart.toString() + c;
            if (fm.stringWidth(testPart) <= maxWidth) {
                currentPart.append(c);
            } else {
                if (!currentPart.isEmpty()) {
                    brokenLines.add(currentPart.toString());
                }
                currentPart = new StringBuilder(String.valueOf(c));
            }
        }

        if (!currentPart.isEmpty()) {
            brokenLines.add(currentPart.toString());
        }

        return brokenLines;
    }
    public void setDialogues(String path) {
        dialogues.clear();
        try (InputStream in =
                     getClass().getResourceAsStream("/" + path)) {

            if (in == null) {
                throw new RuntimeException("Missing dialogue resource: " + path);
            }
            Scanner scanner = new Scanner(in);
            while (scanner.hasNextLine()) {
                dialogues.add(scanner.nextLine());
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public void setDialogues(String line, boolean ignoredOneLine){
        this.dialogues.clear();
        this.dialogues.add(line);
    }

    public void newCustomer() {

        String customerName = Constant.customerNames[rand.nextInt(Constant.customerNames.length)];
        String imagePath = customerName.replaceAll(" ", "").toLowerCase();
        customerG[0] = "images/" + imagePath + "1.png";
        customerG[1] = "images/" + imagePath + "2.png";
        customerG[2] = "images/" + imagePath + "3.png";
        i = 0;
        Order newOrder = Constant.allOrders.get(rand.nextInt(Constant.allOrders.size()));
        currentCustomer = new Customer(
                customerName,
                dialogues,
                newOrder,
                100,
                customerG[i]
        );
        customerImage = Assets.image(currentCustomer.getGraphic());
        dialogueProg = 0;
        setDialogues(newOrder.pathString());
        repaint(); //
    }
    public void updateCustomerImage(){
        customerImage = Assets.image(currentCustomer.getGraphic());
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (isVisible()) {

            if (dialogueProg >= dialogues.size() - 1) {
                if (!serving && !served) {
                    cook.setVisible(true);
                    cook.setEnabled(true);
                } else {
                    if (served){
                    cook.setVisible(false);
                    cook.setEnabled(false);
                    newCustomer();
                    served = false;}

                }
                dialogueDone = true;


            } else {
                dialogueProg++;
                if (i < 2) {
                    i++;
                } else {
                    i = 0;
                }
                currentCustomer.setGraphic(customerG[i]);
                updateCustomerImage();
            }
            revalidate();
            repaint();
        }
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
