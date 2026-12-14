package com.mazelab.service;

import com.mazelab.algorithm.BFS;
import com.mazelab.algorithm.DFS;
import com.mazelab.algorithm.MazeGenerator;
import com.mazelab.dto.AlgorithmSummary;
import com.mazelab.dto.CompareMazeRequest;
import com.mazelab.dto.CompareMazeResponse;
import com.mazelab.dto.GenerateMazeRequest;
import com.mazelab.dto.GenerateMazeResponse;
import com.mazelab.dto.SolveMazeRequest;
import com.mazelab.model.AlgorithmResult;
import com.mazelab.model.Position;
import org.springframework.stereotype.Service;

@Service
public class MazeService {

    private static final int MIN_DIMENSION = 3;
    private static final int MAX_GEN_DIMENSION = 101;
    private static final int MAX_SOLVE_DIMENSION = 201;

    /**
     * Generates a random maze using recursive backtracking.
     * Even dimensions are adjusted down by 1 inside MazeGenerator to ensure odd grid sizes.
     */
    public GenerateMazeResponse generateMaze(GenerateMazeRequest request) {
        if (request == null || request.getRows() == null || request.getCols() == null) {
            throw new IllegalArgumentException("Both 'rows' and 'cols' are required.");
        }

        int rows = request.getRows();
        int cols = request.getCols();

        if (rows < MIN_DIMENSION || rows > MAX_GEN_DIMENSION
                || cols < MIN_DIMENSION || cols > MAX_GEN_DIMENSION) {
            throw new IllegalArgumentException(
                    "Maze dimensions must be between " + MIN_DIMENSION + " and " + MAX_GEN_DIMENSION + ".");
        }

        int[][] maze = MazeGenerator.generate(rows, cols, request.getDifficulty());
        int actualRows = maze.length;
        int actualCols = maze[0].length;

        Position start = new Position(1, 1);
        Position end = new Position(actualRows - 2, actualCols - 2);

        return new GenerateMazeResponse(maze, start, end, actualRows, actualCols);
    }

    /**
     * Solves the given maze using either BFS (queue) or DFS (stack).
     */
    public AlgorithmResult solveMaze(SolveMazeRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Request body is required.");
        }

        validateMazeAndPositions(request.getMaze(), request.getStart(), request.getEnd());

        String algorithm = request.getAlgorithm();
        if (algorithm == null || algorithm.isBlank()) {
            throw new IllegalArgumentException("Algorithm is required (must be 'BFS' or 'DFS').");
        }

        String normalized = algorithm.trim().toUpperCase();
        return switch (normalized) {
            case "BFS" -> BFS.solveWithStats(request.getMaze(), request.getStart(), request.getEnd());
            case "DFS" -> DFS.solveWithStats(request.getMaze(), request.getStart(), request.getEnd());
            default -> throw new IllegalArgumentException(
                    "Unsupported algorithm '" + algorithm + "'. Supported algorithms are BFS and DFS.");
        };
    }

    /**
     * Runs both BFS and DFS independently on the same maze and compares their metrics.
     */
    public CompareMazeResponse compareAlgorithms(CompareMazeRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Request body is required.");
        }

        validateMazeAndPositions(request.getMaze(), request.getStart(), request.getEnd());

        AlgorithmResult bfsResult = BFS.solveWithStats(
                request.getMaze(), request.getStart(), request.getEnd());
        AlgorithmResult dfsResult = DFS.solveWithStats(
                request.getMaze(), request.getStart(), request.getEnd());

        return new CompareMazeResponse(
                AlgorithmSummary.fromResult(bfsResult),
                AlgorithmSummary.fromResult(dfsResult));
    }

    private void validateMazeAndPositions(int[][] maze, Position start, Position end) {
        if (maze == null || maze.length == 0 || maze[0] == null || maze[0].length == 0) {
            throw new IllegalArgumentException("Maze must not be empty.");
        }

        int rows = maze.length;
        int cols = maze[0].length;

        if (rows > MAX_SOLVE_DIMENSION || cols > MAX_SOLVE_DIMENSION) {
            throw new IllegalArgumentException(
                    "Maze dimensions must not exceed " + MAX_SOLVE_DIMENSION + "x" + MAX_SOLVE_DIMENSION + ".");
        }

        for (int r = 0; r < rows; r++) {
            if (maze[r] == null || maze[r].length != cols) {
                throw new IllegalArgumentException("All maze rows must have the same length.");
            }
            for (int c = 0; c < cols; c++) {
                if (maze[r][c] != 0 && maze[r][c] != 1) {
                    throw new IllegalArgumentException("Maze cells must only contain 0 (path) or 1 (wall).");
                }
            }
        }

        if (start == null || end == null) {
            throw new IllegalArgumentException("Both 'start' and 'end' positions are required.");
        }

        if (!isInsideMaze(start, rows, cols)) {
            throw new IllegalArgumentException("Start position is outside maze bounds.");
        }

        if (!isInsideMaze(end, rows, cols)) {
            throw new IllegalArgumentException("End position is outside maze bounds.");
        }

        if (maze[start.row][start.col] != 0) {
            throw new IllegalArgumentException("Start position must be a walkable cell (0).");
        }

        if (maze[end.row][end.col] != 0) {
            throw new IllegalArgumentException("End position must be a walkable cell (0).");
        }
    }

    private boolean isInsideMaze(Position pos, int rows, int cols) {
        return pos.row >= 0 && pos.row < rows && pos.col >= 0 && pos.col < cols;
    }
}
