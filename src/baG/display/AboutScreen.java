package baG.display;

import baG.model.BouncyAsteroidsGame;

import javax.swing.*;
import java.awt.*;

public class AboutScreen extends JPanel{

    public void paintComponent(Graphics g) {
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, BouncyAsteroidsGame.SCREEN_WIDTH, BouncyAsteroidsGame.SCREEN_HEIGHT);
        g.setColor(Color.green);
        drawString(g, "Bouncy Asteroids Controls", new Rectangle(0, 0, BouncyAsteroidsGame.SCREEN_WIDTH, 64), 36);
        g.drawString("Anticlockwise rotation", 1 * BouncyAsteroidsGame.SCREEN_WIDTH / 6, 96 + 0 * 32);
        g.drawString("left arrow", 4 * BouncyAsteroidsGame.SCREEN_WIDTH / 6, 96 + 0 * 32);
        g.drawString("Clockwise rotation", 1 * BouncyAsteroidsGame.SCREEN_WIDTH / 6, 96 + 1 * 32);
        g.drawString("right arrow", 4 * BouncyAsteroidsGame.SCREEN_WIDTH / 6, 96 + 1 * 32);
        g.drawString("Fire", 1 * BouncyAsteroidsGame.SCREEN_WIDTH / 6, 96 + 2 * 32);
        g.drawString("space bar", 4 * BouncyAsteroidsGame.SCREEN_WIDTH / 6, 96 + 2 * 32);
        g.drawString("Play/Pause", 1 * BouncyAsteroidsGame.SCREEN_WIDTH / 6, 96 + 3 * 32);
        g.drawString("p", 4 * BouncyAsteroidsGame.SCREEN_WIDTH / 6, 96 + 3 * 32);
        drawString(g, "Press 'M' to return to the Main Menu", new Rectangle(0, 416, BouncyAsteroidsGame.SCREEN_WIDTH, 96), 24);
    }

    private void drawString(Graphics g, String text, Rectangle rect, int size) {
        Graphics2D g2d = (Graphics2D) g.create();

        Font font = new Font("Arial", Font.BOLD, size);
        g2d.setFont(font);
        FontMetrics metrics = g2d.getFontMetrics();
        int x = rect.x + (rect.width - metrics.stringWidth(text)) / 2;
        int y = rect.y + ((rect.height - metrics.getHeight()) / 2) + metrics.getAscent();

        g2d.setColor(Color.GREEN);
        g2d.drawString(text, x, y);
    }

}
