package com.mazevisualizer.mazesolver.app;

import com.mazevisualizer.mazesolver.grid.*;
import com.mazevisualizer.mazesolver.ui.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;
import javafx.stage.Screen;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage){
        double screenWidth=Screen.getPrimary().getBounds().getWidth();
        double screenHeight=Screen.getPrimary().getBounds().getHeight();

        BorderPane root=new BorderPane();
        Grid grid=new Grid(21,39);
        GridCanvas canvas=new GridCanvas(grid,screenWidth*0.7,screenHeight*0.8);
        ControlsPane controls=new ControlsPane();
        MazeController controller=new MazeController(grid,canvas);

        root.setLeft(controls); root.setCenter(canvas);
        canvas.widthProperty().bind(root.widthProperty().multiply(0.7));
        canvas.heightProperty().bind(root.heightProperty().multiply(0.8));

        MazeGenerator mazeGen=new MazeGenerator(grid);
        controls.generateMazeButton.setOnAction(e->{
            mazeGen.generate();
            canvas.clearAnimationColors();
            canvas.redraw();
        });

        Runnable onStart=()->controls.setControlsDisabledWhileRunning(true);
        Runnable onFinish=()->controls.setControlsDisabledWhileRunning(false);

        controls.runButton.setOnAction(e->{
            if(!grid.isGenerated()){
                Alert a=new Alert(Alert.AlertType.WARNING);
                a.setContentText("Generate maze first"); a.showAndWait(); return;
            }
            if(grid.getStartRow()==-1||grid.getEndRow()==-1){
                Alert a=new Alert(Alert.AlertType.WARNING);
                a.setContentText("Select START and END points"); a.showAndWait(); return;
            }
            onStart.run();
            controller.runAlgorithm(controls.algorithmCombo.getValue(),(int)controls.speedSlider.getValue());
            onFinish.run();
        });

        controls.pauseResumeButton.setOnAction(e->{
            if(controls.pauseResumeButton.getText().equals("Pause")){
                controller.pause();
                controls.pauseResumeButton.setText("Resume");
            } else {
                controller.resume();
                controls.pauseResumeButton.setText("Pause");
            }
        });

        controls.resetButton.setOnAction(e->{
            controller.pause();
            canvas.clearAnimationColors();
            controls.setControlsDisabledWhileRunning(false);
        });

        Scene scene=new Scene(root,screenWidth*0.9,screenHeight*0.85);
        scene.getStylesheets().add(getClass().getResource("/com/mazevisualizer/mazesolver/controls.css").toExternalForm());
        Image icon=new Image(getClass().getResourceAsStream("/com/mazevisualizer/mazesolver/maze.png"));
        primaryStage.getIcons().add(icon);
        primaryStage.setTitle("Pathfinding Visualizer");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args){ launch(args); }
}
