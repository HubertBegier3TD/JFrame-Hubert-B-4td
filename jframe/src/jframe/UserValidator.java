package jframe;
public class UserValidator {
    private static final String name = "huberbegier";
    private static final String password = "HubertBegier";

    public static boolean authenticate(String name, String password) {
        if(UserValidator.name.equals(name) & UserValidator.password.equals(password))
            return true;
        else
            return false;
    }
}
