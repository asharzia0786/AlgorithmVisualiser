package com.mazevisualizer.mazesolver.app;

import com.mazevisualizer.mazesolver.algorithms.*;
import com.mazevisualizer.mazesolver.grid.Grid;
import com.mazevisualizer.mazesolver.ui.GridCanvas;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.paint.Color;
import javafx.util.Duration;

import java.util.List;

public class MazeController {

    private Grid grid;
    private GridCanvas canvas;
    private BFS bfs;
    private DFS dfs;
    private Dijkstra dijkstra;

    private Timeline animationTimeline;

    public MazeController(Grid grid, GridCanvas canvas){
        this.grid=grid;
        this.canvas=canvas;
        this.bfs=new BFS(grid);
        this.dfs=new DFS(grid);
        this.dijkstra=new Dijkstra(grid);
    }

    public void runAlgorithm(String algo, int speed){
        canvas.clearAnimationColors();
        List<int[]> visited=null, path=null;

        switch(algo){
            case "BFS":
                BFS.Result bfsResult=bfs.solve();
                visited=bfsResult.visitedOrder; path=bfsResult.path; break;
            case "DFS":
                DFS.Result dfsResult=dfs.solve();
                visited=dfsResult.visitedOrder; path=dfsResult.path; break;
            case "Dijkstra":
                Dijkstra.Result dResult=dijkstra.solve();
                visited=dResult.visitedOrder; path=dResult.finalPath; break;
        }

        animatePath(visited,path,speed);
    }

    private void animatePath(List<int[]> visited,List<int[]> path,int speed){
        double msPerStep=1000.0/Math.max(1,speed);
        animationTimeline=new Timeline();
        animationTimeline.setCycleCount(1);

        for(int i=0;i<visited.size();i++){
            int[] cell=visited.get(i);
            animationTimeline.getKeyFrames().add(new KeyFrame(Duration.millis(i*msPerStep), e ->
                    canvas.fillCell(cell[0],cell[1],Color.LIGHTBLUE)));
        }

        animationTimeline.setOnFinished(e -> {
            Timeline pathTimeline=new Timeline();
            for(int i=0;i<path.size();i++){
                int[] cell=path.get(i);
                pathTimeline.getKeyFrames().add(new KeyFrame(Duration.millis(i*msPerStep), ev ->
                        canvas.fillCell(cell[0],cell[1],Color.YELLOW)));
            }
            pathTimeline.play();
        });

        animationTimeline.play();
    }

    public void pause(){ if(animationTimeline!=null) animationTimeline.pause(); }
    public void resume(){ if(animationTimeline!=null) animationTimeline.play(); }
}
