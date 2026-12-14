package com.mazelab.dto;

import com.mazelab.model.Position;

public class CompareMazeRequest {
    private int[][] maze;
    private Position start;
    private Position end;

    public CompareMazeRequest() {
    }

    public int[][] getMaze() {
        return maze;
    }

    public void setMaze(int[][] maze) {
        this.maze = maze;
    }

    public Position getStart() {
        return start;
    }

    public void setStart(Position start) {
        this.start = start;
    }

    public Position getEnd() {
        return end;
    }

    public void setEnd(Position end) {
        this.end = end;
    }
}
