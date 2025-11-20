package baG.model;

import baG.display.PlayerListener;

import java.awt.*;

import static baG.model.BouncyAsteroidsGame.ANGLE_INCREMENT;

public class Player implements Hittable{
    private final PlayerListener listener;
    private double x;
    private double y;
    private Polygon hitBox;
    private int weaponCountdown;
    private boolean alive = true;
    public static final int SHIP_SCALE = 3;

    private double angle = -90;
    private boolean invincible;
    private int invincibleTime;


    public Player(PlayerListener listener) {
        this.listener = listener;
        x = (double) BouncyAsteroidsGame.SCREEN_WIDTH / 2;
        y = (double) BouncyAsteroidsGame.SCREEN_HEIGHT / 2;
        hitBox = newShipShape();
        invincible = false;
        invincibleTime = 0;
    }

    public Polygon newShipShape() {
        int[] relativeAngles = {0, 225, 180, 135};
        int[] lengths = {6,6,3,6};
        int[] xCoords = new int[4];
        int[] yCoords = new int[4];
        for (int i = 0; i < 4; i++) {
            double radian = Math.toRadians(relativeAngles[i] + angle);
            int newX = (int) (x + lengths[i] * Player.SHIP_SCALE * Math.cos(radian));
            int newY = (int) (y + lengths[i] * Player.SHIP_SCALE * Math.sin(radian));
            xCoords[i] = newX;
            yCoords[i] = newY;
        }
        return new Polygon(xCoords, yCoords, 4);
    }
    public void resetDestroyed() {//reset the player in the middle of the screen
        alive = true;
        x = (double) BouncyAsteroidsGame.SCREEN_WIDTH / 2;
        y = (double) BouncyAsteroidsGame.SCREEN_HEIGHT / 2;
        hitBox = newShipShape();
    }

    public void move(double x1, double y1) {//move through add x,y
        if (x + x1 < 0) {
            this.x = BouncyAsteroidsGame.SCREEN_WIDTH- 8 * SHIP_SCALE;
        }
        else if (x + x1 >= BouncyAsteroidsGame.SCREEN_WIDTH) {
            this.x = 0;
        }
        else {
            this.x += x1;
        }
        if (y + y1 < 0) {
            this.y = BouncyAsteroidsGame.SCREEN_HEIGHT-8 * SHIP_SCALE;
        }
        else if (y + y1 >= BouncyAsteroidsGame.SCREEN_HEIGHT-8 * SHIP_SCALE) {
            this.y = 0;
        }
        else {
            this.y += y1;
        }
        hitBox = newShipShape();
    }


    public Bullet fire() {
        Bullet b = null;
        if (weaponCountdown == 0) {
            double xOffset = Math.cos(Math.toRadians(angle)) * SHIP_SCALE * 10;
            double yOffset = Math.sin(Math.toRadians(angle)) * SHIP_SCALE * 10;
            b = new Bullet((int) (x + xOffset), (int) (y + yOffset), "Player", angle,10);
        }
        return b;
    }

    public void tick() {//Firing frequency limit
        if (weaponCountdown > 0) {
            weaponCountdown--;
        } else {
            weaponCountdown = 10;
        }
    }

//Changing the angle to achieve rotation
    public void rotateLeft() {
        if (angle>-360){
            angle -= ANGLE_INCREMENT;
        }else{
            angle=0;
            angle -= ANGLE_INCREMENT;
        }

    }

    public void rotateRight() {
        if(angle<360){
            angle += ANGLE_INCREMENT;
        }else {
            angle = 0;
            angle +=ANGLE_INCREMENT;
        }
    }


    public boolean isMovingAhead() {
        return (listener.isPressingUp());
    }

    @Override
    public boolean isAlive() {
        return alive;
    }

    @Override
    public int getPoints() {
        return -100;
    }

    @Override
    public boolean isPlayer() {
        return true;
    }

    @Override
    public boolean isHit(Bullet b) {//if it is hit by bullets
        isCollision isCollision = new isCollision(b.getHitBox(), hitBox);
        boolean isIntersect = isCollision.isIntersect();
        if (isIntersect) {
            alive = false;
        }
        return isIntersect;
    }

    public Polygon getHitBox() {
        return hitBox;
    }

    @Override
    public boolean isCrash(Polygon c) {//if it is crashed by other object
        isCollision isCollision1 = new isCollision(c, hitBox);
        boolean isIntersect = isCollision1.isIntersect();
        if (isIntersect) {
            alive = false;
        }
        return isIntersect;
    }

    public double getAngle() {
        return angle;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void setInvincible(boolean invincible) {
        this.invincible = invincible;
    }

    //find if player is invincible
    public boolean isInvincible() {
        return invincible;
    }

    //get the time of invincible
    public int getInvincibleTime() {
        return invincibleTime;
    }


    public void setInvincibleTime(int invincibleTime) {
        this.invincibleTime = invincibleTime;
    }
}
