package com.example.xsimulation.View;

import com.example.xsimulation.Controller.UserController;
import com.example.xsimulation.Exception.AuthenticationException;
import com.example.xsimulation.Main;
import com.example.xsimulation.Model.User;
import com.example.xsimulation.Model.Database;
import com.example.xsimulation.Model.SessionManager;
import com.example.xsimulation.server.repository.IRepository;
import com.example.xsimulation.server.repository.UserRepository;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;

public class SignUpPageController {

    UserController userController;

    @FXML
    private DatePicker birthDateTextField;

    @FXML
    private PasswordField confirmPasswordField;

    @FXML
    private TextField emailTextField;

    @FXML
    private TextField firstNameTextField;

    @FXML
    private TextField lastNmaeTextField;

    @FXML
    private Label loginLabel;

    @FXML
    private TextField phoneNumberTextField;

    @FXML
    private Button signUpButton;

    @FXML
    private PasswordField signUpPasswordField;

    @FXML
    private TextField signUpUsername;

    @FXML
    private VBox signUpVbox;

    @FXML
    void login(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("LoginPage.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    void signUp(MouseEvent event) throws IOException, AuthenticationException {
        String output;
        try {
            userController = new UserController();
            output = userController.signUp(firstNameTextField.getText(),
                    lastNmaeTextField.getText(), phoneNumberTextField.getText(),
                    signUpUsername.getText(), Date.valueOf(birthDateTextField.getValue()),
                    signUpPasswordField.getText(), confirmPasswordField.getText(),
                    emailTextField.getText());
            if (output.equals("Sign Up Completed Successfully!")) {
                SessionManager.getInstance().setCurrentUser(userController.getCurrentCreatedUser());
                FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("FavoriteHashtags.fxml"));
                Scene scene = new Scene(fxmlLoader.load());
                Main.setScene(scene);
            }
        }
        catch (AuthenticationException e){
            showAlert(e.getMessage());
        }
    }


    private void showAlert(String errorMessage) {
        Alert error = new Alert(Alert.AlertType.ERROR);
        error.setTitle("Error!");
        error.setContentText(errorMessage);
        error.showAndWait();
    }

}
