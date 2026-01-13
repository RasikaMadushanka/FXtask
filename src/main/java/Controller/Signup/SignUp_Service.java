package Controller.Signup;

import javafx.collections.ObservableList;
import model.SignUp_dto;

public interface SignUp_Service  {
    void addUser(String Firstname,String lastname,String Email,String password,String re_enter_password);

    ObservableList<SignUp_dto> getAllUser();
}


























