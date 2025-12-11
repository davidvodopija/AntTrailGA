package hr.fer.zemris.optjava.dz13.model;

public enum AntDirection {
    NORTH(0, -1),
    EAST(1, 0),
    SOUTH(0, 1),
    WEST(-1, 0);

    private final int dx, dy;
    private AntDirection left, right;

    static {
        EAST.right = SOUTH;
        SOUTH.right = WEST;
        WEST.right = NORTH;
        NORTH.right = EAST;

        EAST.left = NORTH;
        NORTH.left = WEST;
        WEST.left = SOUTH;
        SOUTH.left = EAST;
    }

    AntDirection(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    public int getDx() {
        return dx;
    }

    public int getDy() {
        return dy;
    }

    public AntDirection turnLeft() {
        return left;
    }

    public AntDirection turnRight() {
        return right;
    }
}
