/*
Author: Sophia Xu
Date: 2025-12-31
Version: 1.0
Description: Pork ingredient handling of cook
*/

public class Pork extends Ingredient{
    int cooked;
    public Pork(int q, int f, int c){
        super(q, f);
        cooked = c;
    }
    public int getCooked() {
        return cooked;
    }

    public void setCooked(int cooked) {
        this.cooked = cooked;
    }

    @Override
    public String toString() {
        return "Pork";
    }
}
