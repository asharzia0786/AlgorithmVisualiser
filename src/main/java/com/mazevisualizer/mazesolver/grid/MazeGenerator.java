package com.mazevisualizer.mazesolver.grid;

import java.util.*;

public class MazeGenerator {

    private Grid grid;
    private Random random = new Random();

    public MazeGenerator(Grid grid){ this.grid=grid; }

    public void generate(){
        int[][] g = grid.getCells();
        int rows = grid.getRows(), cols = grid.getCols();

        for(int r=0;r<rows;r++) for(int c=0;c<cols;c++) g[r][c]=1;

        DFSBasedMazeGenerator(1,1,g,rows,cols);

        grid.setStart(-1,-1);
        grid.setEnd(-1,-1);
        grid.setGenerated(true);
    }

    private void DFSBasedMazeGenerator(int r,int c,int[][] g,int rows,int cols){
        g[r][c]=0;
        List<int[]> dirs = Arrays.asList(new int[]{-2,0},new int[]{2,0},new int[]{0,-2},new int[]{0,2});
        Collections.shuffle(dirs);

        for(int[] d: dirs){
            int nr=r+d[0], nc=c+d[1];
            if(nr>0 && nr<rows-1 && nc>0 && nc<cols-1 && g[nr][nc]==1){
                g[r+d[0]/2][c+d[1]/2]=0;
                DFSBasedMazeGenerator(nr,nc,g,rows,cols);
            }
        }
    }
}
