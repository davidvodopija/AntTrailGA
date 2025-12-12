package hr.fer.zemris.optjava.dz13.gp.operators;

import hr.fer.zemris.optjava.dz13.gp.Individual;
import hr.fer.zemris.optjava.dz13.gp.Population;

import java.util.Random;

public class TournamentSelection implements SelectionStrategy {

    private final int k;
    private final Random rand;

    public TournamentSelection(int k, Random rand) {
        this.k = k;
        this.rand = rand;
    }

    @Override
    public Individual select(Population population) {
        Individual bestIndividual = null;

        for (int i = 0; i < k; i++) {
            Individual randomIndividual = population.getRandomIndividual(rand);
            if (bestIndividual == null || randomIndividual.compareTo(bestIndividual) > 0) {
                bestIndividual = randomIndividual;
            }
        }
        return bestIndividual;
    }
}
