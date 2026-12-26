package entities;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.ImageObserver;
import java.util.ArrayList;

public class Frog implements KeyListener {
    int x, y, w, h;
    int startX, startY;
    Image img;
    int speed;
    boolean left, right, up, down;
    int screenW, screenH;
    ArrayList<Rip> rips;
    int speed2;

    public Frog(int x, int y, int w, int h, int speed) {
        this.x = x;
        this.y = y;
        this.startX = x;
        this.startY = y;
        this.w = w;
        this.h = h;
        this.img = Toolkit.getDefaultToolkit().getImage("resources/images/frog.png");
        this.speed = speed;
        up = true;
        screenW = Toolkit.getDefaultToolkit().getScreenSize().width;
        screenH = Toolkit.getDefaultToolkit().getScreenSize().height;
        rips = new ArrayList<>();
        speed2 = 0;
    }

    public void draw(Graphics g, ImageObserver obs) {
        for (Rip rip : rips) {
            rip.draw(g, obs);
        }

        Graphics2D g2 = (Graphics2D) g;

        if (up) {
            g.drawImage(img, x, y, w, h, obs);
        } else if (down) {
            g2.rotate(Math.toRadians(180), x + w / 2.0, y + h / 2.0);
            g2.drawImage(img, x, y, w, h, obs);
            g2.rotate(Math.toRadians(-180), x + w / 2.0, y + h / 2.0);
        } else if (left) {
            g2.rotate(Math.toRadians(-90), x + w / 2.0, y + h / 2.0);
            g2.drawImage(img, x, y, w, h, obs);
            g2.rotate(Math.toRadians(90), x + w / 2.0, y + h / 2.0);
        } else if (right) {
            g2.rotate(Math.toRadians(90), x + w / 2.0, y + h / 2.0);
            g2.drawImage(img, x, y, w, h, obs);
            g2.rotate(Math.toRadians(-90), x + w / 2.0, y + h / 2.0);
        }
    }

    public void update() {
        rips.removeIf(Rip::isExpired);
        holdFrogIn();
        move();
    }

    public void moveUp() {
        // Wenn der Frosch schon ganz oben ist (y == 0),
        // dann wird er erst beim nächsten Klick nach oben zurückgesetzt
        if (y <= 0) {
            resetPosition();
            return;
        }

        y -= speed;
        // Verhindert, dass er in einem Sprung über die 0 hinausschießt
        if (y < 0) {
            y = 0;
        }

        up = true;
        down = left = right = false;
    }

    public void holdFrogIn() {
        if (x > screenW - w) x = screenW - w;
        if (x < 0) x = 0;
        if (y > screenH - 3 * h) y = screenH - 3 * h;
        // Oben festhalten, falls irgendwas anderes y unter 0 schiebt
        if (y < 0) y = 0;
    }

    public void resetPosition() {
        x = startX;
        y = startY;
        speed2 = 0;
        up = true;
        down = left = right = false;
    }

    public void die() {
        rips.add(new Rip(x, y));
        resetPosition();
    }

    public void moveLeft() {
        x -= speed;
        left = true; right = up = down = false;
    }

    public void moveRight() {
        x += speed;
        right = true; left = up = down = false;
    }

    public void moveDown() {
        y += speed;
        down = true; up = left = right = false;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_A || code == KeyEvent.VK_LEFT) moveLeft();
        if (code == KeyEvent.VK_D || code == KeyEvent.VK_RIGHT) moveRight();
        if (code == KeyEvent.VK_W || code == KeyEvent.VK_UP) moveUp();
        if (code == KeyEvent.VK_S || code == KeyEvent.VK_DOWN) moveDown();
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    public boolean nextLevel() {
        return y < 0;
    }

    public void move() {
        x += speed2;
    }

    public void setSpeed(int speed) {
        this.speed2 = speed;
    }

    public int getCenterY() {
        return y + h / 2;
    }

    public int getCenterX() {
        return x + w / 2;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, w, h);
    }
}