package hr.fer.zemris.optjava.dz13.model;

public class Ant {
    private int x, y;
    private AntDirection direction;

    public Ant(int startX, int startY, AntDirection startDirection) {
        x = startX;
        y = startY;
        direction = startDirection;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public AntDirection getDirection() {
        return direction;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void setDirection(AntDirection direction) {
        this.direction = direction;
    }
}
