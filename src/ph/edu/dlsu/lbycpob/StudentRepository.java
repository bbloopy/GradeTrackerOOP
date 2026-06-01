package ph.edu.dlsu.lbycpob;

// ============================================================
// StudentRepository.java
// RESPONSIBILITY: Stores and retrieves the list of students
// SRP: Manages the student collection — no I/O, no computation
// STATIC CONCEPT: NO static members here — intentionally.
//   The students[] array and count are instance fields because
//   each StudentRepository object manages its own list.
//   Making them static would mean all possible repositories
//   across the program share one list — a dangerous side-effect.
//   RULE: Keep fields instance-level when each object needs
//         its own independent state.
// ============================================================
public class StudentRepository {
    // [DECLARE] Instance fields — this repository's own array and counter
    private GradeConstants C;
    private Student[] students;
    private int count;

    // [UNDERSTAND] MAX_STUDENTS is now referenced as a static constant
    //              directly from GradeConstants — no object needed.
    public StudentRepository() {
        this.students = new Student[GradeConstants.MAX_STUDENTS];
        this.count = 0;
    }

    public void setC(GradeConstants C) {
        this.C = C;
        this.students = new Student[C.MAX_STUDENTS];
        this.count = 0;
    }

    // [STORE] Adds one Student record to the repository
    // [VALIDATE] Guard: reject if capacity is already full
    // [TRACE] count >= students.length means the array is full
    // [TRACE] students[count] = student, then count incremented by 1
    public void addStudent(Student student) {
        if (count < students.length) {
            students[count] = student;
            count++;
        } else {
            IO.println("Repository is full. Cannot add more students.");
        }
    }

    public void setStudents(Student[] students) {
        this.students = students;
    }

    // [RETRIEVE] Returns the full array of stored students
    public Student[] getStudents() {
        return students;
    }

    public GradeConstants getC() {
        return C;
    }

    public void setCount(int count) {
        this.count = count;
    }

    // [RETRIEVE] Returns a Student at the given index
    // [VALIDATE] Guard: return null for out-of-range index
    // [TRACE] Valid range: 0 (inclusive) to students.length (exclusive)
    public Student getStudent(int i) {
        if (i < 0 || i >= students.length) {
            return null;
        }
        return students[i];
    }

    // [RETRIEVE] Returns total number of stored students
    public int getCount() {
        return count;
    }
}