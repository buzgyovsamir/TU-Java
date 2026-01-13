package prep5ex1;

public class WrongPasswordException extends Exception{
    private final String password;


    public WrongPasswordException(String password) {
        this.password = password;
    }

    @Override
    public String getMessage() {
        return "ne stava tazi parolka";
    }
}
