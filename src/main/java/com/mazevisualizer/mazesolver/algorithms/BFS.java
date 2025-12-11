package com.mazevisualizer.mazesolver.algorithms;

import com.mazevisualizer.mazesolver.grid.Grid;

import java.util.*;

public class BFS {

    private Grid grid;

    public BFS(Grid grid) {
        this.grid = grid;
    }

    public static class Result {
        public List<int[]> visitedOrder;
        public List<int[]> path;

        public Result(List<int[]> visitedOrder, List<int[]> path) {
            this.visitedOrder = visitedOrder;
            this.path = path;
        }
    }

    public Result solve() {
        int startRow = grid.getStartRow(), startCol = grid.getStartCol();
        int endRow = grid.getEndRow(), endCol = grid.getEndCol();

        int rows = grid.getRows(), cols = grid.getCols();
        int[][] gridCells = grid.getCells();

        boolean[][] visited = new boolean[rows][cols];
        int[][][] prev = new int[rows][cols][2];

        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{startRow, startCol});
        visited[startRow][startCol] = true;

        List<int[]> visitedOrder = new ArrayList<>();
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};

        boolean found = false;
        while(!queue.isEmpty()) {
            int[] cur = queue.poll();
            int r = cur[0], c = cur[1];
            visitedOrder.add(new int[]{r,c});
            if (r==endRow && c==endCol) { found = true; break; }
            for(int[] d: dirs) {
                int newRows=r+d[0], newCols=c+d[1];
                if(newRows>=0 && newRows<rows && newCols>=0 && newCols<cols && gridCells[newRows][newCols]==0 && !visited[newRows][newCols]){
                    visited[newRows][newCols]=true;
                    prev[newRows][newCols][0]=r; prev[newRows][newCols][1]=c;
                    queue.add(new int[]{newRows,newCols});
                }
            }
        }

        List<int[]> path = new ArrayList<>();
        if(found){
            int r=endRow, c=endCol;
            while(!(r==startRow && c==startCol)){
                path.add(new int[]{r,c});
                int prevRow=prev[r][c][0], prevCol=prev[r][c][1];
                r=prevRow; c=prevCol;
            }
            Collections.reverse(path);
        }

        return new Result(visitedOrder, path);
    }
}
