package com.mazelab.model;

import java.util.List;

/**
 * Holds the result and performance metrics of a pathfinding run (BFS or DFS).
 */
public class AlgorithmResult {
    private String algorithm;
    private boolean found;
    private List<Position> path;
    private List<Position> visitedOrder;
    private List<OperationEvent> operations;
    private int visitedCells;
    private int pathLength;
    private long executionTimeNs;

    public AlgorithmResult() {
    }

    public AlgorithmResult(
            String algorithm,
            boolean found,
            List<Position> path,
            List<Position> visitedOrder,
            List<OperationEvent> operations,
            int visitedCells,
            int pathLength,
            long executionTimeNs) {
        this.algorithm = algorithm;
        this.found = found;
        this.path = path;
        this.visitedOrder = visitedOrder;
        this.operations = operations;
        this.visitedCells = visitedCells;
        this.pathLength = pathLength;
        this.executionTimeNs = executionTimeNs;
    }

    public String getAlgorithm() {
        return algorithm;
    }

    public void setAlgorithm(String algorithm) {
        this.algorithm = algorithm;
    }

    public boolean isFound() {
        return found;
    }

    public void setFound(boolean found) {
        this.found = found;
    }

    public List<Position> getPath() {
        return path;
    }

    public void setPath(List<Position> path) {
        this.path = path;
    }

    public List<Position> getVisitedOrder() {
        return visitedOrder;
    }

    public void setVisitedOrder(List<Position> visitedOrder) {
        this.visitedOrder = visitedOrder;
    }

    public List<OperationEvent> getOperations() {
        return operations;
    }

    public void setOperations(List<OperationEvent> operations) {
        this.operations = operations;
    }

    public int getVisitedCells() {
        return visitedCells;
    }

    public void setVisitedCells(int visitedCells) {
        this.visitedCells = visitedCells;
    }

    public int getPathLength() {
        return pathLength;
    }

    public void setPathLength(int pathLength) {
        this.pathLength = pathLength;
    }

    public long getExecutionTimeNs() {
        return executionTimeNs;
    }

    public void setExecutionTimeNs(long executionTimeNs) {
        this.executionTimeNs = executionTimeNs;
    }
}
