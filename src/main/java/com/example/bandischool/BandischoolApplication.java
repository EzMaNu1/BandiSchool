package com.example.bandischool;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class BandischoolApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(BandischoolApplication.class.getResource("/com/example/bandischool/view/clase-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1156, 553);
        stage.setTitle("Registro de clases BandiSchool");
        stage.setScene(scene);
        stage.show();
    }
}
