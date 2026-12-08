module com.example.bandischool {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.bandischool to javafx.fxml;
    exports com.example.bandischool;
}