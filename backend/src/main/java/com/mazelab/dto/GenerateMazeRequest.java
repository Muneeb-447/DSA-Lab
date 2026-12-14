package com.mazelab.dto;

public class GenerateMazeRequest {
    private Integer rows;
    private Integer cols;
    private String difficulty;

    public GenerateMazeRequest() {
    }

    public GenerateMazeRequest(Integer rows, Integer cols) {
        this.rows = rows;
        this.cols = cols;
    }

    public GenerateMazeRequest(Integer rows, Integer cols, String difficulty) {
        this.rows = rows;
        this.cols = cols;
        this.difficulty = difficulty;
    }

    public Integer getRows() {
        return rows;
    }

    public void setRows(Integer rows) {
        this.rows = rows;
    }

    public Integer getCols() {
        return cols;
    }

    public void setCols(Integer cols) {
        this.cols = cols;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }
}
