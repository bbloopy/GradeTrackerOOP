package ph.edu.dlsu.lbycpob;

// ============================================================
// ReportPrinter.java
// RESPONSIBILITY: All formatted console output for reports
// SRP: Renders data to the screen — no input, no computation
// STATIC CONCEPT: All methods are static because:
//   (1) They use no instance fields — everything they need is
//       either passed as a parameter or accessed via static
//       calls to GradeCalculator / GradeConstants.
//   (2) Making them static signals to the reader: "This is a
//       stateless utility class — you never need to store a
//       ReportPrinter object."
//   Callers write: ReportPrinter.printReport(repo)
//   instead of:   new ReportPrinter().printReport(repo)
// ============================================================
public class ReportPrinter {
    // [FORMAT] Prints a separator line of '=' characters
    // [STATIC] No instance state — pure output utility.
    public static void printSeparatorLine() {
        StringBuilder line = new StringBuilder();
        for (int i = 0; i < GradeConstants.SEPARATOR; i++) {
            line.append('=');
        }
        IO.println(line.toString());
    }

    // [REPORT] Prints the full tabular grade report for all students
    // [STATIC] repo is passed as a parameter — nothing stored in this object.
    // [CHANGE] Added ID column header and ID data cell in each student row.
    // [UNDERSTAND] StringBuilder used instead of String concatenation
    // because String is immutable; each + creates a new object.
    // StringBuilder uses a mutable buffer, reducing allocations in loops.
    public static void printReport(StudentRepository repo) {
        // [VALIDATE] Guard: no data to display
        if (repo.getCount() == 0) {
            IO.println("No student data entered yet.");
            return;
        }

        StringBuilder report = new StringBuilder();

        report.append('\n');
        for (int i = 0; i < GradeConstants.SEPARATOR; i++) report.append('=');
        report.append('\n');

        // [TRACE] Column layout:
        //   %-20s = Name      (20 chars, left-aligned)
        //   %-12s = ID        (12 chars, left-aligned)  [NEW]
        //   %-10s = Raw Grade (10 chars, left-aligned)
        //   %-6s  = Rank      (6  chars, left-aligned)
        //   %-15s = Remarks   (remaining)
        report.append(String.format("%-20s %-12s %-10s %-6s %-15s%n",
                "Name", "ID", "Average", "Rank", "Remark"));
        for (int i = 0; i < GradeConstants.SEPARATOR; i++) report.append('-');
        report.append('\n');

        // [FORMAT] Build one row per student
        // [UNDERSTAND] for loop used because the index (i+1) is needed
        // for the row number column.
        for (int i = 0; i < repo.getCount(); i++) {
            Student s = repo.getStudent(i);
            // [TRACE] s.getIdNumber() provides the 8-digit ID string  [NEW]
            // [TRACE] Static call: GradeCalculator.getRemarks(rank)
            report.append(String.format("%-20s %-12s %-10.2f %-6c %-15s%n",
                    s.getName(),
                    s.getIdNumber(),
                    s.getRawGrade(),
                    s.getLetterRank(),
                    GradeCalculator.getRemarks(s.getLetterRank())));
        }

        // [FORMAT] Build table footer
        for (int i = 0; i < GradeConstants.SEPARATOR; i++) report.append('=');
        report.append('\n');

        IO.println(report.toString());
    }

    // [STATS] Prints highest, lowest, and class mean from the repository
    // [STATIC] repo is a parameter — this method owns no state.
    // [TRACE] Guard check scenario: repo.getCount() == 0
    //         When no data exists, display informative message and exit.
    public static void printClassStats(StudentRepository repo) {
        if (repo.getCount() == 0) {
            IO.println("No student data entered yet.");
            return;
        }

        // [TRACE] Proceeding with statistics computation
        IO.println("\n[TRACE] Processing " + repo.getCount() + " student records...");

        // [INIT] Seed with first student so comparisons start correctly
        double highest     = repo.getStudent(0).getRawGrade();
        double lowest      = repo.getStudent(0).getRawGrade();
        String highestName = repo.getStudent(0).getName();
        String lowestName  = repo.getStudent(0).getName();
        double sum = 0;

        // [TRACE] Loop from index 1 — index 0 already seeded above
        // [UNDERSTAND] for loop used because the index is needed to
        // track which student holds the highest/lowest grade.
        for (int i = 0; i < repo.getCount(); i++) {
            double grade = repo.getStudent(i).getRawGrade();
            String name  = repo.getStudent(i).getName();
            if (grade > highest) {
                highest     = grade;
                highestName = name;
            }
            if (grade < lowest) {
                lowest     = grade;
                lowestName = name;
            }
            sum += grade;
        }

        double mean        = sum / repo.getCount();
        String highestRank = String.valueOf(GradeCalculator.assignLetterRank(highest));
        String lowestRank  = String.valueOf(GradeCalculator.assignLetterRank(lowest));
        String meanRank    = String.valueOf(GradeCalculator.assignLetterRank(mean));

        // [FORMAT] Display formatted statistics report
        IO.println("\n");
        printSeparatorLine(); // [TRACE] Static call to sibling static method
        IO.println("\t\t\tCLASS STATISTICS REPORT");
        printSeparatorLine();
        IO.println(String.format("Total Students   : %d", repo.getCount()));
        IO.println();

        // [TRACE] Static calls to GradeCalculator.assignLetterRank(grade)
        IO.println(String.format("Highest Raw Grade: %-12s (%6.2f) - Rank: %s", highestName, highest, highestRank));
        IO.println(String.format("Lowest Raw Grade : %-12s (%6.2f) - Rank: %s", lowestName, lowest, lowestRank));
        IO.println(String.format("Class Mean       : %6.2f - Rank: %s", mean, meanRank));
        IO.println("Average Remark: " + GradeCalculator.getRemarks(GradeCalculator.assignNumericGrade(mean)));
        printSeparatorLine();
    }
}