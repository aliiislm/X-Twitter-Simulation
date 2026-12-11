package com.example.xsimulation.View;

import com.example.xsimulation.Main;
import com.example.xsimulation.Model.User;
import com.example.xsimulation.Model.SessionManager;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

import java.io.IOException;

public class ChargeCreditController {
    private User user;

    @FXML
    public  void initialize(){
        user = SessionManager.getInstance().getCurrentUser();
        currentBudgetLabel.setText("0 USD");
    }

    @FXML
    private TextField ChargingAmountField;

    @FXML
    private Button backToProfile;

    @FXML
    private TextField cardNumberField;

    @FXML
    private TextField cardPasswordField;

    @FXML
    private Button chargeCreditButton;

    @FXML
    private Label currentBudgetLabel;

    @FXML
    void chargeCreditButton(MouseEvent event) throws IOException {

        currentBudgetLabel.setText(ChargingAmountField.getText() + " USD");
        user.setCredit(Integer.parseInt(ChargingAmountField.getText()));
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("MyAccountView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

    @FXML
    void backToProfile(MouseEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("MyAccountView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        Main.setScene(scene);
    }

}
