package com.example.demo;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;

import java.io.IOException;

public class MenuController {

    public void openPostScreen() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("postHardware.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 600);
        HelloApplication.getCentralStage().setTitle("POST");
        HelloApplication.getCentralStage().setScene(scene);
        HelloApplication.getCentralStage().show();
    }

    public void openGetByIdScreen() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("getByIdHardware.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 600);
        HelloApplication.getCentralStage().setTitle("GET by ID");
        HelloApplication.getCentralStage().setScene(scene);
        HelloApplication.getCentralStage().show();
    }

}
