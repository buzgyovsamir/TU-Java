package prep5ex1;

public interface ValidatePhone {
    public static boolean validatePhoneNumber(String phoneNumber) {
        if (phoneNumber == null) return false;
        return phoneNumber.matches("^[0-9]+$");
    }
}
