package com.mazelab.model;

import java.util.List;

/**
 * Records a single Queue (ENQUEUE/DEQUEUE) or Stack (PUSH/POP) operation
 * along with a snapshot of the active data structure state.
 */
public class OperationEvent {
    private String operation;
    private Position position;
    private List<Position> structureState;
    private int visitedCount;

    public OperationEvent() {
    }

    public OperationEvent(
            String operation,
            Position position,
            List<Position> structureState,
            int visitedCount) {
        this.operation = operation;
        this.position = position;
        this.structureState = structureState;
        this.visitedCount = visitedCount;
    }

    public String getOperation() {
        return operation;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public List<Position> getStructureState() {
        return structureState;
    }

    public void setStructureState(List<Position> structureState) {
        this.structureState = structureState;
    }

    public int getVisitedCount() {
        return visitedCount;
    }

    public void setVisitedCount(int visitedCount) {
        this.visitedCount = visitedCount;
    }
}
