package core;

import entities.Baum;
import entities.Car;
import entities.Frog;
import world.Map;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel {
    Frog f;
    Map m;
    Baum[] b;
    Car[] cars;
    int test = 0;

    int screenW, screenH;

    public GamePanel() {
        screenW = Toolkit.getDefaultToolkit().getScreenSize().width;
        screenH = Toolkit.getDefaultToolkit().getScreenSize().height;
        setSize(screenW, screenH);

        m = new Map();
        f = new Frog(screenW / 2 - 25, (int) (screenH * 0.72), 50, 50, 40);

        b = new Baum[3];
        b[0] = new Baum(100, 4 * screenH / 10, 220, 3);
        b[1] = new Baum(500, 5 * screenH / 10, 250, -4);
        b[2] = new Baum(800, 6 * screenH / 10, 200, 2);

        cars = new Car[4];
        cars[0] = new Car(100, screenH / 10 + 10, 100, 5);
        cars[1] = new Car(600, screenH / 10 + 10, 100, 5);
        cars[2] = new Car(300, 2 * screenH / 10 + 10, 120, -6);
        cars[3] = new Car(900, 2 * screenH / 10 + 10, 120, -6);

        addKeyListener(f);
        setFocusable(true);
        requestFocus();

        Timer timer = new Timer(16, e -> {
            updateGame();
            repaint();
        });
        timer.start();
    }

    private void updateGame() {
        boolean onBaum = false;
        f.setSpeed(0);

        for (Baum baum : b) {
            baum.update();
            if (baum.getBounds().contains(f.getCenterX(), f.getCenterY())) {
                onBaum = true;
                f.setSpeed(baum.getSpeed());
            }
        }

        for (Car car : cars) {
            car.update();
            if (f.getBounds().intersects(car.getBounds())) {
                f.die();
            }
        }

        f.update();

        int frogMidY = f.getCenterY();
        if (frogMidY > 4 * screenH / 10 && frogMidY < 7 * screenH / 10) {
            if (!onBaum) {
                f.die();
            }
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        m.draw(g);
        for (Baum baum : b) baum.draw(g, this);
        for (Car car : cars) car.draw(g, this);
        f.draw(g, this);
    }
}