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
        int sr = grid.getStartRow(), sc = grid.getStartCol();
        int er = grid.getEndRow(), ec = grid.getEndCol();
        int rows = grid.getRows(), cols = grid.getCols();
        int[][] g = grid.getCells();

        boolean[][] visited = new boolean[rows][cols];
        int[][][] prev = new int[rows][cols][2];

        Stack<int[]> stack = new Stack<>();
        stack.push(new int[]{sr, sc});

        List<int[]> visitedOrder = new ArrayList<>();
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
        boolean found = false;

        while(!stack.isEmpty()){
            int[] cur = stack.pop();
            int r=cur[0], c=cur[1];
            if(visited[r][c]) continue;
            visited[r][c]=true;
            visitedOrder.add(new int[]{r,c});
            if(r==er && c==ec){ found=true; break; }

            List<int[]> neighbors = new ArrayList<>();
            for(int[] d: dirs){
                int nr=r+d[0], nc=c+d[1];
                if(nr>=0 && nr<rows && nc>=0 && nc<cols && g[nr][nc]==0 && !visited[nr][nc]){
                    neighbors.add(new int[]{nr,nc});
                    prev[nr][nc][0]=r; prev[nr][nc][1]=c;
                }
            }
            Collections.shuffle(neighbors);
            for(int[] nb: neighbors) stack.push(nb);
        }

        List<int[]> path = new ArrayList<>();
        if(found){
            int r=er, c=ec;
            while(!(r==sr && c==sc)){
                path.add(new int[]{r,c});
                int pr=prev[r][c][0], pc=prev[r][c][1];
                r=pr; c=pc;
            }
            Collections.reverse(path);
        }

        return new Result(visitedOrder, path);
    }
}
