package com.mazelab.controller;

import com.mazelab.dto.CompareMazeRequest;
import com.mazelab.dto.CompareMazeResponse;
import com.mazelab.dto.GenerateMazeRequest;
import com.mazelab.dto.GenerateMazeResponse;
import com.mazelab.dto.SolveMazeRequest;
import com.mazelab.model.AlgorithmResult;
import com.mazelab.service.MazeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/maze")
public class MazeController {

    private final MazeService mazeService;

    public MazeController(MazeService mazeService) {
        this.mazeService = mazeService;
    }

    @PostMapping("/generate")
    public ResponseEntity<GenerateMazeResponse> generateMaze(@RequestBody GenerateMazeRequest request) {
        return ResponseEntity.ok(mazeService.generateMaze(request));
    }

    @PostMapping("/solve")
    public ResponseEntity<AlgorithmResult> solveMaze(@RequestBody SolveMazeRequest request) {
        return ResponseEntity.ok(mazeService.solveMaze(request));
    }

    @PostMapping("/compare")
    public ResponseEntity<CompareMazeResponse> compareAlgorithms(@RequestBody CompareMazeRequest request) {
        return ResponseEntity.ok(mazeService.compareAlgorithms(request));
    }
}
