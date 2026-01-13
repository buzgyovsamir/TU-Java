package prep4ex1;

import java.util.ArrayList;

public class CStudent {
    private String name;
    private String fn;
    private final ArrayList<Integer> subjectIdx;
    private final ArrayList<Double> grades;

    public CStudent(String name, String fn){
        this.name = name;
        this.fn = fn;

        this.subjectIdx = new ArrayList<>();
        this.grades = new ArrayList<>();
    }

    public String getName(){
        return this.name;
    }
    public String getFn(){
        return this.fn;
    }

    public double getGrade(){
        if (grades.isEmpty()) {
            return 0.0;
        }

        double sum = 0.0;
        for (double g : grades){
            sum += g;
        }

        return sum / grades.size();
    }

    public void addScore(int subjIdx, double score) throws InvalidGradeException{
        if(score < 2.0 || score > 6.00)
            throw new InvalidGradeException("Invalid Grade" + score);
        subjectIdx.add(subjIdx);
        grades.add(score);
    }

    public int getScoreCount(){
        return grades.size();
    }


    int getSubjectIndexAt(int j) {
        return subjectIdx.get(j);
    }


    public double getGradeAt(int j) {
        return grades.get(j);
    }
}
