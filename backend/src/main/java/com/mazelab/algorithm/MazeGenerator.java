package com.mazelab.algorithm;

import java.util.*;

public class MazeGenerator {

    private static final int WALL = 1;
    private static final int PATH = 0;

    private static final int[] dr = { -2, 2, 0, 0 };
    private static final int[] dc = { 0, 0, -2, 2 };

    /**
     * Generates a maze with default MEDIUM complexity.
     */
    public static int[][] generate(int rows, int cols) {
        return generate(rows, cols, "MEDIUM");
    }

    /**
     * Generates a connected maze using Recursive Backtracking and then removes
     * a controlled percentage of separator walls based on difficulty to create
     * intersections, loops, and multiple alternative routes.
     */
    public static int[][] generate(int rows, int cols, String difficulty) {
        double removalRatio = resolveRemovalRatio(difficulty);

        // Ensure odd dimensions
        rows = (rows % 2 == 0) ? rows - 1 : rows;
        cols = (cols % 2 == 0) ? cols - 1 : cols;

        int[][] maze = new int[rows][cols];

        // Initially, everything is a wall
        for (int[] row : maze) {
            Arrays.fill(row, WALL);
        }

        Random random = new Random();

        // Phase 1: Generate a connected spanning-tree maze via Recursive Backtracking
        generateFrom(maze, 1, 1, random);

        // Phase 2: Introduce loops and intersections by removing controlled separator walls
        addBranchingLoops(maze, removalRatio, random);

        // Start and destination
        maze[1][1] = PATH;
        maze[rows - 2][cols - 2] = PATH;

        return maze;
    }

    private static double resolveRemovalRatio(String difficulty) {
        if (difficulty == null || difficulty.isBlank()) {
            return 0.16; // MEDIUM default
        }
        return switch (difficulty.trim().toUpperCase()) {
            case "EASY" -> 0.06;
            case "MEDIUM" -> 0.16;
            case "HARD" -> 0.28;
            default -> throw new IllegalArgumentException(
                    "Unsupported difficulty '" + difficulty + "'. Supported values: EASY, MEDIUM, HARD.");
        };
    }

    /**
     * Identifies interior walls that separate two opposite walkable corridors
     * and removes a controlled percentage of them to form loops and intersections
     * without breaking connectivity or creating large open rooms.
     */
    private static void addBranchingLoops(int[][] maze, double removalRatio, Random random) {
        int rows = maze.length;
        int cols = maze[0].length;
        List<int[]> candidates = new ArrayList<>();

        for (int r = 1; r < rows - 1; r++) {
            for (int c = 1; c < cols - 1; c++) {
                if (maze[r][c] != WALL) {
                    continue;
                }
                boolean separatesHorizontal = maze[r][c - 1] == PATH
                        && maze[r][c + 1] == PATH
                        && maze[r - 1][c] == WALL
                        && maze[r + 1][c] == WALL;
                boolean separatesVertical = maze[r - 1][c] == PATH
                        && maze[r + 1][c] == PATH
                        && maze[r][c - 1] == WALL
                        && maze[r][c + 1] == WALL;

                if (separatesHorizontal || separatesVertical) {
                    candidates.add(new int[] { r, c });
                }
            }
        }

        Collections.shuffle(candidates, random);
        int toRemove = (int) Math.round(candidates.size() * removalRatio);

        for (int i = 0; i < toRemove && i < candidates.size(); i++) {
            int[] cell = candidates.get(i);
            maze[cell[0]][cell[1]] = PATH;
        }
    }

    private static void generateFrom(
            int[][] maze, int row, int col, Random random) {

        maze[row][col] = PATH;

        // Randomize direction order
        List<Integer> directions = Arrays.asList(0, 1, 2, 3);
        Collections.shuffle(directions, random);

        for (int direction : directions) {

            int newRow = row + dr[direction];
            int newCol = col + dc[direction];

            if (newRow > 0 && newRow < maze.length - 1 &&
                    newCol > 0 && newCol < maze[0].length - 1 &&
                    maze[newRow][newCol] == WALL) {

                // Remove wall between current and next cell
                maze[row + dr[direction] / 2][col + dc[direction] / 2] = PATH;

                generateFrom(maze, newRow, newCol, random);
            }
        }
    }
}
