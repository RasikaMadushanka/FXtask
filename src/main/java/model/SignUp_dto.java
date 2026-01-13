package model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SignUp_dto {
    private String FirstName;
    private String LastName;
    private String EmailAddress;
    private String Password;
    private String Re_enter_Password;

}
