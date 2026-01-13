package Controller.SignIn;

import db.DBConnection;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SignIn_Controller implements SignIn_Service{
    @Override
    public boolean login(String email, String password) {
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            String SQL = "SELECT password FROM users WHERE Email = ?";
            PreparedStatement ps = connection.prepareStatement(SQL);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String hashedPassword = rs.getString("password");

                if (BCrypt.checkpw(password, hashedPassword)) {
                    return true;
                } else {
                    return false;
                }
            } else {
                return false;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }
}
