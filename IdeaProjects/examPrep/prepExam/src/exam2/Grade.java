package exam2;

import java.io.Serializable;
import java.util.Objects;

public class Grade implements Serializable {
    private String subject;
    private int semester;
    private double grade;

    public Grade(String subject, int semester, double grade){
        this.subject = subject;
        this.semester = semester;
        this.grade = grade;
    }

    public double getGrade() {
        return grade;
    }

    public int getSemester() {
        return semester;
    }

    public String getSubject() {
        return subject;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

}
