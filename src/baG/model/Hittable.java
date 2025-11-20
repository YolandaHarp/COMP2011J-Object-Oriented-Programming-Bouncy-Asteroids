package baG.model;

import java.awt.*;

public interface Hittable {
    public boolean isAlive();
    public int getPoints();
    public boolean isPlayer();
    public boolean isHit(Bullet b);
    public Polygon getHitBox();
    public boolean isCrash(Polygon c);//Used to determine object collision
}
