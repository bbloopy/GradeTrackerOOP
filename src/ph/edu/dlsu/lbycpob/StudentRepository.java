package ph.edu.dlsu.lbycpob;

public class StudentRepository {
    private GradeConstants C;
    private Student[] students;
    private int count;

    public void setC(GradeConstants C) {
        this.C = C;
        this.students = new Student[C.MAX_STUDENTS];
        this.count = 0;
    }

    public void addStudent(Student student) {
        if (count < C.MAX_STUDENTS) {
            students[count] = student;
            count++;
        } else {
            IO.println("Repository is full. Cannot add more students.");
        }
    }

    public void setStudents(Student[] students) {
        this.students = students;
    }

    public Student[] getStudents() {
        return students;
    }

    public GradeConstants getC() {
        return C;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public Student getStudent(int i) {
        return students[i];
    }

    public int getCount() {
        return count;
    }
}