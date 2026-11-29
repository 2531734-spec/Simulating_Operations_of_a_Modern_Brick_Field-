module com.brickfield {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.brickfield to javafx.fxml;
    exports com.brickfield;
}
