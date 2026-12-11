package com.example.xsimulation.View;

import com.example.xsimulation.Main;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.input.MouseEvent;

import java.io.IOException;

public class postsListAdminPanel {

    @FXML
    private Button backToAdminPanel;

    @FXML
    private ListView<?> postsListView;

    @FXML
    void backToAdminPanel(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("AdminPanel.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

}
