package com.example.xsimulation.View;

import com.example.xsimulation.Main;
import com.example.xsimulation.Model.User;
import com.example.xsimulation.Model.SessionManager;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class CommentsPageController {

    private User user;

    public void initialize(){
        user = SessionManager.getInstance().getCurrentUser();
    }

    @FXML
    private Button backToHomeButton;

    @FXML
    private ListView<AnchorPane> commentSectionListView;

    @FXML
    private TextField commentTextField;

    @FXML
    private Button sendCommentButton;

    @FXML
    void backToHOme(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("HomeView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    void sendComment(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("BareCommentView.fxml"));
        AnchorPane postCard = fxmlLoader.load();
        BareCommentController controller = fxmlLoader.getController();
        controller.setCommentData(commentTextField.getText(), user.getUsername());
        commentSectionListView.getItems().add(postCard);
        commentTextField.clear();
    }
}
