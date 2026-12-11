package com.example.xsimulation.View;

import com.example.xsimulation.Controller.UserController;
import com.example.xsimulation.Main;
import com.example.xsimulation.Model.User;
import com.example.xsimulation.Model.Post;
import com.example.xsimulation.Model.SessionManager;
import com.example.xsimulation.server.repository.PostRepository;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;

import java.io.File;
import java.io.IOException;
import java.sql.SQLException;

public class DisplayPostCardController {

    @FXML
    private ImageView commentButton;

    @FXML
    private Button followButton;

    @FXML
    private ImageView imageFile;

    @FXML
    private ImageView likePostButton;

    @FXML
    private Label likesCounter;

    @FXML
    private ImageView replyPostButton;

    @FXML
    private ImageView sharePostButton;

    @FXML
    private TextField textPost;

    @FXML
    private ImageView userProfile;

    @FXML
    private Label username;

    @FXML
    private MediaView videoFile;

    @FXML
    private Label viewsCounter;

    private Post currentPost;
    private User author;
    private UserController userController = new UserController();

    public void setPostData(Post post) throws SQLException {
        this.currentPost = post;
        this.author = userController.findUserById(post.getAuthorID());
        User currentUser = SessionManager.getInstance().getCurrentUser();
        if (username != null) {
            if (author != null) {
                username.setText(author.getUsername());
            }
            if (author != null && currentUser != null) {
                if (author.getId() == currentUser.getId()) {
                    followButton.setVisible(false);
                } else {
                    followButton.setVisible(true);
                    if (userController.isFollowing(author)) {
                        followButton.setText("Following");
                    }
                    else {
                        followButton.setText("Follow");
                    }
                }
            }
        }

        if (post.getPostText() != null && !post.getPostText().isEmpty()) {
            textPost.setText(post.getPostText());
            textPost.setVisible(true);
            textPost.setEditable(false);
            textPost.setFocusTraversable(false);
        } else {
            textPost.setVisible(false);
        }

        likesCounter.setText(String.valueOf(post.getLikes()));
        viewsCounter.setText(String.valueOf(post.getViews()));

        String mediaPath = post.getPictorialContentPath();
        if (mediaPath != null && !mediaPath.isEmpty()) {
            if (isImageFile(mediaPath)) {
                displayImage(mediaPath);
            } else if (isVideoFile(mediaPath)) {
                displayVideo(mediaPath);
            }
        } else {
            imageFile.setVisible(false);
            videoFile.setVisible(false);
        }
    }

    private void displayImage(String imagePath) {
        try {
            Image image = new Image(new File(imagePath).toURI().toString());
            imageFile.setImage(image);
            imageFile.setVisible(true);
            videoFile.setVisible(false);
        } catch (Exception e) {
            imageFile.setVisible(false);
        }
    }

    private void displayVideo(String videoPath) {
        try {
            Media media = new Media(new File(videoPath).toURI().toString());
            MediaPlayer mediaPlayer = new MediaPlayer(media);
            videoFile.setMediaPlayer(mediaPlayer);
            videoFile.setVisible(true);
            imageFile.setVisible(false);
        } catch (Exception e) {
            videoFile.setVisible(false);
        }
    }


    @FXML
    void likePost(MouseEvent event) {
        currentPost.setLikes(currentPost.getLikes() + 1);
        PostRepository.getInstance().update(currentPost.getPostID(), currentPost);
        likesCounter.setText(String.valueOf(currentPost.getLikes()));
        Image redHeart = new Image(getClass().getResource("/Icons/redlike.png").toExternalForm());
        likePostButton.setImage(redHeart);
    }

    @FXML
    void sharePost(MouseEvent event) {

    }

    @FXML
    void addOrShowComments(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("CommentsPageView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    void followOrUnfollow(ActionEvent event) {
        try {
            if(userController.isFollowing(author)){
                userController.unfollow(author);
                followButton.setText("Follow");
            }else{
                userController.follow(author);
                followButton.setText("Following");
            }
        }catch(Exception e){
            showAlert(e.getMessage());
        }
    }

    @FXML
    void replyPost(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("RepliedPostCardView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    void showUserProfile(MouseEvent event) throws IOException, SQLException {
        FXMLLoader loader = new FXMLLoader(Main.class.getResource("UsersAccountView.fxml"));
        Scene scene = new Scene(loader.load());
        UsersAccountController controller = loader.getController();
        controller.setUser(author);
        Main.setScene(scene);
    }

    @FXML
    void showVideo(MouseEvent event) {
        MediaPlayer player = videoFile.getMediaPlayer();
        if (player != null) {
            if (player.getStatus() == MediaPlayer.Status.PLAYING) {
                player.pause();
            } else {
                player.play();
            }
        }
    }

    private boolean isImageFile(String path) {
        String extension = path.substring(path.lastIndexOf(".") + 1).toLowerCase();
        return extension.matches("png|jpg|jpeg|gif|bmp|webp");
    }

    private boolean isVideoFile(String path) {
        String extension = path.substring(path.lastIndexOf(".") + 1).toLowerCase();
        return extension.matches("mp4|avi|mov|mkv|flv");
    }

    private void showAlert(String errorMessage) {
        javafx.scene.control.Alert alert =
                new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(errorMessage);
        alert.showAndWait();
    }
}
