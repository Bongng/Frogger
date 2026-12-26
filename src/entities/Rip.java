package entities;

import java.awt.*;
import java.awt.image.ImageObserver;

public class Rip {
    int x;
    int y;
    int w;
    int h;
    Image img;
    long spawnTime;

    public Rip(int x, int y) {
        this.x = x;
        this.y = y;
        w = 50;
        h = 50;
        this.img = Toolkit.getDefaultToolkit().getImage("resources/images/rip.png");
        this.spawnTime = System.currentTimeMillis();
    }

    public boolean isExpired() {
        return System.currentTimeMillis() - spawnTime >= 10000;
    }

    public void draw(Graphics g, ImageObserver obs) {
        g.drawImage(img, x, y, w, h, obs);
    }
}