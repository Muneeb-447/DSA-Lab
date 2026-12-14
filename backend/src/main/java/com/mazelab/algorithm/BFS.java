package com.mazelab.algorithm;

import com.mazelab.model.AlgorithmResult;
import com.mazelab.model.OperationEvent;
import com.mazelab.model.Position;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BFS {

    public static List<Position> solve(
            int[][] maze,
            Position start,
            Position end) {
        return solveWithStats(maze, start, end).getPath();
    }

    /**
     * Runs Breadth-First Search using a manual array-based Queue and returns
     * the shortest path (if any) along with visited cell count and timing.
     */
    public static AlgorithmResult solveWithStats(
            int[][] maze,
            Position start,
            Position end) {

        long startTime = System.nanoTime();

        int rows = maze.length;
        int cols = maze[0].length;

        boolean[][] visited = new boolean[rows][cols];

        Position[][] parent = new Position[rows][cols];

        // Array-based Queue (FIFO) - guarantees shortest path in unweighted grid
        Position[] queue = new Position[rows * cols];
        List<Position> visitedOrder = new ArrayList<>();
        List<OperationEvent> operations = new ArrayList<>();

        int front = 0;
        int rear = 0;

        // Add starting position
        Position startPos = new Position(start.row, start.col);
        queue[rear++] = startPos;
        visited[start.row][start.col] = true;
        visitedOrder.add(startPos);
        operations.add(new OperationEvent(
                "ENQUEUE",
                startPos,
                snapshotQueue(queue, front, rear),
                visitedOrder.size()));

        // Four possible movement directions (up, down, left, right)
        int[] rowDirections = { -1, 1, 0, 0 };
        int[] colDirections = { 0, 0, -1, 1 };

        while (front < rear) {

            Position current = queue[front++];
            operations.add(new OperationEvent(
                    "DEQUEUE",
                    current,
                    snapshotQueue(queue, front, rear),
                    visitedOrder.size()));

            // Destination found
            if (current.row == end.row &&
                    current.col == end.col) {

                List<Position> path = reconstructPath(parent, start, end);
                long executionTimeNs = System.nanoTime() - startTime;
                return new AlgorithmResult(
                        "BFS",
                        true,
                        path,
                        visitedOrder,
                        operations,
                        rear,
                        path.size() - 1,
                        executionTimeNs);
            }

            // Explore neighboring cells
            for (int i = 0; i < 4; i++) {

                int newRow = current.row + rowDirections[i];
                int newCol = current.col + colDirections[i];

                // Check boundaries
                if (newRow < 0 || newRow >= rows ||
                        newCol < 0 || newCol >= cols) {
                    continue;
                }

                // Check wall and visited status
                if (maze[newRow][newCol] == 1 ||
                        visited[newRow][newCol]) {
                    continue;
                }

                visited[newRow][newCol] = true;

                parent[newRow][newCol] = current;

                Position nextPos = new Position(newRow, newCol);
                queue[rear++] = nextPos;
                visitedOrder.add(nextPos);
                operations.add(new OperationEvent(
                        "ENQUEUE",
                        nextPos,
                        snapshotQueue(queue, front, rear),
                        visitedOrder.size()));
            }
        }

        // No path found
        long executionTimeNs = System.nanoTime() - startTime;
        return new AlgorithmResult(
                "BFS",
                false,
                new ArrayList<>(),
                visitedOrder,
                operations,
                rear,
                0,
                executionTimeNs);
    }

    private static List<Position> snapshotQueue(Position[] queue, int front, int rear) {
        List<Position> snapshot = new ArrayList<>(Math.max(0, rear - front));
        for (int i = front; i < rear; i++) {
            snapshot.add(queue[i]);
        }
        return snapshot;
    }

    private static List<Position> reconstructPath(
            Position[][] parent,
            Position start,
            Position end) {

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
