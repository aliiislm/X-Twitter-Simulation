package com.example.xsimulation.View;

import com.example.xsimulation.Main;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

import java.io.IOException;

public class SearchBarController {

    @FXML
    private Button backToHomeBuutton;

    @FXML
    private Button searchButton;

    @FXML
    private ComboBox<?> searchComboBox;

    @FXML
    private TextField searchTextField;

    @FXML
    void backToHome(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("HomeView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    void search(MouseEvent event) {

    }

}
