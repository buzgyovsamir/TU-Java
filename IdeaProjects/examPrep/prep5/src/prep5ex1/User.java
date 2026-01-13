package prep5ex1;

public class User implements ValidatePhone{
    private String username;
    private String password;
    private String phoneNumber;

    public User(String username, String password, String phoneNumber) throws WrongUserException, WrongPasswordException, WrongPhoneNumberException {
        setUsername(username);
        setPassword(password);
        setPhoneNumber(phoneNumber);
    }
    public String getUsername(){
        return this.username;
    }
    public String getPassword(){
        return this. password;
    }
    public String getPhoneNumber(){
        return this.phoneNumber;
    }

    public  void setUsername(String username) throws WrongUserException {
        if(!UsernameValidator.isValid(username)) throw new WrongUserException(username);
        this.username = username;
    }
    public void setPassword(String password) throws WrongPasswordException {
        if(!PasswordValidator.isValid(password)) throw new WrongPasswordException(password);
        this.password = password;
    }
    public void setPhoneNumber(String phoneNumber) throws WrongPhoneNumberException {
        if(!ValidatePhone.validatePhoneNumber(phoneNumber)) throw new WrongPhoneNumberException(phoneNumber);
        this.phoneNumber = phoneNumber;
    }

}
