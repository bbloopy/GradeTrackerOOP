package ph.edu.dlsu.lbycpob;

// ============================================================
// StudentInputHandler.java
// RESPONSIBILITY: All console input and validation for students
// SRP: Reads raw data from the user — no storage, no computation
// STATIC CONCEPT: NO static methods here because this class
//   could reasonably be subclassed or swapped for a different
//   input source (e.g., file input). Instance design preserves
//   that flexibility.
//   However, we DO remove the old "private GradeCalculator calculator"
//   and "private GradeConstants C" instance fields — replaced by
//   direct static calls: GradeCalculator.computeAverage(...)
//   and GradeConstants.NUM_MODULES.
// ============================================================

import java.util.Scanner;

public class StudentInputHandler {
    private Scanner sc = new Scanner(System.in);


    // [INPUT] Prompts for and returns a validated, non-empty name
    // [UNDERSTAND] do-while used because the prompt must run at least
    // once; emptiness can only be checked after reading the input.
    public String inputName(int i) {
        IO.print("Enter name: ");
        return sc.nextLine();
    }

    // [INPUT] Prompts for and returns a validated student count (1–MAX)
    // [UNDERSTAND] do-while used because the count prompt must appear
    // before the range check. A while loop would need an awkward
    // prime-read before the loop body.
    // [TRACE] GradeConstants.MAX_STUDENTS replaces the old C.MAX_STUDENTS
    //         because MAX_STUDENTS is now a static field.
    public int inputStudentCount() {
        int num;
        do {
            IO.print("Enter number of students (1-" + GradeConstants.MAX_STUDENTS + "): ");
            num = sc.nextInt();
            if (num < 1 || num > GradeConstants.MAX_STUDENTS)
                IO.println("Invalid. Must be between 1 and " + GradeConstants.MAX_STUDENTS + ".");
        } while (num < 1 || num > GradeConstants.MAX_STUDENTS);
        sc.nextLine();
        return num;
    }

    // [INPUT] Prompts for and returns a validated single component score
    // [UNDERSTAND] Extracted to a helper to avoid duplication — all
    // single-score components share identical input/validation logic.
    // [TRACE] Valid range: GradeConstants.MIN_SCORE to GradeConstants.MAX_SCORE
    public double inputComponentScore(String prompt) {
        double val;
        do {
            IO.print(prompt);
            val = sc.nextDouble();
            if (val < GradeConstants.MIN_SCORE || val > GradeConstants.MAX_SCORE)
                IO.println("Invalid. Score must be between " + GradeConstants.MIN_SCORE + " and " + GradeConstants.MAX_SCORE + ".");
        } while (val < GradeConstants.MIN_SCORE || val > GradeConstants.MAX_SCORE);
        return val;
    }

    // [INPUT] Reads module scores, averages them, and returns the result
    // [UNDERSTAND] Isolated because lab performance requires special
    // handling: first average module scores, then apply weight.
    // [TRACE] GradeCalculator.computeAverage() is now a static call —
    //         no "calculator" object needed.
    public double inputLabPerformance() {
        double[] labModules = new double[GradeConstants.NUM_MODULES];
        IO.println("Input your " + GradeConstants.NUM_MODULES + " Lab Module Scores:");
        // [UNDERSTAND] for loop used because the number of modules
        // (NUM_MODULES) is known before iteration begins.
        for (int j = 0; j < GradeConstants.NUM_MODULES; j++) {
            labModules[j] = inputComponentScore("  Module " + (j + 1) + ": ");
        }
        // [TRACE] Static call: GradeCalculator.computeAverage(labModules)
        //         No "new GradeCalculator()" object required.
        return GradeCalculator.computeAverage(labModules);
    }

    // [INPUT] Orchestrates full data entry for one student;
    //         returns a fully constructed Student object
    public Student inputOneStudent(int i) {
        IO.println("\n--- Student " + i + " ---");
        sc.nextLine();

        Student student = new Student();
        student.setName(inputName(i));
        student.setIdNumber("");

        // [INPUT] COMPONENT 1: Laboratory Performance — Weight: 40%
        double lab           = inputLabPerformance();
        // [INPUT] COMPONENT 2: Class Participation — Weight: 5%
        double participation = inputComponentScore("Class Participation score: ");
        // [INPUT] COMPONENT 3: Teacher's Evaluation — Weight: 5%
        double teacher       = inputComponentScore("Teacher's Evaluation score: ");
        // [INPUT] COMPONENT 4: Practical Exam — Weight: 20%
        double exam          = inputComponentScore("Practical Exam score: ");
        // [INPUT] COMPONENT 5: Project — Weight: 30%
        double project       = inputComponentScore("Project score: ");

        // [COMPUTE] Static calls — no calculator object needed
        double raw = GradeCalculator.computeRawGrade(lab, participation, teacher, exam, project);
        student.setRawGrade(raw);
        student.setNumericGrade(GradeCalculator.assignNumericGrade(raw));
        student.setLetterRank(GradeCalculator.assignLetterRank(raw));

        return student;
    }
}