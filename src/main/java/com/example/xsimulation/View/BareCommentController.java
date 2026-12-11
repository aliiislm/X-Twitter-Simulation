package com.example.xsimulation.View;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class BareCommentController {

    @FXML
    private Label commentTextLabel;

    @FXML
    private Label usernameLabel;

    public void setCommentData(String comment, String username){
        commentTextLabel.setText(comment);
        usernameLabel.setText(username);
    }

}
