package com.unpri.charactermanager;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class CharacterManagerApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(
                CharacterManagerApp.class.getResource(
                        "/com/unpri/charactermanager/view/CharacterView.fxml"
                )
        );

        Scene scene = new Scene(loader.load());

        stage.setTitle("Character Manager v0.8");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}