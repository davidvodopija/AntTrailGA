package hr.fer.zemris.optjava.dz13.gp.operators;

import hr.fer.zemris.optjava.dz13.gp.Individual;

public interface CrossoverStrategy {
    Individual crossover(Individual parent1, Individual parent2);
}
