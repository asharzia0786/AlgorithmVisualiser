package com.mazevisualizer.mazesolver;

// Importing UI components and algorithm classes
import com.mazevisualizer.mazesolver.ui.ControlsPane;
import com.mazevisualizer.mazesolver.ui.GridCanvas;
import com.mazevisualizer.mazesolver.grid.Grid;
import com.mazevisualizer.mazesolver.grid.MazeGenerator;
import com.mazevisualizer.mazesolver.algorithms.BFS;
import com.mazevisualizer.mazesolver.algorithms.Dijkstra;
import com.mazevisualizer.mazesolver.algorithms.DFS;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;
import javafx.stage.Screen;
import javafx.stage.Stage;

/**
 * Main class for the Maze and Pathfinding Visualizer.
 * Handles UI setup, algorithm initialization, and user interactions.
 */
public class Main extends Application {

    // Instances of different pathfinding algorithms
    private Dijkstra dijkstra;
    private BFS bfs;
    private DFS dfs;

    @Override
    public void start(Stage primaryStage) {

        // Get the screen dimensions to size the window dynamically
        double screenWidth = Screen.getPrimary().getBounds().getWidth();
        double screenHeight = Screen.getPrimary().getBounds().getHeight();

        // Main layout container
        BorderPane root = new BorderPane();

        // Create the grid (21 rows x 39 columns)
        Grid grid = new Grid(21, 39);

        // Canvas to draw the maze and animations
        GridCanvas canvas = new GridCanvas(grid, screenWidth * 0.7, screenHeight * 0.8);

        // Controls in Side bar (buttons, sliders, and algorithm selector)
        ControlsPane controls = new ControlsPane();

        // Add controls to the left and canvas to the center of the BorderPane
        root.setLeft(controls);
        root.setCenter(canvas);

        // Bind canvas size to the window size (responsive resizing)
        canvas.widthProperty().bind(root.widthProperty().multiply(0.7));
        canvas.heightProperty().bind(root.heightProperty().multiply(0.8));

        // Initialize maze generator and algorithms
        MazeGenerator mazeGen = new MazeGenerator(grid);
        dijkstra = new Dijkstra(grid, canvas);
        bfs = new BFS(grid, canvas);
        dfs = new DFS(grid, canvas);

        // Generate Maze Button action
        controls.generateMazeButton.setOnAction(e -> {
            mazeGen.generate();  // Generate new maze

            // Reset all cells to white (clear any previous colors)
            Color[][] cellColors = new Color[grid.getRows()][grid.getCols()];
            for (int r = 0; r < grid.getRows(); r++)
                for (int c = 0; c < grid.getCols(); c++)
                    cellColors[r][c] = Color.WHITE;

            canvas.setCellColors(cellColors); // Apply colors
            canvas.redraw();                   // Redraw the canvas
        });

        // Helper Runnables for UI state changes during algorithm execution
        Runnable onStart = () -> controls.setControlsDisabledWhileRunning(true); // Disable controls while algorithm runs
        Runnable onFinish = () -> {
            controls.setControlsDisabledWhileRunning(false); // Re-enable controls after algorithm finishes
            controls.pauseResumeButton.setText("Pause");
            controls.pauseResumeButton.setDisable(true);     // Disable pause button when finished
        };

        // Run Algorithm Button action
        controls.runButton.setOnAction(e -> {

            // Check if maze has been generated
            if (!grid.isGenerated()) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Maze Not Generated");
                alert.setHeaderText(null);
                alert.setContentText("Please generate the maze before running the algorithm.");
                alert.showAndWait();
                return;
            }

            // Check if start and end points are selected
            if (grid.getStartRow() == -1 || grid.getEndRow() == -1) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Missing Points");
                alert.setHeaderText(null);
                alert.setContentText("Please select both START and END points on the grid before running the algorithm.");
                alert.showAndWait();
                return;
            }

            // Get selected algorithm and animation speed
            String algo = controls.algorithmCombo.getValue();
            int speed = (int) controls.speedSlider.getValue();

            // Clear previous animation colors but keep start/end markers
            canvas.clearAnimationColors();

            // Run the selected algorithm
            switch (algo) {
                case "Dijkstra":
                    dijkstra.solve(speed, onStart, onFinish);
                    break;
                case "BFS":
                    bfs.solve(speed, onStart, onFinish);
                    break;
                case "DFS":
                    dfs.solve(speed, onStart, onFinish);
                    break;
            }

            // Enable pause button for the running algorithm
            controls.pauseResumeButton.setDisable(false);
            controls.pauseResumeButton.setText("Pause");
        });

        // Pause/Resume Button action
        controls.pauseResumeButton.setOnAction(e -> {
            if (controls.pauseResumeButton.getText().equals("Pause")) {
                // Pause running algorithms
                if (dijkstra.isRunning()) dijkstra.pause();
                if (bfs.isRunning()) bfs.pause();
                if (dfs.isRunning()) dfs.pause();

                controls.pauseResumeButton.setText("Resume");

            } else {
                // Resume algorithms if paused
                if (!(dijkstra.isRunning() || bfs.isRunning() || dfs.isRunning())) {
                    dijkstra.resume();
                    bfs.resume();
                    dfs.resume();
                }
                controls.pauseResumeButton.setText("Pause");
            }
        });

        // Reset Button action
        controls.resetButton.setOnAction(e -> {
            // Stop any running animations
            dijkstra.stopAndClear();
            bfs.stopAndClear();
            dfs.stopAndClear();

            canvas.clearAnimationColors();          // Clear visualizations
            controls.setControlsDisabledWhileRunning(false); // Enable controls
            controls.pauseResumeButton.setDisable(true);
            controls.pauseResumeButton.setText("Pause");
        });

        // Create and set up the scene
        Scene scene = new Scene(root, screenWidth * 0.9, screenHeight * 0.85);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Pathfinding Visualizer");

        // Add CSS styling
        scene.getStylesheets().add(getClass().getResource("/com/mazevisualizer/mazesolver/controls.css").toExternalForm());

        // Set application icon
        Image icon = new Image(getClass().getResourceAsStream("maze.png"));
        primaryStage.getIcons().add(icon);

        // Show the main window
        primaryStage.show();
    }

    // Entry point
    public static void main(String[] args) {
        launch(args);
    }

}
