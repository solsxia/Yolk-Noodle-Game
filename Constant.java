/*
Author: Sophia Xu
Date: 2025-12-31
Version: 1.0
Description: Store public constant variables to use throughout project
*/

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

final class Constant{
    public static final int WIDTH = 800;
    public static final int HEIGHT = 600;
    public static final Color BEIGE = new Color(246, 227, 203, 255);
    public static final Color BROWN = new Color(101, 67, 33);
    public static final Color LIGHT_YELLOW = new Color(255, 255, 175);
    public static final int TOTAL_SATISFACTION_LINES = 7;
    public static final Seaweed seaweed = new Seaweed(5, 2);
    public static final Ingredient shrimpBalls = new ShrimpBalls(5, 4);
    public static final Ingredient egg = new Egg(5, 3, false);
    public static final Ingredient pork = new Pork(5, 4, 5);
    public static final Order udonEgg = new Order(Noodle.UDON,List.of(egg));
    public static final Order eggNSeaweedSeaweed = new Order(Noodle.EGG_NOODLES,List.of(seaweed, seaweed));
    public static final Order eggNPorkEgg = new Order(Noodle.EGG_NOODLES,List.of(pork,egg));
    public static final Order riceNShrimpSeaweed = new Order(Noodle.RICE_NOODLES,List.of(shrimpBalls, seaweed));
    public static final Order riceNEggEggWeed = new Order(Noodle.RICE_NOODLES,List.of(egg, egg, seaweed));
    public static final Order riceNEggEgg = new Order(Noodle.RICE_NOODLES,List.of(egg, egg));
    public static final Order udonPorkPork = new Order(Noodle.UDON,List.of(pork,pork));
    public static final Order eggNPorkEggSeaweed = new Order(Noodle.EGG_NOODLES,List.of(pork,egg,seaweed));
    public static final Order eggNPorkPorkSeaweed = new Order(Noodle.EGG_NOODLES,List.of(pork,pork,seaweed));
    public static final Order eggNShrimpShrimpEgg = new Order(Noodle.EGG_NOODLES,List.of(shrimpBalls,shrimpBalls,egg));
    public static final ArrayList<Order> allOrders = new ArrayList<>(List.of(udonEgg, riceNEggEgg, eggNSeaweedSeaweed, eggNPorkEgg, riceNShrimpSeaweed, riceNEggEggWeed, udonPorkPork, eggNPorkEggSeaweed, eggNPorkPorkSeaweed, eggNShrimpShrimpEgg));
    public static final String[] customerNames = {"Emma", "Hansol", "Remi", "Leric", "Xueyun", "Spooks", "Eron", "Ank", "Ms Lee", "Lotin"};
    private Constant(){}
}
