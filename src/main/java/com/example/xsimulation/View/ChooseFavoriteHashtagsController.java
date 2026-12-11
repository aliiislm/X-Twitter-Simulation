package com.example.xsimulation.View;


import com.example.xsimulation.Main;
import com.example.xsimulation.Model.NormalUser;
import com.example.xsimulation.Model.Database;
import com.example.xsimulation.Model.Hashtag;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;

import java.io.IOException;
import java.sql.SQLException;

public class ChooseFavoriteHashtagsController {

    private NormalUser userInstance;


    @FXML
    private Button artButton;

    @FXML
    private Button confirmButton;

    @FXML
    private Button educationButton;

    @FXML
    private Button gamingButton;

    @FXML
    private Button newsButton;

    @FXML
    private Button sportsButton;

    @FXML
    private Button technologuButton;

    public void setPrimaryHashtags() throws SQLException {
        Database.setPrimaryHashtags();
    }

    @FXML
    void addOrRemoveArt(MouseEvent event) {
        for(Hashtag search: Database.getHashtagsArrayList()){
            if (search.getTitle().equals("art")){
                userInstance.getFavoriteHashtags().add(search);
            }
        }
        artButton.setOpacity(0.5);
    }

    @FXML
    void addOrRemoveEducation(MouseEvent event) {

        for(Hashtag search: Database.getHashtagsArrayList()){
            if (search.getTitle().equals("education")){
                userInstance.getFavoriteHashtags().add(search);
            }
        }
        educationButton.setOpacity(0.5);
    }

    @FXML
    void addOrRemoveGaming(MouseEvent event) {

        for(Hashtag search: Database.getHashtagsArrayList()){
            if (search.getTitle().equals("gaming")){
                userInstance.getFavoriteHashtags().add(search);
            }
        }
        gamingButton.setOpacity(0.5);
    }

    @FXML
    void addOrRemoveNews(MouseEvent event) {

        for(Hashtag search: Database.getHashtagsArrayList()){
            if (search.getTitle().equals("news")){
                userInstance.getFavoriteHashtags().add(search);
            }
        }
        newsButton.setOpacity(0.5);
    }

    @FXML
    void addOrRemoveSports(MouseEvent event) {
        for(Hashtag search: Database.getHashtagsArrayList()){
            if (search.getTitle().equals("sports")){
                userInstance.getFavoriteHashtags().add(search);
            }
        }
        sportsButton.setOpacity(0.5);
    }

    @FXML
    void addOrRemoveTechnology(MouseEvent event) {
        for(Hashtag search: Database.getHashtagsArrayList()){
            if (search.getTitle().equals("technology")){
                userInstance.getFavoriteHashtags().add(search);
            }
        }
        technologuButton.setOpacity(0.5);
    }

    @FXML
    void addToFavoriteHashtags(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("HomeView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

}
