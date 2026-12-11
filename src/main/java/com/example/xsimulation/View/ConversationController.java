package com.example.xsimulation.View;

import com.example.xsimulation.Controller.UserController;
import com.example.xsimulation.Main;
import com.example.xsimulation.Model.SessionManager;
import com.example.xsimulation.Model.User;
import com.example.xsimulation.Model.chatMessage;
import com.example.xsimulation.network.ChatClient;
import com.example.xsimulation.network.NetworkPacket;
import com.example.xsimulation.network.RequestType;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.ArrayList;

public class ConversationController {

    private User receiver;
    private User currentUser;
    private ChatClient client;

    @FXML
    private VBox conversationVBox;

    @FXML
    private ScrollPane conversationScrollPane;

    @FXML
    private TextField messageTextFIeld;

    @FXML
    private Label reveiverUsername;

    @FXML
    private Button sendMessageButton;

    @FXML
    private Button backToHomeButton;

    public void initialize(){
        currentUser = SessionManager.getInstance().getCurrentUser();
        client = SessionManager.getInstance().getChatClient();
    }

    public void setReceiver(User receiver) {
        this.receiver = receiver;
        reveiverUsername.setText(receiver.getUsername());
        startListening();
        client.sendPacket(new NetworkPacket(RequestType.SYNC_HISTORY, receiver.getId()));
    }


    @FXML
    void goToUserProfile(MouseEvent event) {

    }

    @FXML
    void sendMessage(MouseEvent event) {
        String text = messageTextFIeld.getText().trim();
        if (text.isEmpty()) {
            return;
        }
        chatMessage message = new chatMessage(text, currentUser.getId(), receiver.getId());
        client.sendPacket(new NetworkPacket(RequestType.SEND, message));
        messageTextFIeld.clear();
    }

    private void addMessage(chatMessage message, User sender) throws IOException {
        FXMLLoader loader = new FXMLLoader(Main.class.getResource("MessageBubbleView.fxml"));
        AnchorPane bubble = loader.load();
        MessageBubbleController controller = loader.getController();
        controller.setMessage(message, sender);
        conversationVBox.getChildren().add(bubble);
        conversationScrollPane.layout();
        conversationScrollPane.setVvalue(1.0);
    }

    private void handlePacket(NetworkPacket packet) {
        if (packet.getRequestType() == RequestType.SEND) {
            chatMessage message = (chatMessage) packet.getData();
            User sender = new UserController().findUserById(message.getSenderId());
            try {
                addMessage(message, sender);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        else if (packet.getRequestType() == RequestType.SYNC_HISTORY) {
            ArrayList<chatMessage> history = (ArrayList<chatMessage>) packet.getData();
            conversationVBox.getChildren().clear();
            for (chatMessage message : history) {
                User sender = new UserController().findUserById(message.getSenderId());
                try {
                    addMessage(message, sender);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private void startListening(){
        new Thread(() -> {
            while (true){
                NetworkPacket packet = client.receivePacket();
                if(packet == null)
                    break;
                Platform.runLater(() -> handlePacket(packet));
            }
        }).start();
    }

    @FXML
    void backToHomeButton(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("HomeView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

}
