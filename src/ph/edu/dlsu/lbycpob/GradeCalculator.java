package ph.edu.dlsu.lbycpob;

// ============================================================
// GradeCalculator.java
// RESPONSIBILITY: All grade computation logic
// SRP: Computes averages, raw grades, numeric grades, letter
//      ranks, and remarks — no I/O, no storage
// STATIC CONCEPT: Every method here is static because:
//   (1) None of them use instance fields (there is no "this.x").
//   (2) They are pure functions — output depends only on the
//       parameters passed in, nothing stored in the object.
//   (3) Callers write GradeCalculator.computeAverage(scores)
//       instead of "new GradeCalculator().computeAverage(scores)".
//   RULE OF THUMB: If a method never touches "this", make it static.
// ============================================================

public class GradeCalculator {

    // [COMPUTE] AVERAGE COMPUTATION METHOD
    // [STATIC] No instance state used — purely input → output math.
    // [TRACE] Input:  scores array of doubles (size varies)
    // [TRACE] Output: arithmetic mean as double
    // [UNDERSTAND] I used a for-each loop because I only need to read
    // values, not modify them or access indices.
    public static double computeAverage(double[] scores) {
        // [VALIDATE] Guard clause for null or empty array
        if (scores == null || scores.length == 0) {
            return 0.0;
        }
        // [TRACE] Accumulator pattern: sum = sum + score
        double total = 0;
        for (double score : scores) {
            total += score;
        }
        // [TRACE] Return sum divided by number of elements
        return total / scores.length;
    }

    // [COMPUTE] RAW GRADE COMPUTATION METHOD (individual parameters)
    // [STATIC] Reads only its parameters and GradeConstants static fields.
    //          No instance variables touched — qualifies as static.
    // [TRACE] Input:  five component scores (0.0 – 100.0 each)
    // [TRACE] Output: weighted raw score rounded to 2 decimal places
    // [UNDERSTAND] Using individual parameters makes the method signature
    // self-documenting; callers must supply all five components explicitly,
    // reducing the chance of misplacing array indices.
    public static double computeRawGrade(double labPerformance,
                                         double classParticipation,
                                         double teacherEvaluation,
                                         double practicalExam,
                                         double project) {

        // [TRACE] Each component multiplied by its weight, then summed
        // [UNDERSTAND] GradeConstants.LAB_WEIGHT replaces the old C.LAB_WEIGHT
        //              because GradeConstants fields are now static — accessed
        //              directly via the class name, no object needed.
        return (labPerformance     * GradeConstants.LAB_WEIGHT)
                + (classParticipation * GradeConstants.PARTICIPATION_WEIGHT)
                + (teacherEvaluation  * GradeConstants.TEACHER_WEIGHT)
                + (practicalExam      * GradeConstants.EXAM_WEIGHT)
                + (project            * GradeConstants.PROJECT_WEIGHT);
    }

    // [GRADE] NUMERIC GRADE ASSIGNMENT METHOD
    // [STATIC] Pure function: same input always produces the same output.
    // [TRACE] avg = 97.0 -> avg >= 96.0 true  -> "4.0"
    // [TRACE] avg = 86.6 -> avg >= 83.0 true  -> "2.5"
    // [TRACE] avg = 65.0 -> all conditions false -> "0.0"
    // [UNDERSTAND] if-else-if ladder used because boundaries are numeric
    // ranges, not discrete values a switch expression can test directly.
    public static String assignNumericGrade(double avg) {
        if (avg >= 96) return "4.0";
        else if (avg >= 92) return "3.5";
        else if (avg >= 88) return "3.0";
        else if (avg >= 83) return "2.5";
        else if (avg >= 78) return "2.0";
        else if (avg >= 74) return "1.5";
        else if (avg >= 70) return "1.0";
        else return "0.0";
    }

    // [GRADE] LETTER RANK ASSIGNMENT METHOD
    // [STATIC] Pure function — no instance fields referenced.
    // [TRACE] avg = 97.0 -> 'S'   avg = 86.6 -> 'C'
    // [TRACE] avg = 72.0 -> 'P'   avg = 65.0 -> 'F'
    public static char assignLetterRank(double avg) {
        if (avg >= 96) return 'S';
        else if (avg >= 92) return 'A';
        else if (avg >= 88) return 'B';
        else if (avg >= 83) return 'C';
        else if (avg >= 78) return 'D';
        else if (avg >= 74) return 'E';
        else if (avg >= 70) return 'P';
        else return 'F';
    }

    // [REMARK] REMARKS METHOD — overloaded for numeric grade String
    // [STATIC] Input string maps deterministically to an output string.
    //          No object state involved — static is correct here.
    // [TRACE] Input:  grade string e.g. "4.0", "3.5" … "0.0"
    // [TRACE] Output: remark string describing performance level
    // [UNDERSTAND] Switch expression used because inputs are a small,
    // discrete set of known strings — more readable than if-else chains.
    public static String getRemarks(String grade) {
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

    // [REMARK] REMARKS METHOD — overloaded for letter rank char
    // [STATIC] Same reasoning: pure mapping, no instance state.
    // [UNDERSTAND] Java allows two methods with the same name "getRemarks"
    //              as long as their parameter types differ — this is called
    //              METHOD OVERLOADING. The compiler picks the right one
    //              based on whether you pass a String or a char.
    // [TRACE] Input:  rank char e.g. 'S', 'A', 'B' … 'F'
    // [TRACE] Output: remark string describing performance level
    public static String getRemarks(char rank) {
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