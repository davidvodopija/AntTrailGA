package hr.fer.zemris.optjava.dz13.model;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class WorldMapLoader {
    private int width, height;
    private boolean[][] foodMap;

    public WorldMapLoader(String path) throws IOException {
        loadWorldMap(path);
    }

    private void loadWorldMap(String path) throws IOException {
        List<String> lines = Files.readAllLines(Paths.get(path));

        String[] dimensions = lines.getFirst().trim().split("x");
        width = Integer.parseInt(dimensions[0]);
        height = Integer.parseInt(dimensions[1]);

        foodMap = new boolean[width][height];

        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
                foodMap[i][j] = lines.get(i + 1).charAt(j) == '1';
            }
        }
    }

    public WorldMap createWorldMap() {
        return new WorldMap(width, height, foodMap);
    }
}