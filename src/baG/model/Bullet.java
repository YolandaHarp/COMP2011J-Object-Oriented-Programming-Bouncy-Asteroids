package baG.model;

import java.awt.*;

public class Bullet implements Movable, Hittable{

    private int x, y;
    private boolean alive = true;
    private Polygon hitBox;
    private static int bulletCounter = 0;
    private static int BULLET_SPEED;
    private double angle;

    public Bullet(int x, int y, String name,double angle,int speed) {
        this.x = x;
        this.y = y;
        String name1 = name + " " + bulletCounter++;
        setDirection(angle);
        hitBox = newBulletShape();
        BULLET_SPEED=speed;
    }

    public Polygon newBulletShape() {
        int[] relativeAngles = {-90, 0, 90, 180};
        int[] lengths = {2,6,2,2};
        int[] xCoords = new int[4];
        int[] yCoords = new int[4];
        for (int i = 0; i < 4; i++) {
            double radian = Math.toRadians(relativeAngles[i] + angle);
            int newX = (int) (x + lengths[i] * Math.cos(radian));
            int newY = (int) (y + lengths[i] * Math.sin(radian));
            xCoords[i] = newX;
            yCoords[i] = newY;
        }
        return new Polygon(xCoords, yCoords, 4);
    }
    private void setDirection(double angle) {
        this.angle = angle;
    }

    @Override
    public boolean isAlive() {
        return alive;
    }

    @Override
    public int getPoints() {
        return 0;
    }

    @Override
    public boolean isPlayer() {
        return false;
    }

    @Override
    public boolean isHit(Bullet b) {
        if (hitBox.intersects(b.hitBox.getBounds())) {
            alive = false;
            b.alive = false;
        }
        return hitBox.intersects(b.hitBox.getBounds());
    }

    @Override
    public Polygon getHitBox() {
        return hitBox;
    }

    @Override
    public boolean isCrash(Polygon c) {
        return false;
    }

    @Override
    public void move() {
        double radians = Math.toRadians(angle);
        int newX = x + (int) (Math.cos(radians) * BULLET_SPEED);
        int newY = y + (int) (Math.sin(radians) * BULLET_SPEED);
        x = newX;
        y = newY;
        hitBox = newBulletShape();
    }
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
    public void destroy() {
        alive = false;
    }


}
