package hr.fer.zemris.optjava.dz13.model;

public class WorldMap {
    private final int width, height;
    private final boolean[][] foodMap;
    private final int totalFoodAmount;

    public WorldMap(int width, int height, boolean[][] foodMap) {
        this.width = width;
        this.height = height;
        this.foodMap = new boolean[width][height];

        int foodAmount = 0;
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
                if (foodMap[i][j]) {
                    foodAmount++;
                }
                this.foodMap[i][j] = foodMap[i][j];
            }
        }
        this.totalFoodAmount = foodAmount;
    }

    public int toroidalX(int x) {
        if (x < 0) return width + x;
        if (x >= width) return x - width;
        return x;
    }

    public int toroidalY(int y) {
        if (y < 0) return height + y;
        if (y >= height) return y - height;
        return y;
    }

    public boolean hasFood(int x, int y) {
        return foodMap[x][y];
    }

    public boolean eatFood(int x, int y) {
        if (foodMap[x][y]) {
            foodMap[x][y] = false;
            return true;
        }
        return false;
    }

    public int getTotalFoodAmount() {
        return totalFoodAmount;
    }

    public int  getWidth() {
        return width;
    }
    public int getHeight() {
        return height;
    }

}
