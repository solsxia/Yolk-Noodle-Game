/*
Author: Sophia Xu
Date: 2025-12-31
Version: 1.0
Description: Hold all layouts, re-instantiates layouts, and is the powerhouse running the transitions between panels
*/

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class GUISeq {
    //create final private variables
    private final JPanel container;
    private final CardLayout layout;
    private Timer clock;
    private int timeLeft = 300;
    //create final public variables for panel transitioning
    public static final String START = "START";
    public static final String TUTORIAL = "TUTORIAL";
    public static final String SERVE = "SERVE";
    public static final String COOK1 = "COOK1";
    public static final String COOK2 = "COOK2";
    public static final String AMOUNT = "AMOUNT";
    public static final String GRILLER = "GRILLER";
    public static final String BACTERIA = "BACTERIA";
    public static final String SELECT = "SELECT";
    public static final String HISTORY = "HISTORY";
    //create special panels that get re-instantialized upon triggering show
    private SelectAmount selectAmountScreen = new SelectAmount(this, Constant.seaweed);
    private PorkGriller porkGriller = new PorkGriller(this, (Pork)Constant.pork);
    private TapBacteria bacteriaTapper = new TapBacteria(this, Constant.seaweed);
    private EggSelect eggSelect = new EggSelect(this, Constant.egg);
    private History orderHistory = new History(this, GUISeq.COOK2, false);
    private int musicOn = 50;
    //create order details/components
    private Noodle noodle;
    private List<Ingredient> ingredientList = new ArrayList<>();
    private Order serveOrder;

    public GUISeq() {
        //base
        JFrame frame = new JFrame("GUI Sequence");
        layout = new CardLayout();
        container = new JPanel(layout);

        // screens
        container.add(new StartScreen(this), START);
        container.add(new TutorialScreen(this), TUTORIAL);
        container.add(new ServeScreen(this), SERVE);
        container.add(new CookScreen1(this), COOK1);
        container.add(new CookScreen2(this), COOK2);
        container.add(selectAmountScreen, AMOUNT);
        container.add(porkGriller, GRILLER);
        container.add(bacteriaTapper, BACTERIA);
        container.add(eggSelect, SELECT);
        container.add(orderHistory, HISTORY);

        frame.setContentPane(container);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(Constant.WIDTH, Constant.HEIGHT);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setResizable(false);
        SoundPlayer.playSound("audio/backgroundMusic.wav", musicOn);
        show(START);
    }

    public void show(String screen) {
        layout.show(container, screen);
    }

    public void setNoodle(Noodle n) {
        noodle = n;
    }

    public Noodle getNoodle() {
        return noodle;
    }

    public List<Ingredient> getIngredientList() {
        return ingredientList;
    }

    public void setIngredientList(List<Ingredient> ingredientList) {
        this.ingredientList = ingredientList;
    }

    public void setServeOrder(Order serveOrder) {
        this.serveOrder = serveOrder;
    }

    public Order getServeOrder() {
        return serveOrder;
    }

    //adjust/re-initialize special screens (select amount etc, etc)
    public void setBacteriaTapper(TapBacteria screen) {
        container.remove(bacteriaTapper);
        this.bacteriaTapper = screen;
        container.add(screen, BACTERIA);
        container.revalidate();
        container.repaint();
    }

    public void setEggSelect(EggSelect screen) {
        container.remove(eggSelect);
        this.eggSelect = screen;
        container.add(screen, SELECT);
        container.revalidate();
        container.repaint();
    }

    public void setSelectAmountScreen(SelectAmount screen) {
        container.remove(selectAmountScreen);
        this.selectAmountScreen = (screen);
        container.add(screen, AMOUNT);
        container.revalidate();
        container.repaint();
    }

    public void setPorkGriller(PorkGriller screen) {
        container.remove(porkGriller);
        this.porkGriller = screen;
        container.add(screen, GRILLER);
        container.revalidate();
        container.repaint();
    }
    //Update history method
    public void updateHistory(){
        container.remove(orderHistory);
        orderHistory.refreshHistory();
        container.add(orderHistory, HISTORY);
        this.layout.show(this.container, GUISeq.HISTORY);
        container.revalidate();
        container.repaint();
    }

    // Timer-related methods - grouped together
    public void startTimer() {
        clock = new Timer(1000, _ -> {
            timeLeft--;
            // Update timer display if you have one
            if (timeLeft <= 0) {
                stopTimer();
            }
        });
        clock.start();
    }

    public void stopTimer() {
        if (isTimerRunning()) {
            clock.stop();
            container.remove(orderHistory);
            this.orderHistory = new History(this, HISTORY, true);
            container.add(this.orderHistory, HISTORY);
            this.layout.show(this.container, GUISeq.HISTORY);
            container.revalidate();
            container.repaint();
        }
    }


    public boolean isTimerRunning() {
        return clock != null && clock.isRunning();
    }

    public int getMusicOn() {
        return musicOn;
    }

    public void setMusicOn(int musicOn) {
        this.musicOn = musicOn;
    }
}