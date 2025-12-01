module com.mazevisualizer.mazesolver {
    requires javafx.controls;
    requires javafx.fxml;

    // You only open/export packages that contain actual classes
    opens com.mazevisualizer.mazesolver.app to javafx.fxml;
    exports com.mazevisualizer.mazesolver.app;

    exports com.mazevisualizer.mazesolver.algorithms;
    exports com.mazevisualizer.mazesolver.grid;
    exports com.mazevisualizer.mazesolver.ui;

    opens com.mazevisualizer.mazesolver.ui to javafx.fxml;
}
