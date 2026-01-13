package prep2ex2;

public class Test {
    public static void main(String[] args){
        Student s1 = new Student("samir", "19.12.2006","121224240",
                5.63, 4.67, 3.84);

        s1.printInfo();
        s1.examPIK(6.00);
        s1.examPPE(6.00);
        s1.examTE(6.00);

        s1.printInfo();
    }
}
