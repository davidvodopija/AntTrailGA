package hr.fer.zemris.optjava.dz13;

import hr.fer.zemris.optjava.dz13.config.Config;
import hr.fer.zemris.optjava.dz13.config.ConfigLoader;
import hr.fer.zemris.optjava.dz13.logging.Logger;
import hr.fer.zemris.optjava.dz13.model.WorldMapLoader;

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
    }
}
