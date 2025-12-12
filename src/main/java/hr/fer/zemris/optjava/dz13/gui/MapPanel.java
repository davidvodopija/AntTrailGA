package hr.fer.zemris.optjava.dz13.gui;

import hr.fer.zemris.optjava.dz13.model.AntDirection;
import hr.fer.zemris.optjava.dz13.model.WorldMap;

import javax.swing.*;
import java.awt.*;
import java.util.HashSet;
import java.util.Set;

public class MapPanel extends JPanel {
    private final WorldMap worldMap;
    private Set<String> ateFoodLocations = new HashSet<>(); // "x,y" strings or Point objects
    private int antX = 0;
    private int antY = 0;
    private AntDirection antDir = AntDirection.EAST;

    public MapPanel(WorldMap worldMap) {
        this.worldMap = worldMap;
        this.setPreferredSize(new Dimension(600, 600));
    }

    public void updateState(int x, int y, AntDirection dir, Set<String> ateFoodLocations) {
        this.antX = x;
        this.antY = y;
        this.antDir = dir;
        this.ateFoodLocations = ateFoodLocations;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        int rows = worldMap.getWidth();
        int cols = worldMap.getHeight();
        int cellW = getWidth() / cols;
        int cellH = getHeight() / rows;

        for (int y = 0; y < rows; y++) {
            for (int x = 0; x < cols; x++) {
                g2d.setColor(Color.GRAY);
                g2d.drawRect(x * cellW, y * cellH, cellW, cellH);

                String key = x + "," + y;
                if (worldMap.hasFood(x, y) && !ateFoodLocations.contains(key)) {
                    g2d.setColor(Color.BLUE);
                    int pad = 4;
                    g2d.fillOval(x * cellW + pad, y * cellH + pad, cellW - pad * 2, cellH - pad * 2);
                }
            }
        }

        drawAnt(g2d, antX * cellW, antY * cellH, cellW, cellH, antDir);
    }

    private void drawAnt(Graphics2D g2, int x, int y, int w, int h, AntDirection dir) {
        g2.setColor(Color.RED);

        Polygon p = new Polygon();
        int cx = x + w / 2;
        int cy = y + h / 2;

        switch (dir) {
            case NORTH -> {
                p.addPoint(cx, y + 2);          // Tip
                p.addPoint(x + 2, y + h - 2);   // Bottom Left
                p.addPoint(x + w - 2, y + h - 2); // Bottom Right
            }
            case SOUTH -> {
                p.addPoint(cx, y + h - 2);
                p.addPoint(x + 2, y + 2);
                p.addPoint(x + w - 2, y + 2);
            }
            case WEST -> {
                p.addPoint(x + 2, cy);
                p.addPoint(x + w - 2, y + 2);
                p.addPoint(x + w - 2, y + h - 2);
            }
            case EAST -> {
                p.addPoint(x + w - 2, cy);
                p.addPoint(x + 2, y + 2);
                p.addPoint(x + 2, y + h - 2);
            }
        }
        g2.fillPolygon(p);
    }
}
