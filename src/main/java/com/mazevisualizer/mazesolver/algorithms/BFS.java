package com.mazevisualizer.mazesolver.algorithms;

import com.mazevisualizer.mazesolver.grid.Grid;
import com.mazevisualizer.mazesolver.ui.GridCanvas;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.paint.Color;
import javafx.util.Duration;

import java.util.*;

public class BFS {

    private Grid grid;
    private GridCanvas canvas;

    private Timeline visitTimeline;
    private Timeline pathTimeline;

    public BFS(Grid grid, GridCanvas canvas) {
        this.grid = grid;
        this.canvas = canvas;
    }

    public void solve(int speed, Runnable onStart, Runnable onFinish) {
        if (visitTimeline != null && visitTimeline.getStatus() == javafx.animation.Animation.Status.RUNNING) return;

        onStart.run();

        int sr = grid.getStartRow(), sc = grid.getStartCol();
        int er = grid.getEndRow(), ec = grid.getEndCol();
        if (sr == -1 || er == -1) {
            onFinish.run();
            return;
        }

        int rows = grid.getRows(), cols = grid.getCols();
        int[][] g = grid.getCells();

        boolean[][] visited = new boolean[rows][cols];
        int[][][] prev = new int[rows][cols][2];

        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{sr, sc});
        visited[sr][sc] = true;

        List<int[]> anim = new ArrayList<>();

        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
        boolean found = false;

        while (!q.isEmpty()) {
            int[] cur = q.remove();
            int r = cur[0], c = cur[1];
            anim.add(new int[]{r,c});

            if (r == er && c == ec) { found = true; break; }

            for (int[] d : dirs) {
                int nr = r + d[0], nc = c + d[1];
                if (nr>=0 && nr<rows && nc>=0 && nc<cols && g[nr][nc]==0 && !visited[nr][nc]) {
                    visited[nr][nc] = true;
                    prev[nr][nc][0] = r;
                    prev[nr][nc][1] = c;
                    q.add(new int[]{nr,nc});
                }
            }
        }

        double msPerStep = 1000.0 / Math.max(1, speed);
        visitTimeline = new Timeline();
        visitTimeline.setCycleCount(1);

        for (int i = 0; i < anim.size(); i++) {
            int[] cell = anim.get(i);
            double baseTime = i * msPerStep;

            visitTimeline.getKeyFrames().add(new KeyFrame(
                    Duration.millis(baseTime),
                    e -> canvas.fillCell(cell[0], cell[1], Color.color(0.68, 0.85, 0.9, 1.0)) // solid blue
            ));
        }


        visitTimeline.setOnFinished(e -> {
            drawFinalPath(prev, Math.max(1, speed), onFinish);
        });

        visitTimeline.play();
    }

    private void drawFinalPath(int[][][] prev, int speed, Runnable onFinish) {
        List<int[]> path = new ArrayList<>();
        int r = grid.getEndRow(), c = grid.getEndCol();
        while (!(r == grid.getStartRow() && c == grid.getStartCol())) {
            path.add(new int[]{r,c});
            int pr = prev[r][c][0];
            int pc = prev[r][c][1];
            r = pr; c = pc;
            if (path.size() > grid.getRows() * grid.getCols()) break;
        }
        Collections.reverse(path);

        double msPerStep = 1000.0 / Math.max(1, speed);
        pathTimeline = new Timeline();
        pathTimeline.setCycleCount(1);

        for (int i = 0; i < path.size(); i++) {
            int[] cell = path.get(i);
            double baseTime = i * msPerStep;
            pathTimeline.getKeyFrames().add(new KeyFrame(
                    Duration.millis(baseTime),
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
        if (visitTimeline != null && visitTimeline.getStatus() == javafx.animation.Animation.Status.PAUSED) visitTimeline.play();
        if (pathTimeline != null && pathTimeline.getStatus() == javafx.animation.Animation.Status.PAUSED) pathTimeline.play();
    }

    public boolean isRunning() {
        boolean a = visitTimeline != null && visitTimeline.getStatus() == javafx.animation.Animation.Status.RUNNING;
        boolean b = pathTimeline != null && pathTimeline.getStatus() == javafx.animation.Animation.Status.RUNNING;
        return a || b;
    }

    public void stopAndClear() {
        if (visitTimeline != null) visitTimeline.stop();
        if (pathTimeline != null) pathTimeline.stop();
        visitTimeline = null;
        pathTimeline = null;
    }
}
