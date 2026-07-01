package sk.tuke.kpi.oop.game;

public enum Direction {

    NORTH (0, 1),
    EAST (1, 0),
    SOUTH (0, -1),
    WEST (-1, 0),
    NORTHEAST(1, 1),
    SOUTHEAST(1, -1),
    SOUTHWEST(-1, -1),
    NORTHWEST(-1, 1),
    NONE(0, 0);

    private final int dx;
    private final int dy;
    private float angle;

    Direction(int dx, int dy){
        this.dx = dx;
        this.dy = dy;
    }

    public int getDx() {
        return dx;
    }

    public int getDy() {
        return dy;
    }

    public float getAngle(){
        return angle;
    }

    public static Direction fromAngle(float angle){

            if (angle == 0) {
                return NORTH;
            }
            if (angle == 45) {
                return NORTHWEST;
            }
            if (angle == 90) {
                return WEST;
            }
            if (angle == 135) {
                return SOUTHWEST;
            }
            if (angle == 180) {
                return SOUTH;
            }
            if (angle == 225) {
                return SOUTHEAST;
            }
            if (angle == 270) {
                return EAST;
            }
                return NORTHEAST;
    }

    static {
        NORTH.angle = 0;
        EAST.angle = 270;
        SOUTH.angle = 180;
        WEST.angle = 90;
        NORTHEAST.angle=315;
        SOUTHEAST.angle=225;
        SOUTHWEST.angle=135;
        NORTHWEST.angle=45;
    }

    public Direction combine(Direction other){
        Direction direction =null;
        int newPosX = 0;
        int newPosY = 0;

        if (getDx() !=other.getDx()) {
            newPosX = getDx() + other.getDx();
        }
        else {
            newPosX = getDx();
        }

        if (getDy() != other.getDy()) {
            newPosY = getDy() + other.getDy();
        }
        else {
            newPosY = getDy();
        }



        for (Direction value : Direction.values()) {
            if (value.getDx() == newPosX && value.getDy() == newPosY)
            {
                direction=value;
            }
        }
        return direction;


    }


}
