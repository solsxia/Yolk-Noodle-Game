/*
Author: Sophia Xu
Date: 2025-12-31
Version: 1.0
Description: Handle noodle typing and functions
*/

public class Noodle {
    private int type;
    //universal noodle type variables
    final static int RICE_NOODLES = 1;
    final static int EGG_NOODLES = 2;
    final static int UDON = 3;
    public Noodle(int type){
        if (type>=3){
            this.type = UDON;
        }
        else if (2<=type){
            this.type = EGG_NOODLES;
        }
        else{
            this.type = RICE_NOODLES;
        }
    }

    public void setType(int type) {
        this.type = type;
    }

    public String toString(){
        String returnStr = "";
        if (this.type == UDON){
            returnStr = "Udon";
        }
        else if (this.type == EGG_NOODLES){
            returnStr = "Egg Noodles";
        }
        else {
            returnStr = "Rice Noodles";
        }
        return returnStr;
    }
    public String toString(boolean ignored) {

        String returnStr;
        if (this.type == UDON) {
            returnStr = "Udon";
        } else if (this.type == EGG_NOODLES) {
            returnStr = "EggN";
        } else {
            returnStr = "RiceN";
        }
        return returnStr;
    }
}
