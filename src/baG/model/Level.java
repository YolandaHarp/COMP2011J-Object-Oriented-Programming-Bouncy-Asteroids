package baG.model;

import baG.model.Asteroid.Asteroid;
import baG.model.Asteroid.AsteroidType;
import baG.model.EnemShip.EnemyShip;
import baG.model.EnemShip.EnemyType;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Level {
    private int upFive;
    private final List<Asteroid> asteroids = new ArrayList<>();
    private final List<EnemyShip> enemyShips = new ArrayList<>();
    private final BouncyAsteroidsGame game;
    private int en;
    private int j=0;
    private double Px=0;
    private double Py=0;
    private final List<Bullet> UEnemyBullets = new ArrayList<>();
    public Level(BouncyAsteroidsGame g, int AsteroidNum,int EnemyShipNum){//this one is for the under five levels
        game = g;
        Random rand = new Random();
        for (int i = 0; i < AsteroidNum; i++) {
            int x = rand.nextInt(BouncyAsteroidsGame.SCREEN_WIDTH-200)+100;
            int y = rand.nextInt(BouncyAsteroidsGame.SCREEN_HEIGHT-200)+100;
            //Limit the location of meteorite generation to avoid direct collisions with airplanes
            if(!((BouncyAsteroidsGame.SCREEN_WIDTH / 2 - 100) <= x && x <= (BouncyAsteroidsGame.SCREEN_WIDTH / 2+ 100))){
                if(!((BouncyAsteroidsGame.SCREEN_HEIGHT / 2 - 100) <= y && y <= (BouncyAsteroidsGame.SCREEN_HEIGHT / 2+ 100))){
                    asteroids.add(new Asteroid(x, y, AsteroidType.A));
                }else {
                    i--;
                }
            }else {
                i--;
            }
        }
        en=EnemyShipNum;

    }
    public Level(BouncyAsteroidsGame g, int AsteroidNum,int EnemyShipNum,int upFive){//more than five
        game = g;
        Random rand = new Random();
        for (int i = 0; i < AsteroidNum; i++) {
            int x = rand.nextInt(BouncyAsteroidsGame.SCREEN_WIDTH-200)+100;
            int y = rand.nextInt(BouncyAsteroidsGame.SCREEN_HEIGHT-200)+100;
            //Limit the location of meteorite generation to avoid direct collisions with airplanes
            if(!((BouncyAsteroidsGame.SCREEN_WIDTH / 2 - 50) <= x && x <= (BouncyAsteroidsGame.SCREEN_WIDTH / 2+ 50))){
                if(!((BouncyAsteroidsGame.SCREEN_HEIGHT / 2 - 50) <= y && y <= (BouncyAsteroidsGame.SCREEN_HEIGHT / 2+ 50))){
                    asteroids.add(new Asteroid(x, y, AsteroidType.A));
                }else {
                    i--;
                }
            }else {
                i--;
            }
        }
        en=EnemyShipNum;
        this.upFive=upFive;
    }
    public void getPlayerDir(Player p){
        Px = p.getX();
        Py = p.getY();
    }

    public void move() {
        getPlayerDirection();
        spawnEnemies();
        removeDestroyedEnemyShips();
        moveEnemyShips();
        destroyAsteroids();
        moveAsteroids();
    }

    private void getPlayerDirection() {
        getPlayerDir(game.getShip());
    }

    private void spawnEnemies() {
        if ((game.getTime()) >=1800 && game.getTime() != 0) {
            Random rand=new Random();
            if ((game.getTime())%150==0){
                if (j<en){
                    int x;
                    int y;
                    int hh=rand.nextInt(4)+1;//Randomly Generated Positions
                    double angle;
                    if (hh==1){
                        x = rand.nextInt(BouncyAsteroidsGame.SCREEN_WIDTH-200)+100;
                        y = 10;
                        angle = rand.nextDouble(40)-70;
                    }else if (hh==2){
                        x = rand.nextInt(BouncyAsteroidsGame.SCREEN_WIDTH-200)+100;
                        y = BouncyAsteroidsGame.SCREEN_HEIGHT-20;
                        angle = rand.nextDouble(40)-250;
                    }else if (hh==3){
                        x = 20;
                        y = rand.nextInt(BouncyAsteroidsGame.SCREEN_HEIGHT-200)+100;
                        angle = rand.nextDouble(40) - 20;
                    }else {
                        x = BouncyAsteroidsGame.SCREEN_WIDTH-20;
                        y = rand.nextInt(BouncyAsteroidsGame.SCREEN_HEIGHT-200)+100;
                        angle = rand.nextDouble(40) - 160;
                    }
                    if (upFive==2){//Determine if a small enemy ship should be added
                        int ch = rand.nextInt(2)+1;
                        if (ch==1){
                            enemyShips.add(new EnemyShip(x,y, EnemyType.B,angle));
                        }else {
                            enemyShips.add(new EnemyShip(x,y,EnemyType.A,angle));
                        }
                    }else {
                        enemyShips.add(new EnemyShip(x,y,EnemyType.A,angle));
                    }
                }
                j=j+1;
            }
        }
    }

    private void removeDestroyedEnemyShips() {
        List<EnemyShip> appear = new ArrayList<>();
        for (EnemyShip e : enemyShips) {
            if (!e.isAlive()) {
                appear.add(e);
            }
        }
        enemyShips.removeAll(appear);
    }

    private void moveEnemyShips() {//Surviving the movement of local airships
        for (EnemyShip e : enemyShips) {
            e.tick();
            Bullet eb = e.fire();
            if (eb != null) {
                UEnemyBullets.add(eb);
            }
            game.enemyShipElude();
            e.move(Px, Py);
        }
    }

    private void destroyAsteroids() {
        List<Asteroid> executed = new ArrayList<>();
        for (Asteroid a : asteroids) {
            if (!a.isAlive()) {//Operation when the asteroid is destroyed
                if (a.getType() == AsteroidType.A) {
                    executed.add(new Asteroid(a.getX(), a.getY(), a.getAmAngle(), AsteroidType.B));
                    executed.add(new Asteroid(a.getX(), a.getY(), a.getAmAngle(), AsteroidType.B));
                } else if (a.getType() == AsteroidType.B) {
                    executed.add(new Asteroid(a.getX(), a.getY(), a.getAmAngle(), AsteroidType.C));
                    executed.add(new Asteroid(a.getX(), a.getY(), a.getAmAngle(), AsteroidType.C));
                }
            }
        }
        asteroids.addAll(executed);
        executed = new ArrayList<>();
        for (Asteroid a : asteroids) {
            if (!a.isAlive()) {
                executed.add(a);
            }
        }
        asteroids.removeAll(executed);
    }

    private void moveAsteroids() {
        for (Asteroid a : asteroids) {
            a.move();
        }
    }

    public List<Bullet> getEnemyBullets() {
        List<Bullet> enemyBullets = new ArrayList<>(UEnemyBullets);
        UEnemyBullets.clear();
        return enemyBullets;
    }

    public List<Asteroid> getAsteroids() {
        return asteroids;
    }

    public List<EnemyShip> getEnemyShips(){
        return enemyShips;
    }


    //Separate calculations for object collisions, bullet collisions
    public List<Hittable> getHittable() {
        List<Hittable> targets = new ArrayList<>();
        targets.addAll(asteroids);
        targets.addAll(enemyShips);
        return targets;
    }
    public List<Hittable> getObstacle(){
        List<Hittable> obstacle = new ArrayList<>();
        obstacle.addAll(asteroids);
        return obstacle;
    }
    public List<Hittable> getEnemy(){
        List<Hittable> enemy = new ArrayList<>();
        enemy.addAll(enemyShips);
        return enemy;
    }
    public List<Hittable> getHit_Asteroids(){
        List<Hittable> asteroid = new ArrayList<>();
        asteroid.addAll(asteroids);
        return asteroid;
    }

}
