package com.example.xsimulation;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {

    private static Stage mainStage;

    @Override
    public void start(Stage stage) throws IOException {

        mainStage = stage;
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("SignUpPage.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        mainStage.setTitle("X SIMULATION PROJECT");
        mainStage.setScene(scene);
        mainStage.show();
    }

    public static void main(String[] args){
        launch();
    }

    public static void setScene(Scene scene){
        mainStage.setScene(scene);
    }
}
