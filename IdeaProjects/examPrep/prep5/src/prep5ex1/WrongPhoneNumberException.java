package prep5ex1;

public class WrongPhoneNumberException extends  Exception{
    private final String password;

    public WrongPhoneNumberException(String password) {
        this.password = password;
    }

    @Override
    public String getMessage() {
        return "ne stava tozi tel";
    }
}
