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
        int sr = grid.getStartRow(), sc = grid.getStartCol();
        int er = grid.getEndRow(), ec = grid.getEndCol();
        int rows = grid.getRows(), cols = grid.getCols();
        int[][] g = grid.getCells();

        boolean[][] visited = new boolean[rows][cols];
        int[][] dist = new int[rows][cols];
        int[][][] prev = new int[rows][cols][2];
        for(int[] d: dist) Arrays.fill(d, Integer.MAX_VALUE);
        dist[sr][sc]=0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a->a[2]));
        pq.add(new int[]{sr, sc, 0});
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};
        List<int[]> visitedOrder = new ArrayList<>();

        while(!pq.isEmpty()){
            int[] cur = pq.poll();
            int r=cur[0], c=cur[1];
            if(visited[r][c]) continue;
            visited[r][c]=true;
            visitedOrder.add(new int[]{r,c});
            if(r==er && c==ec) break;

            for(int[] d: dirs){
                int nr=r+d[0], nc=c+d[1];
                if(nr>=0 && nr<rows && nc>=0 && nc<cols && g[nr][nc]==0 && !visited[nr][nc]){
                    int nd=dist[r][c]+1;
                    if(nd<dist[nr][nc]){
                        dist[nr][nc]=nd;
                        prev[nr][nc][0]=r; prev[nr][nc][1]=c;
                        pq.add(new int[]{nr,nc,nd});
                    }
                }
            }
        }

        List<int[]> path = new ArrayList<>();
        int r=er, c=ec;
        while(!(r==sr && c==sc)){
            path.add(new int[]{r,c});
            int pr=prev[r][c][0], pc=prev[r][c][1];
            r=pr; c=pc;
            if(grid.outOfBounds(r,c)) break;
        }
        Collections.reverse(path);
        return new Result(visitedOrder, path);
    }
}
