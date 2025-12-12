package hr.fer.zemris.optjava.dz13;

import hr.fer.zemris.optjava.dz13.config.Config;
import hr.fer.zemris.optjava.dz13.config.ConfigLoader;
import hr.fer.zemris.optjava.dz13.gp.GPUtils;
import hr.fer.zemris.optjava.dz13.gp.Individual;
import hr.fer.zemris.optjava.dz13.gp.Population;
import hr.fer.zemris.optjava.dz13.gp.operators.*;
import hr.fer.zemris.optjava.dz13.gp.tree.RandomTreeGenerator;
import hr.fer.zemris.optjava.dz13.gui.AntTrailWindow;
import hr.fer.zemris.optjava.dz13.logging.Logger;
import hr.fer.zemris.optjava.dz13.model.WorldMapLoader;
import hr.fer.zemris.optjava.dz13.simulation.SimulationRunner;
import hr.fer.zemris.optjava.dz13.simulation.SimulationStep;

import javax.swing.*;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.List;
import java.util.Random;

public class AntTrailGA {

    static void main(String... args) {
        if (args.length != 3) {
            Logger.info("Usage: AntTrailGA <config file> <map file> <output file>");
            return;
        }

        Config config;
        try {
            config = ConfigLoader.loadConfig(args[0]);
        } catch (Exception e) {
            Logger.info("Failed to load config: " + e.getMessage());
            return;
        }

        Logger.info("Loaded config: " + config);

        WorldMapLoader worldMapLoader;
        try {
            worldMapLoader = new WorldMapLoader(args[1]);
        } catch (Exception e) {
            Logger.info("Failed to load world map: " + e.getMessage());
            return;
        }

        Random rand = new Random();
        RandomTreeGenerator randomTreeGenerator = new RandomTreeGenerator(config, rand);
        SimulationRunner simulationRunner = new SimulationRunner(config);

        SelectionStrategy selectionStrategy = new TournamentSelection(config.tournamentSize(), rand);
        MutationStrategy mutationStrategy = new SubtreeMutation(rand, randomTreeGenerator, config.maxTreeDepth());
        CrossoverStrategy crossoverStrategy = new SubtreeCrossover(rand);


        Population population = new Population(config.populationSize(), randomTreeGenerator);
        evaluatePopulation(population, simulationRunner, worldMapLoader);
        Individual globalBest = population.getNBestIndividuals(1).getFirst();
        Logger.trace("Init best: " + globalBest.getFitness());

        int generation = 0;
        while (generation < config.maxGenerations() && globalBest.getFitness() < config.stopGoodness()) {
            Population nextGeneration = new Population(config.populationSize());
            nextGeneration.addAll(population.getNBestIndividuals(config.elitismCount()));

            while (nextGeneration.getPopulationSize() < population.getPopulationSize()) {
                double p = rand.nextDouble();
                Individual child, mainParent;

                if (p < config.reproductionProbability()) {
                    mainParent = selectionStrategy.select(population);
                    child = new Individual(GPUtils.copyTree(mainParent.getRoot()));
                } else if (p < config.reproductionProbability() + config.mutationProbability()) {
                    mainParent = selectionStrategy.select(population);
                    child = mutationStrategy.mutate(mainParent);
                } else {
                    mainParent = selectionStrategy.select(population);
                    Individual parent2 = selectionStrategy.select(population);
                    child = crossoverStrategy.crossover(mainParent, parent2);
                }

                if (child.isValid(config.maxTreeDepth(), config.maxNodeCount())) {
                    double fitness = simulationRunner.run(child.getRoot(), worldMapLoader.createWorldMap());

                    if (mainParent.getFitness() == fitness) {
                        fitness *= config.plagiarismPenalty();
                    }

                    child.setFitness(fitness);
                    nextGeneration.add(child);
                }
            }

            population = nextGeneration;
            generation++;

            Individual currentBest = population.getNBestIndividuals(1).getFirst();
            if (currentBest.getFitness() > globalBest.getFitness()) {
                globalBest = currentBest;
                Logger.info("Gen " + generation + " Best: " + globalBest.getFitness());
                Logger.info(globalBest.getRoot().toString()); // Print tree
            } else if (generation % 10 == 0) {
                Logger.trace("Gen " + generation + " Current Best: " + currentBest.getFitness());
            }
        }

        Logger.info("Best: " + globalBest.getRoot());

        try (PrintWriter out = new PrintWriter(args[2])) {
            out.println(globalBest.getRoot());
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        List<SimulationStep> history = simulationRunner.runAndRecord(globalBest.getRoot(), worldMapLoader.createWorldMap());

        SwingUtilities.invokeLater(() -> {
            AntTrailWindow frame = new AntTrailWindow(worldMapLoader.createWorldMap(), history);
            frame.setVisible(true);
        });
    }

    static void evaluatePopulation(Population population, SimulationRunner simulationRunner, WorldMapLoader mapLoader) {
        for (Individual ind : population.getPopulation()) {
            ind.setFitness(simulationRunner.run(ind.getRoot(), mapLoader.createWorldMap()));
        }
    }
}
