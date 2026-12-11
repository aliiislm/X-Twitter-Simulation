package com.example.xsimulation.View;

import com.example.xsimulation.Controller.UserController;
import com.example.xsimulation.Main;
import com.example.xsimulation.Model.SessionManager;
import com.example.xsimulation.Model.User;
import com.example.xsimulation.server.repository.IRepository;
import com.example.xsimulation.server.repository.UserRepository;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class usersListController {

    private UserController userController = new UserController();

    @FXML
    private Button backButton;

    @FXML
    private VBox usersVBox;


    @FXML
    public void initialize() throws IOException {
        UserRepository repository = UserRepository.getInstance();
        for(User user : repository.findAll()){
            FXMLLoader loader = new FXMLLoader(Main.class.getResource("userPreviewView.fxml"));
            AnchorPane pane = loader.load();
            userPreviewController controller = loader.getController();
            controller.setUser(user);
            usersVBox.getChildren().add(pane);
        }
    }

    @FXML
    void goBack(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("HomeView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

}
