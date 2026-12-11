package com.example.xsimulation.View;

import com.example.xsimulation.Main;
import com.example.xsimulation.Model.User;
import com.example.xsimulation.Model.Database;
import com.example.xsimulation.Model.SessionManager;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

import java.io.IOException;

public class EditProfileController {

    private User currentUser;

    @FXML
    public void initialize(){
        currentUser = SessionManager.getInstance().getCurrentUser();
    }

    @FXML
    private TextField editBiography;

    @FXML
    private TextField editEmail;

    @FXML
    private TextField editFIrstName;

    @FXML
    private TextField editLastName;

    @FXML
    private TextField editPassword;

    @FXML
    private Button savedEditsButton;

    @FXML
    void saveEdits(MouseEvent event) throws IOException {

        if(editBiography.getText()!=null) {
            currentUser.setBiography(editBiography.getText());
        }
        if(editFIrstName.getText()!=null) {
            currentUser.setFirstName(editFIrstName.getText());
        }
        if(editLastName.getText()!=null) {
            currentUser.setLastName(editLastName.getText());
        }
        if (editPassword.getText()!=null) {
            currentUser.setPassword(editPassword.getText());
        }
        if(editEmail.getText()!=null) {
            currentUser.setEmail(editEmail.getText());
        }

        Database.updateUser(currentUser);
        SessionManager.getInstance().setCurrentUser(currentUser);

        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("MyAccountView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

}
