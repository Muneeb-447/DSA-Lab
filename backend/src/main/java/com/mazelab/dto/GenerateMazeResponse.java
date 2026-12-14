package com.mazelab.dto;

import com.mazelab.model.Position;

public class GenerateMazeResponse {
    private int[][] maze;
    private Position start;
    private Position end;
    private int rows;
    private int cols;

    public GenerateMazeResponse() {
    }

    public GenerateMazeResponse(int[][] maze, Position start, Position end, int rows, int cols) {
        this.maze = maze;
        this.start = start;
        this.end = end;
        this.rows = rows;
        this.cols = cols;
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

    public int getRows() {
        return rows;
    }

    public void setRows(int rows) {
        this.rows = rows;
    }

    public int getCols() {
        return cols;
    }

    public void setCols(int cols) {
        this.cols = cols;
    }
}
