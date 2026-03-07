/*
Author: Sophia Xu
Date: 2025-12-31
Version: 1.0
Description: Define customer and their functions, holding orders and graphics
*/

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.Random;

public class Customer {
    private final String name;
    private final List<String> dialogue;
    private final Order order;
    private int satisfied;
    private String graphic;

    public Customer(String n, List<String> d, Order o, int s, String graphicPath) { //constructor
        name = n;
        dialogue = d;
        order = o;
        satisfied = s;
        graphic = graphicPath;
    }
    public Order getOrder() {
        return this.order;
    }
    public String getName() {
        return this.name;
    }

    public String getGraphic() {
        return graphic;
    }

    public void setSatisfied(Order bowl) {
        this.satisfied = bowl.orderScore(this.getOrder());
    }
    //get line of satisfaction based on satisfaction level
    public String satisfactionLine() {
        //Find add on I guess (The equation is a linear  ax + b, this part finds b)
        int satis = this.getSatisfied();
        int satisfactionNumber;
        if (satis >80)
            satisfactionNumber = 1;
        else if (satis > 50)
            satisfactionNumber = 2;
        else
            satisfactionNumber = 3;

        // Line set generation
        Random random = new Random();
        int randomNumber = random.nextInt(Constant.TOTAL_SATISFACTION_LINES + 1) ;

        // Line number calculation
        int lineNumber = satisfactionNumber+ ( 3* randomNumber);

        //Read line from file
        String lineContent;

        try (InputStream in = getClass().getResourceAsStream("/text/SatisfactionLines.txt")) {
            if (in == null) {
                return "Satisfaction lines resource not found.";
            }

            List<String> lines = new java.io.BufferedReader(
                    new java.io.InputStreamReader(in)
            ).lines().toList();

            if (lineNumber > 0 && lineNumber <= lines.size()) {
                lineContent = lines.get(lineNumber - 1);
            } else {
                lineContent = "No satisfaction line available.";
            }

        } catch (IOException e) {
            e.printStackTrace();
            lineContent = "Error reading satisfaction lines.";
        }
        return lineContent;
    }

    public int getSatisfied() {
        return satisfied;
    }

    public String customerStr(int i){
        StringBuilder write = new StringBuilder(
                i + ". Customer: " + this.getName() +
                        ", Noodle: " + this.getOrder().getNoodleStr() +
                        ", Ingredients: "
        );
        for (Ingredient ing : this.getOrder().getIngredientList()) {
            write.append(ing).append("-");
        }
        write.deleteCharAt(write.length() - 1);
        write.append(" | ");
        write.append(this.getSatisfied());
        write.append("%");
        return write.toString();
    }
    //put customer data in orderholder.txt
    public void inputCustomer(int i) {
        Path filePath = Path.of("OrderHolder.txt"); // same as History

        try {
            Files.writeString(
                    filePath,
                    customerStr(i) + System.lineSeparator(),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void setGraphic(String graphic) {
        this.graphic = graphic;
    }

    public List<String> getDialogue() {
        return dialogue;
    }
}

