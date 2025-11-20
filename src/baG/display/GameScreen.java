package baG.display;

import baG.model.*;
import baG.model.Asteroid.Asteroid;
import baG.model.EnemShip.EnemyShip;

import javax.swing.*;
import java.awt.*;


public class GameScreen extends JPanel {
    private static final long serialVersionUID = -8282302849760730222L;
    private BouncyAsteroidsGame game;
    private PlayerListener playerListener;
    public GameScreen(BouncyAsteroidsGame game){
        this.game = game;
        this.playerListener = new PlayerListener();
        setFocusable(true);
        addKeyListener(playerListener);
    }

    private void drawPlayerShip(Graphics2D gc, Player p) {
        int x = (int) p.getX();
        int y = (int) p.getY();
        int[] relativeAngles = {-90,135,90, 45};
        int[] lengths = {6,6,3,6};
        gc.setColor(Color.MAGENTA);
        int[] xCoords = new int[4];
        int[] yCoords = new int[4];
        for (int i = 0; i < 4; i++) {
            double radian = Math.toRadians(relativeAngles[i]+p.getAngle()+90);

            int newX = x + (int) (lengths[i] * Player.SHIP_SCALE * Math.cos(radian));
            int newY = y + (int) (lengths[i] * Player.SHIP_SCALE * Math.sin(radian));

            xCoords[i] = newX;
            yCoords[i] = newY;
        }
        gc.setColor(Color.WHITE);
        gc.fillPolygon(p.getHitBox());

    }
    private void drawInvincible(Graphics2D gc, Player p){
        gc.setColor(Color.YELLOW);
        float lineWidth = 4.0f;
        gc.setStroke(new BasicStroke(lineWidth));
        gc.drawPolygon(p.getHitBox());
    }

    private void drawTail(Graphics2D gc, Player p) {// draw the special effects when player speed up
        int x = (int) p.getX();
        int y = (int) p.getY();
        int[] relativeAngles = {60,90,120};
        int[] lengths = {4,7,4};
        gc.setColor(Color.PINK);

        int[] xCoords = new int[3];
        int[] yCoords = new int[3];
        for (int i = 0; i < 3; i++) {
            double radian = Math.toRadians(relativeAngles[i] + p.getAngle()+90);

            int newX = x + (int) (lengths[i] * Player.SHIP_SCALE * Math.cos(radian));
            int newY = y + (int) (lengths[i] * Player.SHIP_SCALE * Math.sin(radian));

            xCoords[i] = newX;
            yCoords[i] = newY;
        }
        float lineWidth = 4.0f;
        gc.setStroke(new BasicStroke(lineWidth));
        gc.setColor(Color.yellow);
        gc.drawLine(xCoords[1], yCoords[1], xCoords[2], yCoords[2]);
        gc.drawLine(xCoords[1], yCoords[1], xCoords[0], yCoords[0]);
        gc.setColor(Color.gray);
        gc.fillPolygon(xCoords, yCoords, 3);
    }

    private void drawBullet(Graphics2D gc, Bullet b) {
        gc.setColor(Color.MAGENTA);
        gc.fillPolygon(b.getHitBox());

    }

    private void drawAsteroid(Graphics2D gc, Asteroid a){
        gc.setColor(Color.orange);
        gc.drawPolygon(a.getHitBox());
    }

