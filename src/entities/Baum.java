package entities;

import java.awt.*;
import java.awt.image.ImageObserver;

public class Baum {
    int x, y, w, h;
    int speed;
    Image img;
    int screenW, screenH;

    public Baum(int x, int y, int w, int speed) {
        screenW = Toolkit.getDefaultToolkit().getScreenSize().width;
        screenH = Toolkit.getDefaultToolkit().getScreenSize().height;

        this.x = x;
        this.y = y;
        this.w = w;
        this.h = screenH / 10;
        this.speed = speed;
        this.img = Toolkit.getDefaultToolkit().getImage("resources/images/baum.png");
    }

    public void draw(Graphics g, ImageObserver obs) {
        if (img.getWidth(obs) > 0) {
            g.drawImage(img, x, y, w, h, obs);
        } else {
            g.setColor(new Color(139, 69, 19));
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

    public void move() {
        x += speed;
    }

    public int getSpeed() {
        return speed;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, w, h);
    }
}