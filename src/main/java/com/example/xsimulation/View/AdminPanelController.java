package com.example.xsimulation.View;

import com.example.xsimulation.Main;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;

import java.io.IOException;


public class AdminPanelController{

    @FXML
    private Label adminPanelLabel;

    @FXML
    private VBox adminPanelVbox;

    @FXML
    private Button popularHashtagsButton;

    @FXML
    private Button popularPostsButton;

    @FXML
    private Button postsListButton;

    @FXML
    private Button reportsListButton;

    @FXML
    private Button usersListButton;

    @FXML
    private Button logoutButton;

    @FXML
    void showPopularHashtags(MouseEvent event) {

    }

    @FXML
    void showPopularPosts(MouseEvent event) {

    }

    @FXML
    void showPosts(MouseEvent event) {

    }

    @FXML
    void showReports(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ReportsListView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    void showUsers(MouseEvent event) {

    }

    @FXML
    public void initialize() {

        setButtonIcon(popularHashtagsButton, "/Icons/hashtag_500px.png");
        setButtonIcon(popularPostsButton, "/Icons/post_96px.png");
        setButtonIcon(postsListButton, "/Icons/list.png");
        setButtonIcon(usersListButton, "/Icons/male_user_96px.png");
        setButtonIcon(reportsListButton, "/Icons/report_file_512px.png");
    }

    private void setButtonIcon(Button button, String iconPath) {

        ImageView icon = new ImageView(new Image(getClass().getResource(iconPath).toExternalForm()));

        icon.setFitWidth(24);
        icon.setFitHeight(24);
        icon.setPreserveRatio(true);

        button.setGraphic(icon);
        button.setContentDisplay(ContentDisplay.LEFT);
        button.setGraphicTextGap(10);
    }

    @FXML
    void goToLoginPage(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("LoginPage.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }



}
