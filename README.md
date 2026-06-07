# Rotten Oranges — BFS Visualizer

A step-by-step visualizer for the classic **Rotten Oranges** problem using multi-source Breadth-First Search, built with Java Swing.

## Problem

Given an `M x N` grid where each cell is:
- `0` — Empty
- `1` — Fresh orange
- `2` — Rotten orange

Every minute, a rotten orange infects adjacent (4-directional) fresh oranges. Find the minimum time for all oranges to rot, or `-1` if impossible.

**Time Complexity:** `O(M × N)` | **Space Complexity:** `O(M × N)`

## Features

- Multi-source BFS with animated step-by-step Swing GUI
- **Next Step** — advance one BFS minute at a time
- **Reset** — return to initial grid state
- **Random Grid** — generate a new random grid (3–5 × 3–5)
- 10 JUnit 5 unit tests with 95%+ code coverage
- Clean OOP separation: solver, GUI, and test layers

## Project Structure

```
rotten-oranges-bfs/
├── src/
│   ├── RottenOrangesSolver.java     # BFS logic + step recording
│   ├── BFSVisualizerGUI.java        # Swing GUI
│   └── RottenOrangesSolverTest.java # JUnit 5 tests
├── pom.xml
└── README.md
```

## Run

### With Maven
```bash
mvn compile
mvn exec:java -Dexec.mainClass="bfs.BFSVisualizerGUI"
```

### Tests
```bash
mvn test
```

## Requirements

- Java 17+
- Maven 3.6+
