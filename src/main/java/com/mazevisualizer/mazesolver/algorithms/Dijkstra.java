package com.mazevisualizer.mazesolver.algorithms;

import com.mazevisualizer.mazesolver.grid.Grid;

import java.util.*;

public class Dijkstra {

    private Grid grid;

    public Dijkstra(Grid grid){ this.grid = grid; }

    public static class Result {
        public List<int[]> visitedOrder;
        public List<int[]> finalPath;

        public Result(List<int[]> visitedOrder, List<int[]> finalPath){
            this.visitedOrder = visitedOrder;
            this.finalPath = finalPath;
        }
    }

    public Result solve(){
        int startRow = grid.getStartRow(), startCol = grid.getStartCol();
        int endRow = grid.getEndRow(), endCol = grid.getEndCol();
        int rows = grid.getRows(), cols = grid.getCols();
        int[][] gridCells = grid.getCells();

        boolean[][] visited = new boolean[rows][cols];
        int[][] dist = new int[rows][cols];
        int[][][] prev = new int[rows][cols][2];
        for(int[] d: dist) Arrays.fill(d, Integer.MAX_VALUE);
        dist[startRow][startCol]=0;

        PriorityQueue<int[]> priorityQueue = new PriorityQueue<>(Comparator.comparingInt(a->a[2]));
        priorityQueue.add(new int[]{startRow, startCol, 0});
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
        List<int[]> visitedOrder = new ArrayList<>();

        while(!priorityQueue.isEmpty()){
            int[] current = priorityQueue.poll();
            int r=current[0], c=current[1];
            if(visited[r][c]) continue;
            visited[r][c]=true;
            visitedOrder.add(new int[]{r,c});
            if(r==endRow && c==endCol) break;

            for(int[] d: dirs){
                int newRow=r+d[0], newCol=c+d[1];
                if(newRow>=0 && newRow<rows && newCol>=0 && newCol<cols && gridCells[newRow][newCol]==0 && !visited[newRow][newCol]){
                    int nd=dist[r][c]+1;
                    if(nd<dist[newRow][newCol]){
                        dist[newRow][newCol]=nd;
                        prev[newRow][newCol][0]=r; prev[newRow][newCol][1]=c;
                        priorityQueue.add(new int[]{newRow,newCol,nd});
                    }
                }
            }
        }

        List<int[]> path = new ArrayList<>();
        int r=endRow, c=endCol;
        while(!(r==startRow && c==startCol)){
            path.add(new int[]{r,c});
            int prevRow=prev[r][c][0], prevCol=prev[r][c][1];
            r=prevRow; c=prevCol;
            if(grid.outOfBounds(r,c)) break;
        }
        Collections.reverse(path);
        return new Result(visitedOrder, path);
    }
}
