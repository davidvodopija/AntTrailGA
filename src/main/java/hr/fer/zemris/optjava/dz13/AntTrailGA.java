package hr.fer.zemris.optjava.dz13;

import hr.fer.zemris.optjava.dz13.config.Config;
import hr.fer.zemris.optjava.dz13.config.ConfigLoader;
import hr.fer.zemris.optjava.dz13.logging.Logger;

public class AntTrailGA {

    static void main(String... args) {
        if (args.length != 2) {
            Logger.info("Usage: AntTrailGA <config file> <output file>");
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
    }
}
