package com.example.xsimulation.View;

import com.example.xsimulation.Controller.UserController;
import com.example.xsimulation.Exception.NotEnoughBalanceException;
import com.example.xsimulation.Main;
import com.example.xsimulation.Model.NormalUser;
import com.example.xsimulation.Model.User;
import com.example.xsimulation.Model.Database;
import com.example.xsimulation.Model.Post;
import com.example.xsimulation.Model.SessionManager;
import com.example.xsimulation.server.repository.IRepository;
import com.example.xsimulation.server.repository.PostRepository;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;

import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class MyAccount {

    @FXML
    private Label biographyTextField;

    @FXML
    private Button bluePremiumButton;

    @FXML
    private Button chargeTokensButton;

    @FXML
    private Button editProfileButton;

    @FXML
    private Label followersList;

    @FXML
    private Label followingList;

    @FXML
    private Button goldPremiumButton;

    @FXML
    private Button homeButton;

    @FXML
    private Button logoutButton;

    @FXML
    private Label nameLabel;

    @FXML
    private Button newPostButton;

    @FXML
    private Tab postsTab;

    @FXML
    private VBox profilePostsVbox;

    @FXML
    private Tab repliesTab;

    @FXML
    private ImageView userSign;

    @FXML
    private Label enranceDate;

    @FXML
    private Label usernameLabel;

    private User currentUser;
    private UserController userController;

    @FXML
    public void initialize() throws IOException, SQLException {

        currentUser = SessionManager.getInstance().getCurrentUser();
        userController = new UserController();
        userController.setUserInstance((NormalUser) currentUser);
        if (currentUser != null) {
            usernameLabel.setText(currentUser.getUsername());
            loadMyPosts();
        }
        nameLabel.setText(currentUser.getFirstName() + " " + currentUser.getLastName());
        followingList.setText("0 Followings");
        followersList.setText("0 Followers");
        userSign.setVisible(false);
        String formattedDate = currentUser.getEntranceDate().toString();
        enranceDate.setText("Member Since " + formattedDate);
        currentUser.setBiography("Biography");
        biographyTextField.setText(currentUser.getBiography());
    }

    private void loadMyPosts() throws IOException, SQLException {

        profilePostsVbox.getChildren().clear();
        IRepository<Post> repository = PostRepository.getInstance();

        ArrayList<Post> myPosts = new ArrayList<>();
        for (Post post : repository.findAll()) {
            if (post.getAuthorID()==(currentUser.getId())) {
                myPosts.add(post);
            }
        }
        for (Post post : myPosts) {
            addMyPostToProfile(post);
        }
    }

    private void addMyPostToProfile(Post post) throws IOException, SQLException {

        FXMLLoader loader = new FXMLLoader(Main.class.getResource("DisplayPostCard.fxml"));
        AnchorPane postCard = loader.load();
        DisplayPostCardController cardController = loader.getController();
        cardController.setPostData(post);
        profilePostsVbox.getChildren().add(postCard);
    }

    @FXML
    void buyBluePremium(ActionEvent event) throws NotEnoughBalanceException {

        userController.subscribeToPremium("Blue");
        currentUser = SessionManager.getInstance().getCurrentUser();
        File file = new File("src/main/resources/Icons/starburst_shape_240px.png");
        Image userSignImage = new Image(file.toURI().toString());
        userSign.setImage(userSignImage);
        userSign.setVisible(true);
    }

    @FXML
    void buyGoldPremium(ActionEvent event) throws NotEnoughBalanceException {

        userController.subscribeToPremium("Gold");
        currentUser = SessionManager.getInstance().getCurrentUser();
        File file = new File("src/main/resources/Icons/star_240px.png");
        Image userSignImage = new Image(file.toURI().toString());
        userSign.setImage(userSignImage);
        userSign.setVisible(true);
    }

    @FXML
    void chargeTokens(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("ChargeCredit.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    void createANewPost(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("BarePostCard.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    void editProfile(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("EditProfileView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    void homeButton(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("HomeView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    void logOutButton(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("LoginPage.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    void showFollowersList(MouseEvent event) {

    }

    @FXML
    void showFollowingsList(MouseEvent event) {

    }

}
