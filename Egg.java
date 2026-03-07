/*
Author: Sophia Xu
Date: 2025-12-31
Version: 1.0
Description: Define egg variable, distinguish it's 'rotten' attribute
*/


public class Egg extends Ingredient {
    private boolean rotten;

    public Egg(int q, int f, boolean r) {
        super(q, f);
        rotten = r;

    }

    public boolean isRotten() {
        return rotten;
    }

    public void setRotten(boolean rotten) {
        this.rotten = rotten;
    }

    public String toString() {
        return "Egg";
    }

}
