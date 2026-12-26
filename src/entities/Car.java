package entities;

import java.awt.*;
import java.awt.image.ImageObserver;

public class Car {
    int x, y, w, h;
    int speed;
    Image img;
    int screenW;

    public Car(int x, int y, int w, int speed) {
        screenW = Toolkit.getDefaultToolkit().getScreenSize().width;
        int screenH = Toolkit.getDefaultToolkit().getScreenSize().height;

        this.x = x;
        this.y = y;
        this.w = w;
        this.h = screenH / 12;
        this.speed = speed;
        this.img = Toolkit.getDefaultToolkit().getImage("resources/images/car.png");
    }

    public void draw(Graphics g, ImageObserver obs) {
        if (img.getWidth(obs) > 0) {
            g.drawImage(img, x, y, w, h, obs);
        } else {
            g.setColor(Color.RED);
            g.fillRect(x, y, w, h);
        }
    }

    public void update() {
        x += speed;
        if (x > screenW) {
            x = -w;
        }
        if (x < -w) {
            x = screenW;
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, w, h);
    }
}