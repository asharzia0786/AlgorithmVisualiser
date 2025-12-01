package com.mazevisualizer.mazesolver.algorithms;

import com.mazevisualizer.mazesolver.grid.Grid;
import com.mazevisualizer.mazesolver.ui.GridCanvas;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.paint.Color;
import javafx.util.Duration;

import java.util.*;

public class Dijkstra {

    private Grid grid;
    private GridCanvas canvas;

    // timeline for the whole animation (visited cells); one per run
    private Timeline visitTimeline;
    // timeline for final path animation
    private Timeline pathTimeline;

    // state to allow pause/resume
    public Dijkstra(Grid grid, GridCanvas canvas) {
        this.grid = grid;
        this.canvas = canvas;
    }

    public void solve(int speed, Runnable onStart, Runnable onFinish) {
        // onStart/onFinish are callbacks for UI to disable/enable controls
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
        int[][] dist = new int[rows][cols];
        int[][][] prev = new int[rows][cols][2];

        for (int[] d : dist) Arrays.fill(d, Integer.MAX_VALUE);
        dist[sr][sc] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[2]));
        pq.add(new int[]{sr,sc,0});

        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
        List<int[]> anim = new ArrayList<>();

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int r = cur[0], c = cur[1];

            if (visited[r][c]) continue;
            visited[r][c] = true;
            anim.add(new int[]{r,c});

            if (r == er && c == ec) break;

            for (int[] d : dirs) {
                int nr = r+d[0], nc = c+d[1];
                if (nr>=0 && nr<rows && nc>=0 && nc<cols && g[nr][nc]==0 && !visited[nr][nc]) {
                    int nd = dist[r][c] + 1;
                    if (nd < dist[nr][nc]) {
                        dist[nr][nc] = nd;
                        prev[nr][nc][0] = r;
                        prev[nr][nc][1] = c;
                        pq.add(new int[]{nr,nc,nd});
                    }
                }
            }
        }

        // Build visit timeline with fading
        double msPerStep = 1000.0 / Math.max(1, speed); // speed range 1..100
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

        // After all visits finish, show final path animation
        visitTimeline.setOnFinished(e -> {
            drawFinalPath(prev, Math.max(1, speed), onFinish);
        });

        visitTimeline.play();
    }

    private void drawFinalPath(int[][][] prev, int speed, Runnable onFinish) {
        // reconstruct path from end to start
        List<int[]> path = new ArrayList<>();
        int r = grid.getEndRow(), c = grid.getEndCol();
        while (!(r == grid.getStartRow() && c == grid.getStartCol())) {
            path.add(new int[]{r,c});
            int pr = prev[r][c][0];
            int pc = prev[r][c][1];
            r = pr; c = pc;

            // safety: avoid infinite loop if prev not set (no path)
            if (r==0 && c==0 && grid.getStartRow()!=0 && grid.getStartCol()!=0 && path.size()>grid.getRows()*grid.getCols()) break;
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
