package hr.fer.zemris.optjava.dz13.config;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public final class ConfigLoader {
    public static Config loadConfig(String path) throws IOException {
        Scanner sc = new Scanner(new File(path));
        Map<String, String> map = new HashMap<>();

        sc.useDelimiter("\n");
        sc.tokens().filter(
                line -> !line.startsWith("#")
        ).forEach(line -> {
            map.put(line.split("=")[0], line.split("=")[1].trim());
        });

        return new Config(
                Integer.parseInt(map.get("maxGenerations")),
                Integer.parseInt(map.get("populationSize")),
                Double.parseDouble(map.get("stopGoodness")),
                Integer.parseInt(map.get("maxTreeInitializationDepth")),
                Integer.parseInt(map.get("maxTreeDepth")),
                Integer.parseInt(map.get("maxNodeCount")),
                Integer.parseInt(map.get("tournamentSize")),
                Integer.parseInt(map.get("elitismCount")),
                Double.parseDouble(map.get("reproductionProbability")),
                Double.parseDouble(map.get("mutationProbability")),
                Double.parseDouble(map.get("crossoverProbability")),
                Double.parseDouble(map.get("plagiarismPenalty")),
                Integer.parseInt(map.get("maxSimulationSteps")),
                Long.parseLong(map.get("randomSeed"))
        );
    }
}
