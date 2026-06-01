package ph.edu.dlsu.lbycpob;

public class GradeCalculator {
    private GradeConstants C;

    public GradeCalculator(GradeConstants C) {
        this.C = C;
    }

    public double computeAverage(double[] scores) {
        if (scores == null || scores.length == 0) {
            return 0.0;
        }
        double total = 0;
        for (double score : scores) {
            total += score;
        }
        return total / scores.length;
    }

    public double computeRawGrade(double labPerformance, double classParticipation,
                                  double teacherEvaluation, double practicalExam,
                                  double project) {
        return (labPerformance     * C.LAB_WEIGHT)
                + (classParticipation * C.PARTICIPATION_WEIGHT)
                + (teacherEvaluation  * C.TEACHER_WEIGHT)
                + (practicalExam      * C.EXAM_WEIGHT)
                + (project            * C.PROJECT_WEIGHT);
    }
}