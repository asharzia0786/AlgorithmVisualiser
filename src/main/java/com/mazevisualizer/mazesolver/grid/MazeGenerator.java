package com.mazevisualizer.mazesolver.grid;

import java.util.*;

public class MazeGenerator {

    private Grid grid;
    private Random random = new Random();

    public MazeGenerator(Grid grid) {
        this.grid = grid;
    }

    public void generate() {
        int[][] g = grid.getCells();
        int rows = grid.getRows();
        int cols = grid.getCols();

        // Fill all walls
        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++)
                g[r][c] = 1;

        DFSBasedMazeGenerator(1,1, g, rows, cols);

        grid.setStart(-1, -1);
        grid.setEnd(-1, -1);

        grid.setGenerated(true);

    }

    private void DFSBasedMazeGenerator(int r, int c, int[][] g, int rows, int cols) {
        // mark current cell as path (0 = path, 1 = wall)
        g[r][c] = 0;

        // Four possible directions: two steps because the intermediate cell is a wall.
        // We move by 2 to jump from one "cell" to another cell while leaving walls between them.
        List<int[]> dirs = Arrays.asList(
                new int[]{-2, 0}, // up 2
                new int[]{2, 0},  // down 2
                new int[]{0, -2}, // left 2
                new int[]{0, 2}   // right 2
        );

        // randomize order so each run is different
        Collections.shuffle(dirs);

        // try each direction in shuffled order
        for (int[] d : dirs) {
            int nr = r + d[0]; // neighbor row (two steps away)
            int nc = c + d[1]; // neighbor col (two steps away)

            // Check that neighbor is inside bounds and still a wall (unvisited).
            // Note: use >0 and <rows-1 so we don't touch the border cells if
            // border is intended to remain walls.
            if (nr > 0 && nr < rows - 1 && nc > 0 && nc < cols - 1 && g[nr][nc] == 1) {

                // Remove the wall between current cell and neighbor:
                // it's exactly halfway: r + d[0]/2, c + d[1]/2
                g[r + d[0] / 2][c + d[1] / 2] = 0;

                // recursively continue from the neighbor
                DFSBasedMazeGenerator(nr, nc, g, rows, cols);
            }
        }
    }


}
