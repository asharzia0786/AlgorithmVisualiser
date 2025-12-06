package com.mazevisualizer.mazesolver.algorithms;

import java.util.List;

public class AlgorithmResult {
    public final List<int[]> visitedOrder;
    public final List<int[]> finalPath;

    public AlgorithmResult(List<int[]> visitedOrder, List<int[]> finalPath) {
        this.visitedOrder = visitedOrder;
        this.finalPath = finalPath;
    }
}
