package com.mazelab.algorithm;

import com.mazelab.model.AlgorithmResult;
import com.mazelab.model.OperationEvent;
import com.mazelab.model.Position;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DFS {

    public static List<Position> solve(
            int[][] maze, Position start, Position end) {
        return solveWithStats(maze, start, end).getPath();
    }

    /**
     * Runs Depth-First Search using a manual array-based Stack and returns
     * a valid path (if any) along with visited cell count and timing.
     */
    public static AlgorithmResult solveWithStats(
            int[][] maze, Position start, Position end) {

        long startTime = System.nanoTime();

        int rows = maze.length;
        int cols = maze[0].length;

        boolean[][] visited = new boolean[rows][cols];
        Position[][] parent = new Position[rows][cols];

        // Array-based Stack (LIFO)
        Position[] stack = new Position[rows * cols];
        int top = -1;
        List<Position> visitedOrder = new ArrayList<>();
        List<OperationEvent> operations = new ArrayList<>();

        int[] dr = { -1, 1, 0, 0 };
        int[] dc = { 0, 0, -1, 1 };

        Position startPos = new Position(start.row, start.col);
        stack[++top] = startPos;
        visited[start.row][start.col] = true;
        int visitedCount = 1;
        operations.add(new OperationEvent(
                "PUSH",
                startPos,
                snapshotStack(stack, top),
                visitedOrder.size()));

        while (top >= 0) {

            Position current = stack[top--];
            visitedOrder.add(current);
            operations.add(new OperationEvent(
                    "POP",
                    current,
                    snapshotStack(stack, top),
                    visitedOrder.size()));

            if (current.row == end.row &&
                    current.col == end.col) {
                List<Position> path = reconstructPath(parent, start, end);
                long executionTimeNs = System.nanoTime() - startTime;
                return new AlgorithmResult(
                        "DFS",
                        true,
                        path,
                        visitedOrder,
                        operations,
                        visitedCount,
                        path.size() - 1,
                        executionTimeNs);
            }

            for (int i = 0; i < 4; i++) {

                int newRow = current.row + dr[i];
                int newCol = current.col + dc[i];

                if (newRow >= 0 && newRow < rows &&
                        newCol >= 0 && newCol < cols &&
                        maze[newRow][newCol] == 0 &&
                        !visited[newRow][newCol]) {

                    visited[newRow][newCol] = true;
                    visitedCount++;

                    Position next = new Position(newRow, newCol);
                    parent[newRow][newCol] = current;

                    stack[++top] = next;
                    operations.add(new OperationEvent(
                            "PUSH",
                            next,
                            snapshotStack(stack, top),
                            visitedOrder.size()));
                }
            }
        }

        long executionTimeNs = System.nanoTime() - startTime;
        return new AlgorithmResult(
                "DFS",
                false,
                new ArrayList<>(),
                visitedOrder,
                operations,
                visitedCount,
                0,
                executionTimeNs);
    }

    private static List<Position> snapshotStack(Position[] stack, int top) {
        List<Position> snapshot = new ArrayList<>(Math.max(0, top + 1));
        for (int i = 0; i <= top; i++) {
            snapshot.add(stack[i]);
        }
        return snapshot;
    }

    private static List<Position> reconstructPath(
            Position[][] parent, Position start, Position end) {

        List<Position> path = new ArrayList<>();
        Position current = new Position(end.row, end.col);

        while (current != null) {
            path.add(current);

            if (current.row == start.row &&
                    current.col == start.col) {
                break;
            }

            current = parent[current.row][current.col];
        }

        Collections.reverse(path);
        return path;
    }
}