    private void drawEnemyShip(Graphics2D gc, EnemyShip e){
        int x = (int) e.getX();
        int y = (int) e.getY();
        int[] relativeAngles = {0,30,60,120,150,180,210,240,300,330,0};
        int[] lengths = {6,4,3,3,4,6,4,2,2,4,6};
        int[] xCoords = new int[11];
        int[] yCoords = new int[11];

        for (int i = 0; i < 11; i++) {
            double radian = Math.toRadians(relativeAngles[i]+e.getEmAngle());

            int newX = (int) ( x+ e.type.getSHIP_SCALE()*lengths[i] * Math.cos(radian));
            int newY = (int) ( y+ e.type.getSHIP_SCALE()*lengths[i] * Math.sin(radian));

            xCoords[i] = newX;
            yCoords[i] = newY;
        }
        int[] relativeAngles1 = {-35,-60,-80,-100,-120,-145,-35};
        int[] lengths1 = {3,4,5,5,4,3,3};
        int[] xCoords1 = new int[7];
        int[] yCoords1 = new int[7];
        for (int j = 0; j < 7; j++) {
            double radian = Math.toRadians(relativeAngles1[j]+e.getEmAngle());

            int newX = (int) (x + e.type.getSHIP_SCALE()*lengths1[j] * Math.cos(radian));
            int newY = (int) (y + e.type.getSHIP_SCALE()*lengths1[j] * Math.sin(radian));

            xCoords1[j] = newX;
            yCoords1[j] = newY;
        }

        int[] relativeAngles2 = {-60,-70,-110,-120,-60};
        int[] lengths2 = {2,3,3,2,2};
        int[] xCoords2 = new int[5];
        int[] yCoords2 = new int[5];
        for (int j = 0; j < 5; j++) {
            double radian = Math.toRadians(relativeAngles2[j]+e.getEmAngle());

            int newX = (int) (x + e.type.getSHIP_SCALE()*lengths2[j] * Math.cos(radian));
            int newY = (int) (y + e.type.getSHIP_SCALE()*lengths2[j] * Math.sin(radian));

            xCoords2[j] = newX;
            yCoords2[j] = newY;
        }
        gc.drawPolygon(e.getHitBox());
        gc.setColor(Color.cyan);
        Polygon p2=new Polygon(xCoords1,yCoords1,7);
        gc.fillPolygon(p2);
        gc.setColor(Color.blue);
        Polygon p=new Polygon(xCoords,yCoords,11);
        gc.fillPolygon(p);
        gc.setColor(Color.yellow);
        Polygon p3=new Polygon(xCoords2,yCoords2,5);
        gc.fillPolygon(p3);
// show the box which used to achieve enemyShip's elude
//        gc.setColor(Color.MAGENTA);
//        gc.drawPolygon(e.RUHB());
//        gc.drawPolygon(e.LUHB());
//        gc.drawPolygon(e.RDHB());
//        gc.drawPolygon(e.LDHB());
    }

    protected void paintComponent(Graphics g) {
        if (game != null) {
            Graphics2D g2 = (Graphics2D) g;
            g.setColor(Color.black);
            g.fillRect(0, 0, BouncyAsteroidsGame.SCREEN_WIDTH, BouncyAsteroidsGame.SCREEN_HEIGHT);
            g.setColor(Color.green);
            g.drawString("Lives: " + game.getLives(), 0, 20);
            g.drawString("Score: " + game.getPlayerScore(), 50, 20);
            g.drawString("Level: " + game.getCurrentLevel(),BouncyAsteroidsGame.SCREEN_WIDTH / 2 + 20,20);
            for (EnemyShip enemyShip : game.getEnemyShips()){
                drawEnemyShip(g2,enemyShip);
            }
            for (Bullet bullet : game.getBullets()) {
                drawBullet(g2, bullet);
            }
            drawPlayerShip(g2,game.getShip() );
            for (Asteroid asteroid : game.getAsteroids()){
                drawAsteroid(g2, asteroid);
            }
            if (game.getShip().isInvincible()){//Invincible status highlighting
                drawInvincible(g2,game.getShip());
            }
            if (game.getShip().isMovingAhead()) {
                drawTail(g2, game.getShip());
            }
            if (game.isPaused() && !game.isGameOver()) {
                g.setColor(Color.GREEN);
                g.drawString("Press 'p' to continue ", 256, 256);
            } else if (game.isGameOver()) {
                g.setColor(Color.GREEN);
                g.drawString("Game over ", 480, 256);
            }
        }
    }

}
