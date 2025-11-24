package com.javafx.semesterproject.model;


public class Node {
    private final int row;
    private final int col;

    private boolean isWall = false;

    // For pathfinding
    public int distance = Integer.MAX_VALUE;   // For Dijkstra
    public int gScore = Integer.MAX_VALUE;     // For A*
    public int fScore = Integer.MAX_VALUE;     // For A*

    public Node parent; // to reconstruct path

    public Node(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() { return row; }
    public int getCol() { return col; }

    public boolean isWall() { return isWall; }
    public void setWall(boolean wall) { isWall = wall; }
}

