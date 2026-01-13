package Controller.Dashboard;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.awt.*;
import java.io.IOException;

public class Dashboard_Form_Controller {

    @FXML
    private Label lblwelcome;

    public void setWelcomeMessage(String firstName) {
        lblwelcome.setText("Welcome " + firstName);
    }


    public void btnlogout(ActionEvent actionEvent) {
        Stage stage=new Stage();
        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/Sign_Up_Form.fxml"))));
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        stage.show();
    }
    }

