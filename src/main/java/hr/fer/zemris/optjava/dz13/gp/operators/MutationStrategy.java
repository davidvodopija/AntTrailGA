package hr.fer.zemris.optjava.dz13.gp.operators;

import hr.fer.zemris.optjava.dz13.gp.Individual;

public interface MutationStrategy {
    Individual mutate(Individual ind);
}
