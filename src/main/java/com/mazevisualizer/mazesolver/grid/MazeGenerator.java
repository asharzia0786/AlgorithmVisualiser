package com.mazevisualizer.mazesolver.grid;

import java.util.*;

public class MazeGenerator {

    private Grid grid;
    private Random random = new Random();

    public MazeGenerator(Grid grid){ this.grid=grid; }

    public void generate(){
        int[][] gridCells = grid.getCells();
        int rows = grid.getRows(), cols = grid.getCols();

        for(int r=0;r<rows;r++) for(int c=0;c<cols;c++) gridCells[r][c]=1;

        DFSBasedMazeGenerator(1,1,gridCells,rows,cols);

        grid.setStart(-1,-1);
        grid.setEnd(-1,-1);
        grid.setGenerated(true);
    }

    private void DFSBasedMazeGenerator(int r,int c,int[][] g,int rows,int cols){
        g[r][c]=0;

        List<int[]> directions = Arrays.asList(
                new int[]{-2,0},new int[]{2,0},
                new int[]{0,-2},new int[]{0,2}
        );

        Collections.shuffle(directions);

        for(int[] d: directions){
            int newRows=r+d[0], newCols=c+d[1];
            if(newRows>0 && newRows<rows-1 && newCols>0 && newCols<cols-1 && g[newRows][newCols]==1){
                g[r+d[0]/2][c+d[1]/2]=0;
                DFSBasedMazeGenerator(newRows,newCols,g,rows,cols);
            }
        }
    }

}
