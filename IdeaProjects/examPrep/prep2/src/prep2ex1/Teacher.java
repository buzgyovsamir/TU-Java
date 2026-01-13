package prep2ex1;

public class Teacher extends  Person{
    private Course course;

    public Teacher(String name, Course course){
        super(name);
        this.course = course;
    }

    public Course getCourse(){
        return this.course;
    }

    public void setCourse(Course course){
        this.course = course;
    }
}
