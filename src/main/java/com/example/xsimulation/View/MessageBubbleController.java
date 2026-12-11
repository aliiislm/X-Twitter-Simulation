package com.example.xsimulation.View;

import com.example.xsimulation.Model.User;
import com.example.xsimulation.Model.chatMessage;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MessageBubbleController {

    @FXML
    private Label textLabel;


    @FXML
    private Label sendTimeLabel;

    @FXML
    private Label usernameLabel;

    public void setMessage(chatMessage message, User sender){
        usernameLabel.setText(sender.getUsername());
        textLabel.setText(message.getContent());
        sendTimeLabel.setText(message.getSendTime().toString());
    }
}
