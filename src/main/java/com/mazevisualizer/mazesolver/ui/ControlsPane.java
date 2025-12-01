package com.mazevisualizer.mazesolver.ui;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class ControlsPane extends VBox {

    public Button generateMazeButton;
    public ComboBox<String> algorithmCombo;
    public Button runButton;
    public Button pauseResumeButton;
    public Button resetButton;
    public Slider speedSlider;

    public ControlsPane() {
        setPadding(new Insets(10));
        setSpacing(12);
        setStyle("-fx-background-color: #f0f0f0;");

        generateMazeButton = new Button("Generate Maze");

        Label algoLabel = new Label("Select Algorithm:");
        algorithmCombo = new ComboBox<>();
        algorithmCombo.getItems().addAll("Dijkstra", "BFS", "DFS");
        algorithmCombo.getSelectionModel().selectFirst();

        runButton = new Button("Run");
        pauseResumeButton = new Button("Pause");
        pauseResumeButton.setDisable(true);   // enabled only during run

        resetButton = new Button("Reset");

        Label speedLabel = new Label("Speed:");
        // smoother slider 1..100
        speedSlider = new Slider(1, 100, 50);
        speedSlider.setShowTickMarks(true);
        speedSlider.setShowTickLabels(true);
        speedSlider.setMajorTickUnit(10);
        speedSlider.setMinorTickCount(4);
        speedSlider.setBlockIncrement(1);


        getChildren().addAll(
                algoLabel,
                algorithmCombo,
                generateMazeButton,
                speedLabel,
                speedSlider,
                new HBox(10, runButton, pauseResumeButton, resetButton)
        );

        this.getStyleClass().add("controls");
    }

    /**
     * Convenience to enable/disable controls while an algorithm is running.
     * The speedSlider remains enabled.
     */
    public void setControlsDisabledWhileRunning(boolean running) {
        generateMazeButton.setDisable(running);
        algorithmCombo.setDisable(running);
        speedSlider.setDisable(running);
        runButton.setDisable(running);
        resetButton.setDisable(running);
        pauseResumeButton.setDisable(!running); // pause only relevant while running
    }

}
