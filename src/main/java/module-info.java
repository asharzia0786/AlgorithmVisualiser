module com.mazevisualizer.mazesolver {
    requires javafx.controls;
    requires javafx.fxml;



    opens com.mazevisualizer.mazesolver to javafx.fxml;
    exports com.mazevisualizer.mazesolver;
}