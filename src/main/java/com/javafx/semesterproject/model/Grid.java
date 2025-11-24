package com.javafx.semesterproject.model;

import java.util.ArrayList;
import java.util.List;

public class Grid {

    private Node[][] grid;
    private int rows;
    private int cols;

    public Grid(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;

        grid = new Node[rows][cols];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                grid[r][c] = new Node(r, c);
            }
        }
    }

    public Node getNode(int r, int c) {
        return grid[r][c];
    }

    public List<Node> getNeighbors(Node node) {
        List<Node> neighbors = new ArrayList<>();

        int r = node.getRow();
        int c = node.getCol();

        int[][] dirs = {
                {1,0}, {-1,0}, {0,1}, {0,-1}
        };

        for (int[] d : dirs) {
            int nr = r + d[0], nc = c + d[1];

            if (nr >= 0 && nr < rows && nc >= 0 && nc < cols) {
                Node neigh = grid[nr][nc];
                if (!neigh.isWall()) neighbors.add(neigh);
            }
        }

        return neighbors;
    }

    public void reset() {
        for (Node[] row : grid) {
            for (Node n : row) {
                n.distance = Integer.MAX_VALUE;
                n.fScore = Integer.MAX_VALUE;
                n.gScore = Integer.MAX_VALUE;
                n.parent = null;
            }
        }
    }
}
