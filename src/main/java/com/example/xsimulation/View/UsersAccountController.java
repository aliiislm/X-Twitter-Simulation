package com.example.xsimulation.View;

import com.example.xsimulation.Controller.UserController;
import com.example.xsimulation.Model.SessionManager;
import com.example.xsimulation.Model.User;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.input.MouseEvent;

import java.sql.SQLException;

public class UsersAccountController {

    private User profileUser;
    private UserController userController = new UserController();

    @FXML
    private Button followUserButton;

    @FXML
    private Label followersList;

    @FXML
    private Label followingList;

    @FXML
    private Tab postsTab;

    @FXML
    private Tab repliesTab;

    @FXML
    private Button reportUserButton;

    @FXML
    private Label usernameLabel;

    @FXML
    private Label entranceLabel;

    @FXML
    private Label firstNameLabel;


    public void setUser(User user) throws SQLException {
        User current = SessionManager.getInstance().getCurrentUser();
        this.profileUser = user;
        usernameLabel.setText(user.getUsername());
        firstNameLabel.setText(user.getFirstName() + " " + user.getLastName());
        followersList.setText(userController.getFollowers(user).size() + " Followers");
        followingList.setText(userController.getFollowings(user).size() + " Following");

        if (current.getId() == user.getId()) {
            followUserButton.setVisible(false);
        } else {
            followUserButton.setVisible(true);
            if (userController.isFollowing(user)) {
                followUserButton.setText("Following");
            } else {
                followUserButton.setText("Follow");
            }
        }
    }

    @FXML
    void followUser(MouseEvent event){

        try{
            if(userController.isFollowing(profileUser)){
                userController.unfollow(profileUser);
                followUserButton.setText("Follow");
            }else{
                userController.follow(profileUser);
                followUserButton.setText("Following");
            }
            followersList.setText(userController.getFollowers(profileUser).size()+" Followers");
        }catch(Exception e){

        }

    }

    @FXML
    void reportUser(MouseEvent event) {

    }

    @FXML
    void showFollowersList(MouseEvent event) {

    }

    @FXML
    void showFollowingsList(MouseEvent event) {

    }

}
