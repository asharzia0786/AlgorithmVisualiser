package com.mazevisualizer.mazesolver.ui;

import com.mazevisualizer.mazesolver.grid.Grid;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class GridCanvas extends Canvas {

    private Grid grid;
    private boolean selectingStart = true;
    private Color[][] cellColors;

    public GridCanvas(Grid grid, double width, double height) {
        super(width, height);
        this.grid = grid;

        cellColors = new Color[grid.getRows()][grid.getCols()];
        for (int r=0; r<grid.getRows(); r++)
            for (int c=0; c<grid.getCols(); c++)
                cellColors[r][c] = Color.WHITE;

        widthProperty().addListener(e -> redraw());
        heightProperty().addListener(e -> redraw());

        setOnMouseClicked(e -> {
            double cw = getWidth() / grid.getCols();
            double ch = getHeight() / grid.getRows();

            int c = (int)(e.getX() / cw);
            int r = (int)(e.getY() / ch);

            if (grid.getCells()[r][c] == 1) return;

            if (selectingStart) grid.setStart(r,c);
            else grid.setEnd(r,c);

            selectingStart = !selectingStart;
            redraw();
        });
    }

    public void setCellColors(Color[][] cellColors) {
        this.cellColors = cellColors;
    }

    public void redraw() {
        GraphicsContext gc = getGraphicsContext2D();
        gc.clearRect(0,0,getWidth(),getHeight());

        double cw = getWidth() / grid.getCols();
        double ch = getHeight() / grid.getRows();

        // Draw cells
        for (int r=0; r<grid.getRows(); r++) {
            for (int c=0; c<grid.getCols(); c++) {

                if (grid.getCells()[r][c] == 1) {
                    gc.setFill(Color.BLACK);
                    gc.fillRect(c*cw, r*ch, cw, ch);
                    continue;
                }

                // Use animation buffer color
                Color fill = cellColors[r][c] == null ? Color.WHITE : cellColors[r][c];

                gc.setFill(fill);
                gc.fillRect(c*cw, r*ch, cw, ch);
            }
        }

        // Draw gridlines
        gc.setStroke(Color.GRAY);
        gc.setLineWidth(0.3);
        for (int i = 0; i <= grid.getCols(); i++)
            gc.strokeLine(i*cw, 0, i*cw, getHeight());
        for (int i = 0; i <= grid.getRows(); i++)
            gc.strokeLine(0, i*ch, getWidth(), i*ch);

        // Draw start/end on top: BOTH RED with bold WHITE A/B
        drawStartEndOverlay();
    }

    private void drawStartEndOverlay() {
        GraphicsContext gc = getGraphicsContext2D();
        double cw = getWidth() / grid.getCols();
        double ch = getHeight() / grid.getRows();

        // Start
        if (grid.getStartRow() != -1) {
            int r = grid.getStartRow(), c = grid.getStartCol();
            gc.setFill(Color.GREEN);
            gc.fillRect(c*cw, r*ch, cw, ch);

            gc.setFill(Color.WHITE);
            gc.setFont(Font.font("System", FontWeight.BOLD, Math.min(cw, ch) * 0.6));
            gc.fillText("A", c*cw + cw*0.28, r*ch + ch*0.68);
        }

        // End
        if (grid.getEndRow() != -1) {
            int r = grid.getEndRow(), c = grid.getEndCol();
            gc.setFill(Color.RED);
            gc.fillRect(c*cw, r*ch, cw, ch);

            gc.setFill(Color.WHITE);
            gc.setFont(Font.font("System", FontWeight.BOLD, Math.min(cw, ch) * 0.6));
            gc.fillText("B", c*cw + cw*0.28, r*ch + ch*0.68);
        }
    }

    /**
     * Safely set the animation color for a cell. Will NOT override start/end cells.
     */
    public void fillCell(int r, int c, Color color) {
        if (r == grid.getStartRow() && c == grid.getStartCol()) return;
        if (r == grid.getEndRow() && c == grid.getEndCol()) return;

        cellColors[r][c] = color;

        GraphicsContext gc = getGraphicsContext2D();
        double cw = getWidth() / grid.getCols();
        double ch = getHeight() / grid.getRows();

        gc.setFill(color);
        gc.fillRect(c*cw, r*ch, cw, ch);

        gc.setStroke(Color.GRAY);
        gc.strokeRect(c*cw, r*ch, cw, ch);

        // redraw start/end overlay to keep them visible on top
        drawStartEndOverlay();
    }

    /**
     * Clear only animation buffer (keeps start/end and walls intact)
     */
    public void clearAnimationColors() {
        for (int r=0; r<grid.getRows(); r++)
            for (int c=0; c<grid.getCols(); c++)
                cellColors[r][c] = Color.WHITE;
        redraw();
    }

}
