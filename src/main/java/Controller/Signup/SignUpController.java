package Controller.Signup;

import db.DBConnection;
import javafx.collections.ObservableList;
import model.SignUp_dto;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SignUpController implements SignUp_Service {

    @Override
    public void addUser(String Firstname, String lastname, String Email,
                        String password, String re_enter_password) {

        // Email validation
        if (!isValidGmail(Email)) {
            throw new RuntimeException("Email must be a valid @gmail.com address");
        }

        if (isEmailExists(Email)) {
            throw new RuntimeException("Email already exists!");
        }

        // Password validation
        if (!isValidPassword(password)) {
            throw new RuntimeException(
                    "Password must contain capital, simple letter, number and min 8 chars"
            );
        }

        // Confirm password
        if (!password.equals(re_enter_password)) {
            throw new RuntimeException("Passwords do not match");
        }

        String hashedPassword = hashPassword(password);

        try {
            Connection connection = DBConnection.getInstance().getConnection();
            String SQL = "INSERT INTO users (Firstname, lastname, Email, password, re_enter_password) VALUES (?,?,?,?,?)";
            PreparedStatement ps = connection.prepareStatement(SQL);

            ps.setString(1, Firstname);
            ps.setString(2, lastname);
            ps.setString(3, Email);
            ps.setString(4, hashedPassword);
            ps.setString(5, hashedPassword);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private boolean isValidGmail(String email) {
        return email != null && email.matches("^[a-zA-Z0-9._%+-]+@gmail\\.com$");
    }

    public boolean isEmailExists(String email) {
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            String sql = "SELECT Email FROM users WHERE Email = ?";
            PreparedStatement pst = connection.prepareStatement(sql);
            pst.setString(1, email);

            ResultSet rs = pst.executeQuery();
            return rs.next(); // true if email exists

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private boolean isValidPassword(String password) {
        return password != null &&
                password.matches("^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d).{8,}$");
    }

    private String hashPassword(String password) {
        return BCrypt.hashpw(password, BCrypt.gensalt(12));
    }

    @Override
    public ObservableList<SignUp_dto> getAllUser() {
        return null;
    }
}