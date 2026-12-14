package com.mazelab.model;

import com.mazelab.algorithm.MazeGenerator;

/**
 * Represents a 2D grid maze along with its start and end positions.
 */
public class Maze {
    private int[][] grid;
    private Position start;
    private Position end;
    private int rows;
    private int cols;

    public Maze() {
    }

    public Maze(int[][] grid, Position start, Position end) {
        this.grid = grid;
        this.start = start;
        this.end = end;
        this.rows = grid != null ? grid.length : 0;
        this.cols = (grid != null && grid.length > 0) ? grid[0].length : 0;
    }

    public int[][] getGrid() {
        return grid;
    }

    public void setGrid(int[][] grid) {
        this.grid = grid;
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

    public static void main(String[] args) {
        int[][] maze = MazeGenerator.generate(15, 15);

        for (int[] row : maze) {
            for (int cell : row) {
                System.out.print(cell == 1 ? "██" : "  ");
            }
            System.out.println();
        }
    }
}
