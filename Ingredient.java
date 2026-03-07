/*
Author: Sophia Xu
Date: 2025-12-31
Version: 1.0
Description: Create ingredient abstract class with traits for all incredients
*/

import javax.imageio.ImageIO;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public abstract class Ingredient{// extends GameObject {

    private int quality;
    private int filling;
    BufferedImage image;
    public Ingredient(int q, int f){
        this.quality = q;
        this.filling = f;
    }

    protected Ingredient() {
    }

    public int getQuality() {
        return quality;
    }

    public void setQuality(int quality) {
        this.quality = quality;
    }

    public int getFilling() {
        return filling;
    }

    public void setFilling(int filling) {
        this.filling = filling;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;          // same reference, instant yes
        if (o == null) return false;         // nothing equals nothing
        return this.getClass() == o.getClass();
    }
    abstract public String toString();
     public void draw(int x, int y, Graphics g){
         image = Assets.image("images/"+this.toString()+".png");
         g.drawImage(image, x, y, null);
     }
}
