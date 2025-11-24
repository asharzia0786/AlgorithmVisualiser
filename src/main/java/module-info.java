module com.javafx.semesterproject {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.javafx.semesterproject to javafx.fxml;
    exports com.javafx.semesterproject;
}