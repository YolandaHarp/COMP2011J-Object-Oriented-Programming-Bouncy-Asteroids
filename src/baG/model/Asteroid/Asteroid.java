package baG.model.Asteroid;

import baG.model.*;

import java.awt.*;
import java.util.Random;

public class Asteroid implements Hittable, Movable {
    private boolean alive;
    private double x, y;
    private int[] lengths;
    private AsteroidType type;
    private Polygon hitBox;
    private double amAngle;

    public int aSpeed;
    public Asteroid(double x, double y, AsteroidType type){//have two Asteroid this one is the original
        this.x = x;
        this.y = y;
        this.type = type;
        aSpeed = type.getSpeed();
        Random rand = new Random();
        int ch = rand.nextInt(2);//two choose that avoid the asteroid moves perpendicular to the axis
        if (ch==0){
            this.amAngle=rand.nextDouble(60)+30;
        }else {
            this.amAngle=-rand.nextDouble(60)+30;
        }
        lengths = new int [12];
        for (int i = 0; i < 12; i++){//let the asteroid have various shapes
            lengths[i]=rand.nextInt((type.getUpperBound()-type.getLowerBound()))+type.getLowerBound();
        }
        this.alive = true;
        hitBox =newAsteroidShape();
    }

    public Asteroid(double x, double y, double dir, AsteroidType type) {//this one is the splinters
        this.x = x;
        this.y = y;
        this.type = type;
        aSpeed = type.getSpeed();
        Random rand = new Random();
        amAngle = dir + rand.nextDouble(40) - 20;
        lengths = new int [12];
        for (int i = 0; i < 12; i++){
            lengths[i]=rand.nextInt((type.getUpperBound()-type.getLowerBound()))+type.getLowerBound();
        }
        this.alive = true;
        hitBox =newAsteroidShape();
    }

    public Polygon newAsteroidShape() {//set the hitBox of asteroid
        int[] relativeAngles = {0,30,60,90,120,150,180,210,240,270,300,330};
        int[] xCoords = new int[12];
        int[] yCoords = new int[12];
        for (int i = 0; i < 12; i++) {
            double radian = Math.toRadians(relativeAngles[i]);
            int newX = (int) (x + lengths[i] * Math.cos(radian));
            int newY = (int) (y + lengths[i] * Math.sin(radian));
            xCoords[i] = newX;
            yCoords[i] = newY;
        }
        return new Polygon(xCoords, yCoords, 12);
    }

    public AsteroidType getType() {
        return type;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getAmAngle() {
        return amAngle;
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
        isCollision hitBox1 = new isCollision(b.getHitBox(), hitBox);
        boolean isIntersect = hitBox1.isIntersect();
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
        isCollision hitBox1 = new isCollision(c, hitBox);
        boolean isIntersect = hitBox1.isIntersect();
        if (isIntersect) {
            alive = false;
        }
        return isIntersect;
    }

    @Override
    public void move() {
        double radians = Math.toRadians(amAngle);
        x = (x + (Math.cos(radians) * aSpeed));
        y = (y + (Math.sin(radians) * aSpeed));
        if (x - type.getLowerBound()< 0 ) {//Determine if the AS hit the boundary and achieve a rebound
            amAngle = 180 - amAngle;
        }else if (x + type.getLowerBound()> BouncyAsteroidsGame.SCREEN_WIDTH){
            amAngle = 180 - amAngle;
        }
        if (y-type.getLowerBound()< 0){
            amAngle = - amAngle;
        }else if (y+type.getLowerBound() > BouncyAsteroidsGame.SCREEN_HEIGHT){
            amAngle = - amAngle;
        }
        hitBox = newAsteroidShape();
    }



}
