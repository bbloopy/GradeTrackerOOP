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

    public String assignNumericGrade(double avg) {
        if (avg >= 96) return "4.0";
        else if (avg >= 92) return "3.5";
        else if (avg >= 88) return "3.0";
        else if (avg >= 83) return "2.5";
        else if (avg >= 78) return "2.0";
        else if (avg >= 74) return "1.5";
        else if (avg >= 70) return "1.0";
        else return "0.0";
    }

    public char assignLetterRank(double avg) {
        if (avg >= 96) return 'S';
        else if (avg >= 92) return 'A';
        else if (avg >= 88) return 'B';
        else if (avg >= 83) return 'C';
        else if (avg >= 78) return 'D';
        else if (avg >= 74) return 'E';
        else if (avg >= 70) return 'P';
        else return 'F';
    }

    public String getRemarks(String grade) {
        if (grade == null) return "Unknown";
        return switch (grade.trim()) {
            case "4.0" -> "Excellent";
            case "3.5" -> "Superior";
            case "3.0" -> "Very Good";
            case "2.5" -> "Good";
            case "2.0" -> "Satisfactory";
            case "1.5" -> "Fair";
            case "1.0" -> "Poor/Passed";
            case "0.0" -> "Failed";
            default    -> "Unknown";
        };
    }

    public String getRemarks(char rank) {
        return switch (Character.toUpperCase(rank)) {
            case 'S' -> "Excellent";
            case 'A' -> "Superior";
            case 'B' -> "Very Good";
            case 'C' -> "Good";
            case 'D' -> "Satisfactory";
            case 'E' -> "Fair";
            case 'P' -> "Poor/Passed";
            case 'F' -> "Failed";
            default  -> "Unknown";
        };
    }
}