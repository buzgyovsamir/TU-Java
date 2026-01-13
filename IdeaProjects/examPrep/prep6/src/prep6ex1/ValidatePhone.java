package prep6ex1;

public interface ValidatePhone {
    public static boolean validatePhoneNumber(String phoneNumber) throws WrongPhoneNumberException {
        if (phoneNumber== null){
            throw new WrongPhoneNumberException("tel nomer e null");
        }

        String s = phoneNumber.trim();
        if(s.isEmpty()){
            throw new WrongPhoneNumberException("phone number is empty");
        }

        boolean hasPlus = s.charAt(0) == '+';
        String digits = hasPlus ? s.substring(1) : s;

        if(digits.isEmpty()){
            throw new WrongPhoneNumberException("Incomplete phone number");

        }

        for (int i = 1; i < digits.length(); i++) {
            char c = digits.charAt(i);
            if(c < '0' || c > '9'){
                throw new WrongPhoneNumberException("Phone number can contain only digits");
            }
        }

        if(digits.length() > 15 || digits.length() < 6){
            throw new WrongPhoneNumberException("Phone number must be between 6 and 15");
        }

        return true;
    }
}
