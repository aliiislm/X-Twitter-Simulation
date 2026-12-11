package com.example.xsimulation.View;

import com.example.xsimulation.Main;
import com.example.xsimulation.Model.Database;
import com.example.xsimulation.Model.Post;
import com.example.xsimulation.server.repository.IRepository;
import com.example.xsimulation.server.repository.PostRepository;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

public class HomeController {

    @FXML
    private Button chatPageButton;

    @FXML
    private Button homeButton;

    @FXML
    private Button newPostButton;

    @FXML
    private Button profileButton;

    @FXML
    private Button searchButton;

    @FXML
    private ScrollPane timeLineScrollPane;

    @FXML
    private VBox timeLineVbox;

    @FXML
    public void initialize() throws IOException, SQLException {
        loadAllPostsToTimeline();
    }

    @FXML
    void createANewPost(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("BarePostCard.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    void homeButton(MouseEvent event) throws IOException, SQLException {
        loadAllPostsToTimeline();
    }

    @FXML
    void showProfile(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("MyAccountView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    void showSearchBar(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("SearchBarView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    void goToChatPage(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("chatPageView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    public void loadAllPostsToTimeline() throws IOException, SQLException {
        timeLineVbox.getChildren().clear();
        IRepository<Post> repository = PostRepository.getInstance();
        for (Post post : repository.findAll()) {
            addPostCardToTimeline(post);
        }
    }

    private void addPostCardToTimeline(Post post) throws IOException, SQLException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("DisplayPostCard.fxml"));
        AnchorPane postCard = fxmlLoader.load();
        DisplayPostCardController cardController = fxmlLoader.getController();
        cardController.setPostData(post);
        timeLineVbox.getChildren().add(postCard);
    }

    public void refreshTimeline() throws IOException, SQLException {
        loadAllPostsToTimeline();
    }
}