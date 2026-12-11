package com.example.xsimulation.View;

import com.example.xsimulation.Controller.AdminController;
import com.example.xsimulation.Controller.UserController;
import com.example.xsimulation.Exception.AuthenticationException;
import com.example.xsimulation.Main;
import com.example.xsimulation.Model.Admin;
import com.example.xsimulation.Model.SessionManager;
import com.example.xsimulation.Model.User;
import com.example.xsimulation.network.ChatClient;
import com.example.xsimulation.network.NetworkPacket;
import com.example.xsimulation.network.RequestType;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;

import java.io.IOException;

public class LoginPageController {

    private AdminController admin = new AdminController();
    private UserController userController = new UserController();

    @FXML
    private Button loginButton;

    @FXML
    private PasswordField passwordField;

    @FXML
    private TextField usernameOrEmailField;

    @FXML
    private Label signUpLabek;

    @FXML
    void login(MouseEvent event) throws IOException {

        try {
            User user = userController.Login(usernameOrEmailField.getText(), passwordField.getText());
            if (admin.adminLogin(usernameOrEmailField.getText(), passwordField.getText())) {
                FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("AdminPanel.fxml"));
                Scene scene = new Scene(fxmlLoader.load());
                Main.setScene(scene);
            }
            if (user != null) {
                SessionManager.getInstance().setCurrentUser(user);
                ChatClient client = new ChatClient();
                client.connect();
                SessionManager.getInstance().setChatClient(client);
                client.sendPacket(new NetworkPacket(RequestType.CONNECT, user.getId()));
                FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("HomeView.fxml"));
                Scene scene = new Scene(fxmlLoader.load());
                Main.setScene(scene);
            }
        } catch (AuthenticationException e) {
            showAlert(e.getMessage());
        }
    }

    @FXML
    void goToSignupPage(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("SignUpPage.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    private void showAlert(String errorMessage) {
        Alert error = new Alert(Alert.AlertType.ERROR);
        error.setTitle("Error!");
        error.setContentText(errorMessage);
        error.showAndWait();
    }
}
