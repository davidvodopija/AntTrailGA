package hr.fer.zemris.optjava.dz13.simulation;

import hr.fer.zemris.optjava.dz13.model.AntDirection;

public record SimulationStep(int x, int y, AntDirection direction, boolean ate) {
}
