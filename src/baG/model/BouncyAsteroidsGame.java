package baG.model;

import baG.display.PlayerListener;
import baG.model.Asteroid.Asteroid;
import baG.model.EnemShip.EnemyShip;
import ucd.comp2011j.engine.Game;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class BouncyAsteroidsGame implements Game {
    public static final int SCREEN_WIDTH = 1280;
    public static final int SCREEN_HEIGHT = 720;
    private static final Rectangle SCREEN_BOUNDS = new Rectangle(0, 0, SCREEN_WIDTH, SCREEN_HEIGHT);
    public static final double ANGLE_INCREMENT = 6 ;
    private int playerLives;
    private int playerScore;
    private boolean pause = true;
    private List<Bullet> playerBullets;
    private List<Bullet> enemyBullets;
    private ArrayList<Hittable> targets;
    private ArrayList<Hittable> obstacle;
    private ArrayList<Hittable> enemy;
    private ArrayList<Hittable> asteroid;
    private final PlayerListener listener;
    private Player player;
    private List<Level> levels;
    private int currentLevel = 1;

    private static final int MAX_SPEED = 6;
    public int time=0;
    private int k = 1;

    private double xSpeed = 0; // Speed in X direction
    private double ySpeed = 0; // Speed in Y direction
    public BouncyAsteroidsGame(PlayerListener listener) {
        this.listener = listener;
        startNewGame();
    }

    private void movePlayer() {
        double acceleration = 0.1;//acceleration of speed up

        if (listener.hasPressedFire()) {
            Bullet b = player.fire();
            if (b != null) {
                playerBullets.add(b);
                listener.resetFire();
            }
        }

        if (listener.isPressingLeft()) {
            player.rotateLeft();
        } else if (listener.isPressingRight()) {
            player.rotateRight();
        }

        // Calculate heading direction based on ship's angle
        double radians = Math.toRadians(player.getAngle());

        double headingX = Math.cos(radians);
        double headingY = Math.sin(radians);

        if (listener.isPressingUp()) {
            // Update speed based on the heading direction
            xSpeed += acceleration * headingX;
            ySpeed += acceleration * headingY;

            // Limit the speed to the maximum value
            double speed = Math.sqrt(xSpeed * xSpeed + ySpeed * ySpeed);
            if (speed >= MAX_SPEED) {
                double ratio = MAX_SPEED / speed;
                xSpeed *= ratio;
                ySpeed *= ratio;
            }
        }

        // Update player's position based on the calculated speeds
        player.move(xSpeed, ySpeed);
    }

    private void playerBullets() {
        List<Bullet> remove = new ArrayList<>();
        for (Bullet bullet : playerBullets) {
            bullet.move();
            if (!bullet.isAlive() || !SCREEN_BOUNDS.contains(bullet.getHitBox().getBounds())) {
                remove.add(bullet);
                continue;
            }
            for (Hittable target : targets) {
                if (target != bullet && target.isHit(bullet)) {
                    remove.add(bullet);
                    playerScore += target.getPoints();
                    break;
                }
            }
        }
        playerBullets.removeAll(remove);
    }

    private void enemyBullets() {
        List<Bullet> eb;
        eb= levels.get(currentLevel).getEnemyBullets();
        if (eb != null) {
            enemyBullets.addAll(eb);
        }
        List<Bullet> remove = new ArrayList<>();
        for (Bullet bullet : enemyBullets) {
            bullet.move();
            if (!bullet.isAlive() || !SCREEN_BOUNDS.contains(bullet.getHitBox().getBounds())) {
                remove.add(bullet);
                continue;
            }
            if (player.isHit(bullet)){//The effect when a player is hit
                playerLives=playerLives-1;
                player.setInvincible(true);//activate invincibility time
                player.setInvincibleTime(180);//Invincibility duration 3s
            }
            for (Hittable obstacle : obstacle) {
                if (obstacle != bullet && obstacle.isHit(bullet)) {
                    remove.add(bullet);
                    break;
                }
            }
        }
        enemyBullets.removeAll(remove);
    }

    private void Crash(){//Determining the direct collision of objects
        for (Hittable enemy : enemy){//Operation when there is an enemy
            if (enemy!=null){
                for (Hittable a : asteroid){//Determining whether a collision with an asteroid
                    enemy.isCrash(a.getHitBox());
                }
                if (!player.isInvincible()){
                    if (enemy.isCrash(player.getHitBox())){//Effect after collision with a player
                        playerLives=playerLives-1;
                        player.setInvincible(true);
                        player.setInvincibleTime(180);
                    }
                }
            }
        }
        for (Hittable a : asteroid){
            if (!player.isInvincible()){
                if (a.isCrash(player.getHitBox())){
                    playerLives=playerLives-1;
                    player.setInvincible(true);
                    player.setInvincibleTime(180);
                }
            }
        }
    }

    public void enemyShipElude(){//Dodge judgment of enemy ships
        for (EnemyShip e : levels.get(currentLevel).getEnemyShips()) {
            double angle = e.getEmAngle();
            for (Hittable obstacle : obstacle){
                isCollision isCollision1 = new isCollision(obstacle.getHitBox(),e.luDetection());
                isCollision isCollision2 = new isCollision(obstacle.getHitBox(),e.ruDetection());
                isCollision isCollision3 = new isCollision(obstacle.getHitBox(),e.ldDetection());
                isCollision isCollision4 = new isCollision(obstacle.getHitBox(),e.rdDetection());
                if (isCollision1.isIntersect()){
                    angle=angle-20;
                }
                if (isCollision2.isIntersect()){
                    angle=angle+20;
                }
                if (isCollision3.isIntersect()){
                    angle=angle+20;
                }
                if (isCollision4.isIntersect()){
                    angle=angle-20;
                }
            }
            e.setEmAngle(angle);
        }
    }



    @Override
    public int getPlayerScore() {
        return playerScore;
    }

    @Override
    public int getLives() {

        if (getPlayerScore()>10000*k){//Whenever a player earns 10,000 points,player lives+1
            playerLives++;
            k++;
        }
        return playerLives;
    }

    @Override
    public void updateGame() {
        if (!isPaused()){
            if (player.isInvincible()) {
                int invincibleTime = player.getInvincibleTime();
                if (invincibleTime > 0) {//when player have invincible time each frame -1
                    player.setInvincibleTime(invincibleTime - 1);
                } else {
                    player.setInvincible(false);
                }
            }
            enemy.clear();
            enemy.addAll(levels.get(currentLevel).getEnemy());
            asteroid.clear();
            asteroid.addAll(levels.get(currentLevel).getHit_Asteroids());
            Crash();
            player.tick();
            targets.clear();
            targets.addAll(levels.get(currentLevel).getHittable());
            enemyBullets();
            playerBullets();
            obstacle.clear();
            obstacle.addAll(levels.get(currentLevel).getObstacle());
            levels.get(currentLevel).move();
            movePlayer();
            if (asteroid.isEmpty()) {
                moveToNextLevel();
            }
        }
        time+=1;
    }

    @Override
    public boolean isPaused() {
        return pause;
    }

    @Override
    public void checkForPause() {
        if (listener.hasPressedPause()) {
            pause = !pause;
            listener.resetPause();
        }
    }

    @Override
    public void startNewGame() {
        currentLevel=1;
        pause=true;
        player = new Player(listener);
        time=0;
        xSpeed=0;
        ySpeed=0;
        targets = new ArrayList<Hittable>();
        obstacle = new ArrayList<Hittable>();
        enemy = new ArrayList<Hittable>();
        asteroid = new ArrayList<Hittable>();
        playerLives = 3;
        playerScore = 0;
        playerBullets = new ArrayList<Bullet>();
        enemyBullets = new ArrayList<Bullet>();
        levels = new ArrayList<>();
        levels.add(new Level(this, 0, 0));
        player.setInvincible(true);
        player.setInvincibleTime(180);
        levels.add(new Level(this, 1, 3));
    }

    @Override
    public boolean isLevelFinished() {//no level limit
        return false;
    }

    @Override
    public boolean isPlayerAlive() {
        return player.isAlive();
    }

    @Override
    public void resetDestroyedPlayer() {
        player.resetDestroyed();
        playerBullets = new ArrayList<Bullet>();
        enemyBullets = new ArrayList<Bullet>();
    }
    @Override
    public void moveToNextLevel() {
        time=0;
        xSpeed=0;
        ySpeed=0;
        player.setInvincible(true);
        player.setInvincibleTime(180);
        pause = true;
        currentLevel++;
        // Increase asteroid count for the next level
        int asteroidCount = currentLevel;
        // Add small enemy ship type after level 5
        if (currentLevel > 5) {
            levels.add(new Level(this, asteroidCount, 5 + currentLevel, 2)) ;//upper five marking
        } else {
            levels.add(new Level(this, asteroidCount, 3 + currentLevel));
        }
        player.resetDestroyed();
        playerBullets = new ArrayList<>();
        enemyBullets = new ArrayList<>();
    }

    @Override
    public boolean isGameOver() {
        return !(playerLives > 0);
    }

    @Override
    public int getScreenWidth() {
        return SCREEN_WIDTH;
    }

    @Override
    public int getScreenHeight() {
        return SCREEN_HEIGHT;
    }

    public List<Bullet> getBullets() {
        ArrayList<Bullet> bullets = new ArrayList<Bullet>();
        bullets.addAll(playerBullets);
        bullets.addAll(enemyBullets);
        return bullets;
    }

    public List<EnemyShip> getEnemyShips() {
        return levels.get(currentLevel).getEnemyShips();
    }

    public Player getShip() {
        return player;
    }

    public int getTime(){
        return time;
    }

    public List<Asteroid> getAsteroids(){
        return levels.get(currentLevel).getAsteroids();
    }

    public int getCurrentLevel() {
        return currentLevel;
    }
}
