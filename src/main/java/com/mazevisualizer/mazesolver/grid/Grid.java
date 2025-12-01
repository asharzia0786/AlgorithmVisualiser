package com.mazevisualizer.mazesolver.grid;

public class Grid {

    private int rows, cols;
    private int[][] grid;
    private boolean generated = false;

    private int startRow = -1, startCol = -1;
    private int endRow = -1, endCol = -1;

    public Grid(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        grid = new int[rows][cols];

        // default fill with walls
        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++)
                grid[r][c] = 1;
    }

    public int[][] getCells() { return grid; }

    public int getRows() { return rows; }
    public int getCols() { return cols; }

    public void setCell(int r, int c, int value) { grid[r][c] = value; }

    // start/end setters
    public void setStart(int r, int c) { startRow = r; startCol = c; }
    public void setEnd(int r, int c) { endRow = r; endCol = c; }

    public int getStartRow() { return startRow; }
    public int getStartCol() { return startCol; }
    public int getEndRow() { return endRow; }
    public int getEndCol() { return endCol; }

    public void setRows(int rows) {
        this.rows = rows;
    }

    public void setCols(int cols) {
        this.cols = cols;
    }

    public int getStart(){
        return startRow;
    }
    public int getEnd(){
        return endRow;
    }
    public void setGenerated(boolean value) { generated = value; }
    public boolean isGenerated() { return generated; }
}
