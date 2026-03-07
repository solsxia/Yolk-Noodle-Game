/*
Author: Sophia Xu
Date: 2025-12-31
Version: 1.0
Description: Shows history of previous orders
*/

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

public class History extends JPanel {
    private final String src;
    private final GUISeq gui;
    private final JTextArea textArea;
    private final boolean showBackButton;

    public History(GUISeq guiSeq, String source, boolean end) {
        this.gui = guiSeq;
        this.src = source;
        this.showBackButton = !end;

        setLayout(new BorderLayout());

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(Constant.LIGHT_YELLOW);

        // Text area
        textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setBackground(Constant.LIGHT_YELLOW);
        textArea.setForeground(Constant.BROWN);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setText(getOrderHistory());

        JPanel textPanel = new JPanel(new BorderLayout());
        textPanel.add(textArea, BorderLayout.CENTER);
        textPanel.setBackground(Constant.LIGHT_YELLOW);

        // Back button if needed
        if (showBackButton) {
            JPanel buttonPanel = new JPanel();
            buttonPanel.setBackground(Constant.LIGHT_YELLOW);
            buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));

            JButton backButton = new JButton("Back to " + src);
            backButton.setBackground(Constant.LIGHT_YELLOW);
            backButton.setForeground(Constant.BROWN);
            backButton.setFont(new Font("Arial", Font.PLAIN, 18));
            backButton.addActionListener(e -> {
                if (gui != null && src != null) {
                    gui.show(src);
                }
            });
            buttonPanel.add(backButton);
            textPanel.add(buttonPanel, BorderLayout.SOUTH);
        }

        JScrollPane scrollPane = new JScrollPane(textPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        scrollPane.getViewport().setBackground(Constant.LIGHT_YELLOW);

        add(scrollPane, BorderLayout.CENTER);
        setBackground(Constant.LIGHT_YELLOW);
    }

    /**
     * Reads order history from disk (next to JAR/EXE).
     * If missing, returns fallback text.
     */
    private String getOrderHistory() {
        File file = new File("OrderHolder.txt"); // relative to EXE / working dir

        if (!file.exists()) {
            return "No order history found.";
        }

        try {
            List<String> lines = Files.readAllLines(file.toPath());
            return String.join("\n", lines);
        } catch (IOException e) {
            System.err.println("Error reading OrderHolder.txt: " + e.getMessage());
            return "Error loading order history.";
        }
    }

    /** Refreshes the text area (call after writing new orders) */
    public void refreshHistory() {
        textArea.setText(getOrderHistory());
    }
}
