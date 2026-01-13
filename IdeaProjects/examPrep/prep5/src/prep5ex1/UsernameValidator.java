package prep5ex1;

public class UsernameValidator {
    private static final String USERNAME_REGEX = "^[a-z0-9_-]{3,15}$";
    public static boolean isValid(String username){
        if (username == null) return false;

        return username.matches(USERNAME_REGEX);
    }
}
