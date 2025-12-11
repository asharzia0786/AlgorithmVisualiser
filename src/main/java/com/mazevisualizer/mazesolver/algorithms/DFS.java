package com.mazevisualizer.mazesolver.algorithms;

import com.mazevisualizer.mazesolver.grid.Grid;

import java.util.*;

public class DFS {

    private Grid grid;

    public DFS(Grid grid) { this.grid = grid; }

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
        int[][] g = grid.getCells();

        boolean[][] visited = new boolean[rows][cols];
        int[][][] prev = new int[rows][cols][2];

        Stack<int[]> stack = new Stack<>();
        stack.push(new int[]{startRow, startCol});

        List<int[]> visitedOrder = new ArrayList<>();
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
        boolean found = false;

        while(!stack.isEmpty()){
            int[] cur = stack.pop();
            int r=cur[0], c=cur[1];
            if(visited[r][c]) continue;
            visited[r][c]=true;
            visitedOrder.add(new int[]{r,c});
            if(r==endRow && c==endCol){ found=true; break; }

            List<int[]> neighbors = new ArrayList<>();
            for(int[] d: dirs){
                int newRow=r+d[0], newCol=c+d[1];
                if(newRow>=0 && newRow<rows && newCol>=0 && newCol<cols && g[newRow][newCol]==0 && !visited[newRow][newCol]){
                    neighbors.add(new int[]{newRow,newCol});
                    prev[newRow][newCol][0]=r; prev[newRow][newCol][1]=c;
                }
            }
            Collections.shuffle(neighbors);
            for(int[] nb: neighbors) stack.push(nb);
        }

        List<int[]> path = new ArrayList<>();
        if(found){
            int r=endRow, c=endCol;
            while(!(r==startRow && c==startCol)){
                path.add(new int[]{r,c});
                int prevRow=prev[r][c][0], prevCols=prev[r][c][1];
                r=prevRow; c=prevCols;
            }
            Collections.reverse(path);
        }

        return new Result(visitedOrder, path);
    }
}
