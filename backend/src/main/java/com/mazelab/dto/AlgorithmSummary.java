package com.mazelab.dto;

import com.mazelab.model.AlgorithmResult;
import com.mazelab.model.OperationEvent;
import com.mazelab.model.Position;

import java.util.List;

public class AlgorithmSummary {
    private boolean found;
    private int pathLength;
    private int visitedCells;
    private long executionTimeNs;
    private List<Position> path;
    private List<Position> visitedOrder;
    private List<OperationEvent> operations;

    public AlgorithmSummary() {
    }

    public AlgorithmSummary(
            boolean found,
            int pathLength,
            int visitedCells,
            long executionTimeNs,
            List<Position> path,
            List<Position> visitedOrder,
            List<OperationEvent> operations) {
        this.found = found;
        this.pathLength = pathLength;
        this.visitedCells = visitedCells;
        this.executionTimeNs = executionTimeNs;
        this.path = path;
        this.visitedOrder = visitedOrder;
        this.operations = operations;
    }

    public static AlgorithmSummary fromResult(AlgorithmResult result) {
        return new AlgorithmSummary(
                result.isFound(),
                result.getPathLength(),
                result.getVisitedCells(),
                result.getExecutionTimeNs(),
                result.getPath(),
                result.getVisitedOrder(),
                result.getOperations());
    }

    public boolean isFound() {
        return found;
    }

    public void setFound(boolean found) {
        this.found = found;
    }

    public int getPathLength() {
        return pathLength;
    }

    public void setPathLength(int pathLength) {
        this.pathLength = pathLength;
    }

    public int getVisitedCells() {
        return visitedCells;
    }

    public void setVisitedCells(int visitedCells) {
        this.visitedCells = visitedCells;
    }

    public long getExecutionTimeNs() {
        return executionTimeNs;
    }

    public void setExecutionTimeNs(long executionTimeNs) {
        this.executionTimeNs = executionTimeNs;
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
}
