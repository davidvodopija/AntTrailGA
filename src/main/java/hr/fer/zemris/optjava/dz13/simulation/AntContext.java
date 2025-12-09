package hr.fer.zemris.optjava.dz13.simulation;

public interface AntContext {
    void move();

    void turnLeft();

    void turnRight();

    boolean isFoodAhead();
}
