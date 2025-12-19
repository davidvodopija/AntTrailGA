# Artificial Ant - Genetic Programming

This project implements a **Genetic Programming (GP)** system to solve the classic "Artificial Ant" problem. The goal is to evolve a program (a tree structure of commands) that navigates an ant through a 32x32 toroidal grid to collect food pellets along the famous **Santa Fe Trail**.

## Features
*   **Genetic Operators**: Implements Subtree Crossover, Subtree Mutation, and Tournament Selection.
*   **Initialization**: Uses Ramped Half-and-Half method to generate diverse initial trees.
*   **Constraints**: Enforces depth and node count limits to prevent bloat.
*   **Visualization**: Includes a Swing-based GUI to replay the best solution found, allowing step-by-step or auto-play analysis of the ant's path.

## Requirements
*   Java 21 (or newer)

## Setup & Configuration

Since configuration and map files are not included in the source control, you must create them locally before running the application.

### 1. Create the Map File
The first line defines the dimensions (rows cols). The following lines represent the grid, where `.` or `0` is empty space, and `1` is food.

**This is an example of the SantaFe trail in the required format:**
```text
32 32
.111............................
...1............................
...1....................011100..
...1....................1....1..
...1....................1....1..
...1111011111.......01100....0..
............1.......0........1..
............1.......1........0..
............1.......1........0..
............1.......1........1..
............0.......1........0..
............1.......0........0..
............1.......0........1..
............1.......1........0..
............1.......1..0001110..
............0...01000..1........
............0...0......0........
............1...0......0........
............1...1......01000....
............1...1..........1....
............1...1..........0....
............1...1..........0....
............1...0......00010....
............1...0......1........
.001100111110...1...............
.1..............1...............
.1..............1...............
.1.....0111111100...............
.1.....1........................
.0.....1........................
.0111100........................
................................
```

### 2. Create the Configuration File
Create a file containing the simulation parameters:

**This is an example of a configuration which gave me solid results, feel free to fine tune and check out different configuration values:**
```properties
maxGenerations=1000
populationSize=500
stopGoodness=89
maxTreeInitializationDepth=6
maxTreeDepth=20
maxNodeCount=200
tournamentSize=6
elitismCount=3
reproductionProbability=0.01
mutationProbability=0.14
crossoverProbability=0.85
plagiarismPenalty=0.65
maxSimulationSteps=600
randomSeed=12345
```

## How to Run

Compile the project and run the main class `hr.fer.zemris.optjava.dz13.AntTrailGA`. You must provide the paths to the map and configuration files as well as to an output file, where the trained command tree will be printed.

**Command Line Arguments:**
```bash
<path_to_map_file> <path_to_config_file> <path_to_solution_output>
```

After training, a swing visualization will appear, where you will be able to see the trained ant in action!
