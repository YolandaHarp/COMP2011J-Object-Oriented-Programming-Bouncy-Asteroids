package baG.model.EnemShip;

public enum EnemyType {//to distinguish enemy type
    A(7, 3, 500), B(4, 7,1000 );

    private final int SHIP_SCALE;
    private final int Speed;
    private final int score;
    private EnemyType(int ss, int sp, int s) {
        SHIP_SCALE = ss;
        Speed = sp;
        score = s;
    }
    public int getSHIP_SCALE() {
        return SHIP_SCALE;
    }

    public int getScore() {
        return score;
    }

    public int getSpeed() {return Speed; }
}
