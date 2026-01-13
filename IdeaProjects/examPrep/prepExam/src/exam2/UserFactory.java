package exam2;

import java.util.regex.Pattern;

public class UserFactory {
    private static final Pattern facultyNumPattern = Pattern.compile("\\d{9}");
    private static final Pattern egnPattern = Pattern.compile("\\d{10}");
    private static final Pattern emailPattern = Pattern.compile("[a-z]+@tu-sofia.bg");

    public static User createUser(String username, String password, UserType userType) throws Exception {
        switch (userType){
            case ADMIN : {
                return new Admin(username,password);
            }

            case STUDENT :{
                if(!facultyNumPattern.matcher(username).matches() || !egnPattern.matcher(password).matches())
                    throw new Exception();

                return new Student(username,password);
            }

            case TEACHER : {
                if(!emailPattern.matcher(username).matches() || password.length() < 5)
                    throw new Exception();
                return new Teacher(username,password);
            }

            default :{
                return null;
            }
        }
    }

}
