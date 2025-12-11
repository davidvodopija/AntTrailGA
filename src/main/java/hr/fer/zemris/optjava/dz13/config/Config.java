package hr.fer.zemris.optjava.dz13.config;

public record Config(int maxGenerations,
                     int populationSize,
                     double stopGoodness,
                     int maxTreeInitializationDepth,
                     int maxTreeDepth,
                     int maxNodeCount,
                     int tournamentSize,
                     int elitismCount,
                     double reproductionProbability,
                     double mutationProbability,
                     double crossoverProbability,
                     double plagiarismPenalty,
                     int maxSimulationSteps,
                     long randomSeed) {
}
