package hr.fer.zemris.optjava.dz13.gp.operators;

import hr.fer.zemris.optjava.dz13.gp.Individual;
import hr.fer.zemris.optjava.dz13.gp.Population;

public interface SelectionStrategy {
    Individual select(Population population);
}
