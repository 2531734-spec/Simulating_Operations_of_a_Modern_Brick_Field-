module com.example.Simulating_Operations_of_a_Modern_Brick_Field {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.Simulating_Operations_of_a_Modern_Brick_Field to javafx.fxml;
    exports com.example.Simulating_Operations_of_a_Modern_Brick_Field;
}