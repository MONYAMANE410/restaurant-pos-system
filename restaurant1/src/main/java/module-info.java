module com.example.restaurant1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.restaurant1 to javafx.fxml;
    exports com.example.restaurant1;
}