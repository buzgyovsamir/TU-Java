package prep5ex1;

public class PasswordValidator {
    private static final String PASSWORD_REGEX = "^[a-zA-Z]{11,}$";

    public static boolean isValid(String password){
        if (password == null) return false;

        return password.matches(PASSWORD_REGEX);
    }
}
