package baG.model.EnemShip;

import baG.model.*;

import java.awt.*;
import java.util.Random;

public class EnemyShip implements Hittable {
    private double acAngle;
    private double emAngle;
    private Polygon hitBox;
    private boolean alive;
    private double x, y;
    public EnemyType type;
    private Random rand;
    public static final int SHIP_SCALE = 2;
    private int eSpeed;
    private int weaponCountdown;

    public EnemyShip(double x, double y, EnemyType type, double angle){
        this.x = x;
        this.y = y;
        this.type = type;
        eSpeed = type.getSpeed();

        emAngle = angle;
        this.alive = true;
        hitBox = newEnemyShape();

    }
    public void setEmAngle(double angle){
        this.emAngle=angle;
    }

    public Polygon newEnemyShape() {
        int[] relativeAngles = {0,30,60,120,150,180,210,215,240,260,280,300,325,330,0};
        int[] lengths = {6,4,3,3,4,6,4,3,4,5,5,4,3,4,6};
        int[] xCords = new int[15];
        int[] yCords = new int[15];
        for (int i = 0; i < 15; i++) {
            double radian = Math.toRadians(relativeAngles[i]+emAngle);
            int newX = (int) (x + type.getSHIP_SCALE()*lengths[i] * Math.cos(radian));
            int newY = (int) (y + type.getSHIP_SCALE()*lengths[i] * Math.sin(radian));
            xCords[i] = newX;
            yCords[i] = newY;
        }
        return new Polygon(xCords,yCords,15);
    }

    public Polygon ruDetection(){//upper right detection
        int[] relativeAngles = {0,-45,-90,0,0};
        int[] lengths = {20,20,20,0,20};
        int[] xCords = new int[15];
        int[] yCords = new int[15];
        for (int i = 0; i < 5; i++) {
            double radian = Math.toRadians(relativeAngles[i]+emAngle);
            int newX = (int) (x + type.getSHIP_SCALE()*lengths[i] * Math.cos(radian));
            int newY = (int) (y + type.getSHIP_SCALE()*lengths[i] * Math.sin(radian));
            xCords[i] = newX;
            yCords[i] = newY;
        }
        return new Polygon(xCords,yCords,5);
    }

    public Polygon rdDetection(){//lower right detection
        int[] relativeAngles = {0,45,90,0,0};
        int[] lengths = {20,20,20,0,20};
        int[] xCords = new int[15];
        int[] yCords = new int[15];
        for (int i = 0; i < 5; i++) {
            double radian = Math.toRadians(relativeAngles[i]+emAngle);
            int newX = (int) (x + type.getSHIP_SCALE()*lengths[i] * Math.cos(radian));
            int newY = (int) (y + type.getSHIP_SCALE()*lengths[i] * Math.sin(radian));

            xCords[i] = newX;
            yCords[i] = newY;
        }


        return new Polygon(xCords,yCords,5);
    }

    public Polygon luDetection(){//upper left detection
        int[] relativeAngles = {-180,-135,-90,0,0};
        int[] lengths = {20,20,20,0,20};
        int[] xCords = new int[15];
        int[] yCords = new int[15];
        for (int i = 0; i < 5; i++) {
            double radian = Math.toRadians(relativeAngles[i]+emAngle);
            int newX = (int) (x + type.getSHIP_SCALE()*lengths[i] * Math.cos(radian));
            int newY = (int) (y + type.getSHIP_SCALE()*lengths[i] * Math.sin(radian));
            xCords[i] = newX;
            yCords[i] = newY;
        }
        return new Polygon(xCords,yCords,5);
    }

    public Polygon ldDetection(){//lower left detection
        int[] relativeAngles = {180,135,90,0,0};
        int[] lengths = {20,20,20,0,20};
        int[] xCords = new int[15];
        int[] yCords = new int[15];
        for (int i = 0; i < 5; i++) {
            double radian = Math.toRadians(relativeAngles[i]+emAngle);
            int newX = (int) (x + type.getSHIP_SCALE()*lengths[i] * Math.cos(radian));
            int newY = (int) (y + type.getSHIP_SCALE()*lengths[i] * Math.sin(radian));
            xCords[i] = newX;
            yCords[i] = newY;
        }
        return new Polygon(xCords,yCords,5);
    }

    public Bullet fire() {//Firing frequency limit
        Bullet eb = null;
        if (weaponCountdown == 0) {
            double xOffset = Math.cos(Math.toRadians(emAngle)) * SHIP_SCALE * 10;
            double yOffset = Math.sin(Math.toRadians(emAngle)) * SHIP_SCALE * 10;
            if (type.getSpeed()==7){
                eb = new Bullet((int) (x + xOffset), (int) (y + yOffset), "EnemyShip", acAngle,10);
            }else {
                eb = new Bullet((int) (x + xOffset), (int) (y + yOffset), "EnemyShip", acAngle,8);
            }
        }
        return eb;
    }
    public void tick() {
        if (type.getSpeed()==7){//Determining enemy Size by Velocity
            if (weaponCountdown > 0) {
                weaponCountdown--;
            } else {
                weaponCountdown = 30;
            }
        }else {
            if (weaponCountdown > 0) {
                weaponCountdown--;
            } else {
                weaponCountdown = 60;
            }
        }
    }

    public void move(double Px,double Py) {
        double incAngle = Math.atan2(Py - y, Px - x);
        acAngle = Math.toDegrees(incAngle);//Calculate the angle to the player
        double radians = Math.toRadians(emAngle);
        if (x  < 0) {// cross an edge of the screen they would reappear on the opposite side
            this.x = BouncyAsteroidsGame.SCREEN_WIDTH- 8 * SHIP_SCALE;
        }
        else if (x  >= BouncyAsteroidsGame.SCREEN_WIDTH) {
            this.x = 0;
        }
        if (y < 0) {
            this.y = BouncyAsteroidsGame.SCREEN_HEIGHT-8 * SHIP_SCALE;
        }
        else if (y  >= BouncyAsteroidsGame.SCREEN_HEIGHT-8 * SHIP_SCALE) {
            this.y = 0;
        }
        x = (x + (Math.cos(radians) * eSpeed));
        y = (y + (Math.sin(radians) * eSpeed));
        hitBox = newEnemyShape();
    }

    @Override
    public boolean isAlive() {
        return alive;
    }

    @Override
    public int getPoints() {
        return type.getScore();
    }

    @Override
    public boolean isPlayer() {
        return false;
    }

    @Override
    public boolean isHit(Bullet b) {
        isCollision isCollision1 = new isCollision(b.getHitBox(), hitBox);
        boolean isIntersect = isCollision1.isIntersect();
        if (isIntersect) {
            alive = false;
        }
        return isIntersect;
    }

    @Override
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


    public double getEmAngle(){
        return emAngle;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}
