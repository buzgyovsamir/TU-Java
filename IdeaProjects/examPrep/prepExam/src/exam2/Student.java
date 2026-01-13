package exam2;

import java.util.ArrayList;
import java.util.List;

public class Student extends User{
    private List<Grade> grades;

    public Student(String facNum, String egn) {
        super(facNum, egn);
        grades = new ArrayList<>();
    }

    @Override
    public UserType getUserType() {
        return UserType.STUDENT;
    }

    public List<Grade> getGrades() {
        return grades;
    }
}
