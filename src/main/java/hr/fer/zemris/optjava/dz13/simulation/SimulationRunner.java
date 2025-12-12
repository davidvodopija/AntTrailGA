package hr.fer.zemris.optjava.dz13.simulation;

import hr.fer.zemris.optjava.dz13.config.Config;
import hr.fer.zemris.optjava.dz13.gp.tree.Node;
import hr.fer.zemris.optjava.dz13.model.Ant;
import hr.fer.zemris.optjava.dz13.model.AntDirection;
import hr.fer.zemris.optjava.dz13.model.WorldMap;

import java.util.ArrayList;
import java.util.List;

public class SimulationRunner implements AntContext {
    private int stepsTaken, foodConsumed;
    private Config config;
    private WorldMap worldMap;
    private Ant ant;

    private List<SimulationStep> simulationSteps;


    public SimulationRunner(Config config) {
        this.config = config;
        this.simulationSteps = null;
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

    public List<SimulationStep> runAndRecord(Node programRoot, WorldMap worldMap) {
        simulationSteps = new ArrayList<>();
        simulationSteps.add(new SimulationStep(0, 0, AntDirection.EAST, false));

        run(programRoot, worldMap);

        List<SimulationStep> res = simulationSteps;
        simulationSteps = null;
        return res;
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
        boolean ate = worldMap.eatFood(newX, newY);
        if (ate) {
            foodConsumed++;
        }
        stepsTaken++;

        if (simulationSteps != null) {
            simulationSteps.add(new SimulationStep(newX, newY, direction, ate));
        }
    }

    @Override
    public void turnLeft() {
        if (stepsTaken >= config.maxSimulationSteps()) return;

        ant.setDirection(ant.getDirection().turnLeft());
        stepsTaken++;

        if (simulationSteps != null) {
            simulationSteps.add(new SimulationStep(ant.getX(), ant.getY(), ant.getDirection(), false));
        }
    }

    @Override
    public void turnRight() {
        if (stepsTaken >= config.maxSimulationSteps()) return;

        ant.setDirection(ant.getDirection().turnRight());
        stepsTaken++;

        if (simulationSteps != null) {
            simulationSteps.add(new SimulationStep(ant.getX(), ant.getY(), ant.getDirection(), false));
        }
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
