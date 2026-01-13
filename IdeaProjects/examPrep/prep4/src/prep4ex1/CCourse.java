package prep4ex1;

public class CCourse {
    private static final int MAX_STUDENTS = 30;

    private final String name;
    private final CStudent[] student_list;
    private int studentsCount;

    public CCourse(String name){
        this.name = name;
        this.student_list = new CStudent[MAX_STUDENTS];
        this.studentsCount = 0;
    }

    public String getName(){
        return this.name;
    }

    public void addScore(String fn, double grade){
        CStudent student = findStudentByFn(fn);
        int subjIdx = student.getScoreCount();
        student.addScore(subjIdx, grade);
    }

    public void addScores(String fn, double[] gradeList){
        CStudent st = findStudentByFn(fn);
        for (int i = 0; i < gradeList.length; i++) {
            st.addScore(i,gradeList[i]);
        }
    }

    private int findIndexByFn(String fn){
        for (int i = 0; i < studentsCount; i++) {
            if(student_list[i].getFn().equals(fn))
                return i;
        }
        return -1;
    }

    private CStudent findStudentByFn(String fn)
    throws StudentNotFoundException{
        int idx = findIndexByFn(fn);
        if (idx == -1)
            throw new StudentNotFoundException("nema takuv student");
        return student_list[idx];
    }

    public void addStudent(String fn, String name)
                            throws CourseFullException, DuplicateFnException{
        if (studentsCount > MAX_STUDENTS)
            throw new CourseFullException("course is full");
        if(findIndexByFn(fn) != -1)
            throw new DuplicateFnException("Student with this fn already exists");

        CStudent st = new CStudent(name, fn);
        student_list[studentsCount++] = st;
    }

    public void displayScores() {
        System.out.println("Course: " + name);
        System.out.println("------------------------------");

        for (int i = 0; i < studentsCount; i++) {
            CStudent st = student_list[i];

            System.out.println(st.getName() + " (FN: " + st.getFn() + ")");
            System.out.print("  Scores: ");

            if (st.getScoreCount() == 0) {
                System.out.println("(none)");
            } else {
                for (int j = 0; j < st.getScoreCount(); j++) {
                    System.out.print("[sub " +
                            st.getSubjectIndexAt(j) +
                            " -> " +
                            st.getGradeAt(j) + "] ");
                }
                System.out.println();
            }

            System.out.printf("  Average: %.2f%n", st.getGrade());
            System.out.println("------------------------------");
        }
    }
}
