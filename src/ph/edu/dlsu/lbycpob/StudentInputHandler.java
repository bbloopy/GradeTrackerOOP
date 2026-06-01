package ph.edu.dlsu.lbycpob;

import java.util.Scanner;

public class StudentInputHandler {
    private GradeCalculator calculator;
    private GradeConstants C;
    private Scanner sc = new Scanner(System.in);

    public StudentInputHandler(GradeCalculator calculator, GradeConstants C) {
        this.calculator = calculator;
        this.C = C;
    }

    public String inputName(int i) {
        IO.print("Enter name: ");
        return sc.nextLine();
    }

    public int inputStudentCount() {
        int num;
        do {
            IO.print("Enter number of students (1-" + C.MAX_STUDENTS + "): ");
            num = sc.nextInt();
            if (num < 1 || num > C.MAX_STUDENTS)
                IO.println("Invalid. Must be between 1 and " + C.MAX_STUDENTS + ".");
        } while (num < 1 || num > C.MAX_STUDENTS);
        sc.nextLine();
        return num;
    }

    public double inputComponentScore(String prompt) {
        double val;
        do {
            IO.print(prompt);
            val = sc.nextDouble();
            if (val < C.MIN_SCORE || val > C.MAX_SCORE)
                IO.println("Invalid. Score must be between " + C.MIN_SCORE + " and " + C.MAX_SCORE + ".");
        } while (val < C.MIN_SCORE || val > C.MAX_SCORE);
        return val;
    }

    public double inputLabPerformance() {
        double[] labModules = new double[C.NUM_MODULES];
        IO.println("Input your " + C.NUM_MODULES + " Lab Module Scores:");
        for (int j = 0; j < C.NUM_MODULES; j++) {
            labModules[j] = inputComponentScore("  Module " + (j + 1) + ": ");
        }
        return calculator.computeAverage(labModules);
    }

    public Student inputOneStudent(int i) {
        IO.println("\n--- Student " + (i + 1) + " ---");
        sc.nextLine();

        Student student = new Student();
        student.setName(inputName(i));
        student.setIdNumber("");

        double lab           = inputLabPerformance();
        double participation = inputComponentScore("Class Participation score: ");
        double teacher       = inputComponentScore("Teacher's Evaluation score: ");
        double exam          = inputComponentScore("Practical Exam score: ");
        double project       = inputComponentScore("Project score: ");

        double raw = calculator.computeRawGrade(lab, participation, teacher, exam, project);
        student.setRawGrade(raw);
        student.setNumericGrade(calculator.assignNumericGrade(raw));
        student.setLetterRank(calculator.assignLetterRank(raw));

        return student;
    }
}