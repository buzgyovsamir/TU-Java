package prep2ex1;

public class Test {
    public static void main(String[] args){
        Course c1 = new Course("matematika");
        Teacher t1 = new Teacher("lagadinov", c1);


        System.out.println("Teacher: " + t1.getName());
        System.out.println("Course: " + c1.getCourseName());

        t1.setCourse(new Course("bulgarski"));
        System.out.println("updated course:" + t1.getCourse().getCourseName());
    }
}
