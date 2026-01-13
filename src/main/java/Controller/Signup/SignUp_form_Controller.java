package Controller.Signup;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.SignUp_dto;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class SignUp_form_Controller implements Initializable {
    Stage stage=new Stage();
    ObservableList<SignUp_dto> signUpDtos= FXCollections.observableArrayList();
    SignUp_Service signUpService=new SignUpController();

    @FXML
    private TextField txtConfirmPassword;

    @FXML
    private TextField txtLastname;

    @FXML
    private TextField txtPassword;

    @FXML
    private TextField txtemail;

    @FXML
    private TextField txtfirstName;



    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }

    public void btnRegister(ActionEvent actionEvent) {
        String firstName=txtfirstName.getText();
        String lastName=txtLastname.getText();
        String email=txtemail.getText();
        String password=txtPassword.getText();
        String confirmPassword=txtConfirmPassword.getText();
        try {




            signUpService.addUser(firstName, lastName, email, password, confirmPassword);

            javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
            alert.setTitle("Registration Successful");
            alert.setHeaderText(null);
            alert.setContentText("User registered successfully!");
            alert.showAndWait();

            //  to next stage
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/view/Sign_In_Form.fxml"));
            Parent root = fxmlLoader.load();
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Next Stage");
            stage.show();

        } catch (RuntimeException | IOException e) {
            javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
            alert.setTitle("Registration Failed");
            alert.setHeaderText(null);
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }

    public void btnLogin(ActionEvent actionEvent) {

        try {
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/Sign_In_Form.fxml"))));
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        stage.show();
    }
}
