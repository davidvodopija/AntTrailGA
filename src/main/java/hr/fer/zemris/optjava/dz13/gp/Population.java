package hr.fer.zemris.optjava.dz13.gp;

import hr.fer.zemris.optjava.dz13.gp.tree.RandomTreeGenerator;

import java.util.*;

public class Population {

    private final List<Individual> population;
    private final int maxSize;

    public Population(int maxSize) {
        this.population = new ArrayList<>();
        this.maxSize = maxSize;
    }

    public Population(int maxSize, RandomTreeGenerator randomTreeGenerator) {
        this.maxSize = maxSize;
        population = new ArrayList<>(randomTreeGenerator.generateRampedHalfAndHalf(maxSize).stream().map(Individual::new).toList());
    }

    public Individual getRandomIndividual(Random rand) {
        return GPUtils.pickRandom(population, rand);
    }

    public int getPopulationSize() {
        return population.size();
    }

    public List<Individual> getNBestIndividuals(int n) {
        Collections.sort(population);
        return population.subList(population.size() - n, population.size());
    }

    public void add(Individual individual) {
        if (population.size() >= maxSize) {
            throw new RuntimeException("Population is full");
        }
        population.add(individual);
    }

    public void addAll(Collection<Individual> individuals) {
        if (population.size() + individuals.size() > maxSize) {
            throw new RuntimeException("Population is full");
        }
        population.addAll(individuals);
    }

    public List<Individual> getPopulation() {
        return population;
    }
}
