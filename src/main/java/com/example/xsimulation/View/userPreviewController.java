package com.example.xsimulation.View;

import com.example.xsimulation.Main;
import com.example.xsimulation.Model.User;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

import java.io.IOException;

public class userPreviewController {

    private User user;

    @FXML
    private ImageView chatImage;

    @FXML
    private Label receiverUsername;

    @FXML
    private ImageView userProfile;

    public void setUser(User user){
        this.user = user;
        receiverUsername.setText(user.getUsername());
    }

    @FXML
    void goToUserProfile(MouseEvent event) {

    }

    @FXML
    void startChatting(MouseEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(Main.class.getResource("ConversationView.fxml"));
        Scene scene = new Scene(loader.load());
        ConversationController controller = loader.getController();
        controller.setReceiver(user);
        Main.setScene(scene);
    }

}
