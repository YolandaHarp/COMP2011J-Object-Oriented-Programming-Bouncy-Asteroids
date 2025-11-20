package baG.model.Asteroid;

public enum AsteroidType {
    A(80, 63, 50,1), B(50, 30, 100,3), C(20, 10, 200,4);
    private int upperBound;//max_Length of the line connecting the point where the meteorite formed with the center of the meteorite
    private int lowerBound;//min_Length of the line connecting the point where the meteorite formed with the center of the meteorite
    private int score;
    private int speed;
    private AsteroidType(int ub, int lb, int s,int sp) {
        upperBound = ub;
        lowerBound = lb;
        score = s;
        speed = sp;
    }

    public int getUpperBound() {
        return upperBound;
    }

    public int getLowerBound() {
        return lowerBound;
    }

    public int getScore() {
        return score;
    }

    public int getSpeed(){
        return speed;
    }
}
