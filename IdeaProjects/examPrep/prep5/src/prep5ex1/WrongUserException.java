package prep5ex1;

public class WrongUserException extends Exception{
    private final String username;

    public WrongUserException(String username){
        this.username = username;
    }

    @Override
    public String getMessage() {
        return "nevalidno potrebitelsko ime";
    }
}
