package com.example.xsimulation.View;

import com.example.xsimulation.Controller.PostController;
import com.example.xsimulation.Main;
import com.example.xsimulation.Model.User;
import com.example.xsimulation.Model.Database;
import com.example.xsimulation.Model.Post;
import com.example.xsimulation.Model.SessionManager;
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
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.sql.SQLException;

public class RepliedPostCardController {

    @FXML
    private Button addMediaButton1;

    @FXML
    private ImageView imageFile;

    @FXML
    private Label repliedToLabel;

    @FXML
    private Button shareMediaPostButton;

    @FXML
    private Button shareTextPostButton;

    @FXML
    private TextField textPost;

    @FXML
    private TextField textPost1;

    @FXML
    private ImageView userProfile;

    @FXML
    private ImageView userProfile1;

    @FXML
    private Label username;

    @FXML
    private Label username1;

    @FXML
    private MediaView videoFile;

    private PostController postController;
    private User user;
    private String selectedContentPath;

    @FXML
    public void initialize() {
        postController = new PostController();
        user = SessionManager.getInstance().getCurrentUser();
        if (user != null) {
            username.setText(user.getUsername());
            username1.setText(user.getUsername());
        }
    }

    @FXML
    void addMediaButton(MouseEvent event) {

        Stage stage = (Stage) addMediaButton1.getScene().getWindow();

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Media File");

        FileChooser.ExtensionFilter imageFilter = new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg", "*.webp");

        FileChooser.ExtensionFilter videoFilter = new FileChooser.ExtensionFilter("Video Files", "*.mp4", "*.wmv", "*.mov", "*.mkv");

        fileChooser.getExtensionFilters().addAll(imageFilter, videoFilter);
        File selectedFile = fileChooser.showOpenDialog(stage);

        if (selectedFile != null) {
            String fileName = selectedFile.getName();
            String fileExtension = fileName.substring(fileName.lastIndexOf(".") + 1).toLowerCase();

            if (isImageFile(fileExtension)) {
                Image image = new Image(selectedFile.toURI().toString());
                imageFile.setImage(image);
                imageFile.setVisible(true);
                videoFile.setVisible(false);
                selectedContentPath = selectedFile.getAbsolutePath();
            } else if (isVideoFile(fileExtension)) {
                Media media = new Media(selectedFile.toURI().toString());
                MediaPlayer mediaPlayer = new MediaPlayer(media);
                videoFile.setMediaPlayer(mediaPlayer);
                videoFile.setVisible(true);
                imageFile.setVisible(false);
                selectedContentPath = selectedFile.getAbsolutePath();
                mediaPlayer.play();
            }
        }
    }

    @FXML
    void shareMediaPostButton(MouseEvent event) throws Exception {
        Post newPost = postController.createPost(textPost1.getText(), selectedContentPath, user);
        if (newPost != null) {
            textPost1.clear();
            imageFile.setVisible(false);
            videoFile.setVisible(false);
            repliedToLabel.setText("Replied Post");
            selectedContentPath = null;
            navigateToHomePage();
        }
    }

    @FXML
    void shareTextPostButton(MouseEvent event) throws Exception {
        Post newPost = postController.createPost(textPost.getText(), null, user);

        if (newPost != null) {
            Database.addPost(newPost);
            repliedToLabel.setText("Replied Post");
            textPost.clear();
            navigateToHomePage();
        }
    }

    private void navigateToHomePage() throws IOException, SQLException {

        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("HomeView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
        HomeController homeController = fxmlLoader.getController();
        homeController.refreshTimeline();
    }

    @FXML
    void showVideo(MouseEvent event) {
    }

    private boolean isImageFile(String extension) {
        return extension.matches("png|jpg|jpeg|gif|bmp");
    }

    private boolean isVideoFile(String extension) {
        return extension.matches("mp4|avi|mov|mkv|flv|mp3");
    }

}
