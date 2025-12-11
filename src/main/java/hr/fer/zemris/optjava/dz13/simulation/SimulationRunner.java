package hr.fer.zemris.optjava.dz13.simulation;

import hr.fer.zemris.optjava.dz13.config.Config;
import hr.fer.zemris.optjava.dz13.gp.tree.Node;
import hr.fer.zemris.optjava.dz13.model.Ant;
import hr.fer.zemris.optjava.dz13.model.AntDirection;
import hr.fer.zemris.optjava.dz13.model.WorldMap;

public class SimulationRunner implements AntContext {
    private int stepsTaken, foodConsumed;
    private Config config;
    private WorldMap worldMap;
    private Ant ant;


    public SimulationRunner(Config config) {
        this.config = config;
    }

    public int run(Node programRoot, WorldMap worldMap) {
        this.worldMap = worldMap;
        this.stepsTaken = 0;
        this.foodConsumed = 0;
        this.ant = new Ant(0, 0, AntDirection.EAST);

        while (foodConsumed < worldMap.getTotalFoodAmount() &&
                stepsTaken < config.maxSimulationSteps()) {
            programRoot.execute(this);
        }

        return foodConsumed;
    }

    @Override
    public void move() {
        if (stepsTaken >= config.maxSimulationSteps()) return;

        AntDirection direction = ant.getDirection();
        int dx = direction.getDx();
        int dy = direction.getDy();
        int currX = ant.getX();
        int currY = ant.getY();

        int newX = worldMap.toroidalX(currX + dx);
        int newY = worldMap.toroidalY(currY + dy);

        ant.setPosition(newX, newY);
        if (worldMap.eatFood(newX, newY)) {
            foodConsumed++;
        }

        stepsTaken++;
    }

    @Override
    public void turnLeft() {
        if (stepsTaken >= config.maxSimulationSteps()) return;

        ant.setDirection(ant.getDirection().turnLeft());
        stepsTaken++;
    }

    @Override
    public void turnRight() {
        if (stepsTaken >= config.maxSimulationSteps()) return;

        ant.setDirection(ant.getDirection().turnRight());
        stepsTaken++;
    }

    @Override
    public boolean isFoodAhead() {
        AntDirection direction = ant.getDirection();
        int dx = direction.getDx();
        int dy = direction.getDy();
        int currX = ant.getX();
        int currY = ant.getY();

        int newX = worldMap.toroidalX(currX + dx);
        int newY = worldMap.toroidalY(currY + dy);

        return worldMap.hasFood(newX, newY);
    }
}
