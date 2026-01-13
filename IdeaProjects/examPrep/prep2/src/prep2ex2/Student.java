package prep2ex2;

public class Student extends Person{
    private String facNum;
    private double ppeGrade;
    private double teGrade;
    private double pikGrade;

    public Student(String name, String birthDate, String facNum,
                   double ppeGrade, double teGrade, double pikGrade){
        super(name, birthDate);
        this.facNum = facNum;
        this.ppeGrade = ppeGrade;
        this.teGrade = teGrade;
        this.pikGrade = pikGrade;
    }

    public String getFacNum(){
        return this.facNum;
    }
    public double getPpeGrade(){
        return this.ppeGrade;
    }

    public double getPikGrade(){
        return this.pikGrade;
    }

    public double getTeGrade(){
        return this.teGrade;
    }

    public void setFacNum(String facNum){
        this.facNum = facNum;
    }
    public void setPpeGrade(double ppeGrade){
        this.ppeGrade = ppeGrade;
    }
    public void setPikGrade(double pikGrade){
        this.pikGrade = pikGrade;
    }
    public void setTeGrade(double teGrade){
        this.teGrade = teGrade;
    }

    public void examPIK(double grade){
        setPikGrade(grade);
    }
    public void examPPE(double grade){
        setPpeGrade(grade);
    }
    public void examTE(double grade){
        setTeGrade(grade);
    }


    public void printInfo() {
        System.out.println("Name: " + getName());
        System.out.println("Birth date: " + getBirthDate());
        System.out.println("Faculty number: " + facNum);
        System.out.println("Grades -> PIK: " + pikGrade +
                ", TE: " + teGrade +
                ", PPE: " + ppeGrade);
    }


}
