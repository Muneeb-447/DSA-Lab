package com.mazelab.dto;

public class CompareMazeResponse {
    private AlgorithmSummary bfs;
    private AlgorithmSummary dfs;

    public CompareMazeResponse() {
    }

    public CompareMazeResponse(AlgorithmSummary bfs, AlgorithmSummary dfs) {
        this.bfs = bfs;
        this.dfs = dfs;
    }

    public AlgorithmSummary getBfs() {
        return bfs;
    }

    public void setBfs(AlgorithmSummary bfs) {
        this.bfs = bfs;
    }

    public AlgorithmSummary getDfs() {
        return dfs;
    }

    public void setDfs(AlgorithmSummary dfs) {
        this.dfs = dfs;
    }
}
