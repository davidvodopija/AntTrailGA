package hr.fer.zemris.optjava.dz13.gui;

import hr.fer.zemris.optjava.dz13.model.WorldMap;
import hr.fer.zemris.optjava.dz13.simulation.SimulationStep;

import javax.swing.*;
import java.awt.*;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class AntTrailWindow extends JFrame {

    private final List<SimulationStep> history;
    private final MapPanel mapPanel;
    private int currentStep = 0;
    private final Set<String> eatenFood = new HashSet<>(); // Tracks "x,y" strings

    private final JLabel statusLabel;
    private Timer autoPlayTimer;

    public AntTrailWindow(WorldMap masterMap, List<SimulationStep> history) {
        this.history = history;

        setTitle("Ant Trail Visualization");
        setSize(700, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        mapPanel = new MapPanel(masterMap);
        add(mapPanel, BorderLayout.CENTER);

        JPanel controls = new JPanel();
        JButton btnPrev = new JButton("<< Prev");
        JButton btnNext = new JButton("Next >>");
        JButton btnPlay = new JButton("Play");
        statusLabel = new JLabel("Step: 0 / " + (history.size() - 1));

        controls.add(btnPrev);
        controls.add(btnPlay);
        controls.add(btnNext);
        controls.add(statusLabel);
        add(controls, BorderLayout.SOUTH);

        btnNext.addActionListener(e -> stepForward());
        btnPrev.addActionListener(e -> stepBackward());

        btnPlay.addActionListener(e -> {
            if (autoPlayTimer != null && autoPlayTimer.isRunning()) {
                autoPlayTimer.stop();
                btnPlay.setText("Play");
            } else {
                autoPlayTimer = new Timer(50, ev -> stepForward());
                autoPlayTimer.start();
                btnPlay.setText("Pause");
            }
        });

        updateView();
    }

    private void stepForward() {
        if (currentStep < history.size() - 1) {
            currentStep++;
            SimulationStep step = history.get(currentStep);

            if (step.ate()) {
                eatenFood.add(step.x() + "," + step.y());
            }
            updateView();
        } else if (autoPlayTimer != null) {
            autoPlayTimer.stop();
        }
    }

    private void stepBackward() {
        if (currentStep > 0) {
            SimulationStep step = history.get(currentStep);

            if (step.ate()) {
                eatenFood.remove(step.x() + "," + step.y());
            }

            currentStep--;
            updateView();
        }
    }

    private void updateView() {
        SimulationStep step = history.get(currentStep);
        statusLabel.setText("Step: " + currentStep + " / " + (history.size() - 1));
        mapPanel.updateState(step.x(), step.y(), step.direction(), eatenFood);
    }
}
