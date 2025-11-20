package baG.model;

import java.awt.*;
import java.awt.geom.Area;

public class isCollision {//method to test if the objects collisions
    private Polygon hitBox1;
    private Polygon hitBox2;
    public isCollision(Polygon b1, Polygon b2){
        this.hitBox1 =b1;
        this.hitBox2 =b2;
    }
    public boolean isIntersect(){
        Area area1=new Area(hitBox1);
        Area area2=new Area(hitBox2);
        area1.intersect(area2);//if area1 intersect with area2 means they are collision
        return !area1.isEmpty();
    }
}

