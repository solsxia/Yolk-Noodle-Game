/*
Author: Sophia Xu
Date: 2025-12-31
Version: 1.0
Description: Handles order as well as components and such (fused with bowl)
*/
import java.util.List;

public class Order{
    Noodle noodle;
    List<Ingredient> ingredientList;
    public Order(int noodle, List<Ingredient> ingredients){
        this.noodle = new Noodle(noodle);
        ingredientList = ingredients;
    }

    public Order(Noodle n, List<Ingredient> ingredients) {
        this.noodle = n;
        ingredientList = ingredients;
    }

    public List<Ingredient> getIngredientList(){
        return this.ingredientList;
    }
    public String pathString(){
        String returnString = "text/" + this.getNoodle().toString(true);
        for (Ingredient i: this.getIngredientList()){
            returnString = returnString + i.toString();
        }
        returnString= returnString+".txt";
        return returnString;
    }
    public Noodle getNoodle() {
        return this.noodle;
    }
    public String getNoodleStr(){
        return this.noodle.toString();
    }
    public int orderScore(Order order) {
        int returnInt = 100;
        int missingIng = 0;
        int extraIng = 0;
        int rottenEgg = 0;
        int porkCooked = 0;

        List<Ingredient> orderL = order.getIngredientList();
        int sum = 0;
        int fillSum = 0;

        // First, safely calculate sums for the order ingredients
        if (orderL != null) {
            for (Ingredient ing : orderL) {
                sum = sum + ing.getQuality();
                fillSum = fillSum + ing.getFilling();
                if (this.ingredientList == null || !this.ingredientList.contains(ing)) {
                    missingIng++;
                }
            }
        }

        int sumBowl = 0;
        int bowlIngCount = 0;

        // Safely calculate sums for bowl ingredients
        if (this.ingredientList != null) {
            for (Ingredient ing : this.ingredientList) {
                sumBowl = sumBowl + ing.getQuality();
                bowlIngCount++;
                fillSum = fillSum - ing.getFilling();

                if (orderL == null || !orderL.contains(ing)) {
                    extraIng++;
                }

                if (ing instanceof Egg) {
                    if (((Egg) ing).isRotten()) {
                        rottenEgg++;
                    }
                }
                if (ing instanceof Pork) {
                    porkCooked = ((Pork) ing).getCooked() - 5;
                }
            }
        }

        if (order.getNoodle() != null && this.getNoodle() != null) {
            if (!order.getNoodle().equals(this.getNoodle())) {
                returnInt = returnInt - 10;
            }
        } else if (order.getNoodle() == null && this.getNoodle() != null) {
            returnInt = returnInt - 10;
        } else if (order.getNoodle() != null && this.getNoodle() == null) {
            returnInt = returnInt - 10;
        }

        // Filling check - fixed to handle negative values
        if (Math.abs(fillSum) > 10) {
            returnInt = returnInt - 20;
        }


        // Only compare if both lists have ingredients
        if (orderL != null && !orderL.isEmpty() && this.ingredientList != null && !this.ingredientList.isEmpty()) {
            int orderAvgQuality = sum / orderL.size(); // Safe: orderL.size() > 0
            int bowlAvgQuality = sumBowl / this.ingredientList.size(); // Safe: this.ingredientList.size() > 0

            if (bowlAvgQuality < orderAvgQuality) {
                // Apply stronger penalty for poor quality
                returnInt = (int) (returnInt * 0.85);
            }
        } else if ((orderL != null && !orderL.isEmpty()) && (this.ingredientList == null || this.ingredientList.isEmpty())) {
            // Order has ingredients but bowl is empty - very strong penalty
            returnInt = returnInt - 50;
        }

        // Apply penalties with stronger weights to get below 50
        int penalty = (5 * extraIng) + (8 * missingIng) + Math.abs(porkCooked) + (12 * rottenEgg);
        returnInt = returnInt - penalty;

        //Ensure score is not negative
        if (returnInt < 0) returnInt = 0;


        return returnInt;
    }
}
