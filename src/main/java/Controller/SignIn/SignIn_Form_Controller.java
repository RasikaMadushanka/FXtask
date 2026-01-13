package Controller.SignIn;

import Controller.Dashboard.Dashboard_Form_Controller;
import db.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import model.SignIn_dto;
import org.mindrot.jbcrypt.BCrypt;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SignIn_Form_Controller {

    ObservableList<SignIn_dto> signIn_dtos = FXCollections.observableArrayList();

    @FXML
    private TextField txtemail;

    @FXML
    private TextField txtpassword;

    @FXML
    public void btnlogin(ActionEvent actionEvent) {

        String email = txtemail.getText().trim();
        String password = txtpassword.getText().trim();

        if (email.isEmpty() || password.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Login Failed");
            alert.setContentText("Email and password are required");
            alert.showAndWait();
            return;
        }

        String firstName = loginUser(email, password);

        if (firstName != null) {

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Login Successful");
            alert.setContentText("Welcome back!");
            alert.showAndWait();

            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/dashboard_Form.fxml"));
                Scene scene = new Scene(loader.load());

                Dashboard_Form_Controller controller = loader.getController();
                controller.setWelcomeMessage(firstName);

                Stage stage = (Stage) txtemail.getScene().getWindow();
                stage.setScene(scene);
                stage.setTitle("Dashboard");
                stage.show();

            } catch (IOException e) {
                e.printStackTrace();
            }

        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Login Failed");
            alert.setContentText("Email or password is incorrect!");
            alert.showAndWait();
        }
    }

    // 🔐 Direct DB login check
    private String loginUser(String email, String password) {
        try {
            Connection con = DBConnection.getInstance().getConnection();
            String sql = "SELECT Firstname, password FROM users WHERE Email = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String dbPassword = rs.getString("password");
                if (BCrypt.checkpw(password, dbPassword)) {
                    return rs.getString("Firstname");
                }
            }
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    @FXML
    public void btncreateAccount(ActionEvent actionEvent) {
        try {
            Stage stage = new Stage();
            stage.setScene(new Scene(FXMLLoader.load(getClass().getResource("/view/Sign_Up_Form.fxml"))));
            stage.setTitle("Sign Up");
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}