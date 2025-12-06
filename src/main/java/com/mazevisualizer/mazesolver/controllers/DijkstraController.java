package com.mazevisualizer.mazesolver.controllers;

import com.mazevisualizer.mazesolver.algorithms.Dijkstra;
import com.mazevisualizer.mazesolver.grid.Grid;
import com.mazevisualizer.mazesolver.ui.GridCanvas;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import javafx.scene.paint.Color;

public class DijkstraController {

    private Grid grid;
    private GridCanvas canvas;
    private Timeline visitTimeline;
    private Timeline pathTimeline;

    public DijkstraController(Grid grid, GridCanvas canvas) {
        this.grid = grid;
        this.canvas = canvas;
    }

    public void run(int speed, Runnable onStart, Runnable onFinish) {
        onStart.run();

        Dijkstra solver = new Dijkstra(grid);
        Dijkstra.Result result = solver.solve(); // backend only

        animateVisits(result.visitedOrder, speed, () -> {
            animatePath(result.finalPath, speed, onFinish);
        });
    }

    private void animateVisits(java.util.List<int[]> order, int speed, Runnable whenDone) {
        visitTimeline = new Timeline();
        visitTimeline.setCycleCount(1);

        double ms = 1000.0 / Math.max(1, speed);

        for (int i = 0; i < order.size(); i++) {
            int[] cell = order.get(i);
            visitTimeline.getKeyFrames().add(new KeyFrame(
                    Duration.millis(i * ms),
                    e -> canvas.fillCell(cell[0], cell[1], Color.LIGHTBLUE)
            ));
        }

        visitTimeline.setOnFinished(e -> whenDone.run());
        visitTimeline.play();
    }

    private void animatePath(java.util.List<int[]> path, int speed, Runnable onFinish) {
        pathTimeline = new Timeline();
        pathTimeline.setCycleCount(1);

        double ms = 1000.0 / Math.max(1, speed);

        for (int i = 0; i < path.size(); i++) {
            int[] cell = path.get(i);
            pathTimeline.getKeyFrames().add(new KeyFrame(
                    Duration.millis(i * ms),
                    e -> canvas.fillCell(cell[0], cell[1], Color.YELLOW)
            ));
        }

        pathTimeline.setOnFinished(e -> {
            canvas.redraw();
            onFinish.run();
        });

        pathTimeline.play();
    }

    public void pause() {
        if (visitTimeline != null) visitTimeline.pause();
        if (pathTimeline != null) pathTimeline.pause();
    }

    public void resume() {
        if (visitTimeline != null) visitTimeline.play();
        if (pathTimeline != null) pathTimeline.play();
    }

    public void stop() {
        if (visitTimeline != null) visitTimeline.stop();
        if (pathTimeline != null) pathTimeline.stop();
    }
}
