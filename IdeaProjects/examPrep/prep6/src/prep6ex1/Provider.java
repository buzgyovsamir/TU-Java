package prep6ex1;

public class Provider implements ValidatePhone{
    private String name;
    private String telNum;

    public Provider(String name, String telNum) throws WrongPhoneNumberException {
        this.name = name;
        setTelNum(telNum);
    }

    public String getName(){
        return name;
    }
    public String getTelNum(){
        return telNum;
    }

    public void setName(String name){
        this.name = name;
    }
    public void setTelNum(String telNum) throws WrongPhoneNumberException {
        if (!ValidatePhone.validatePhoneNumber(telNum)){
            throw new WrongPhoneNumberException("Invalid Phone number");
        }
        this.telNum = telNum;
    }
}
