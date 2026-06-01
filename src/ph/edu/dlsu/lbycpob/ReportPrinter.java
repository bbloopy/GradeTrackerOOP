package ph.edu.dlsu.lbycpob;

public class ReportPrinter {
    private GradeConstants C;
    private GradeCalculator calculator;

    public ReportPrinter(GradeConstants C, GradeCalculator calculator) {
        this.C = C;
        this.calculator = calculator;
    }

    public void printSeparatorLine() {
        StringBuilder line = new StringBuilder();
        for (int i = 0; i < C.SEPARATOR; i++) {
            line.append('=');
        }
        IO.println(line.toString());
    }

    public void printReport(StudentRepository repo) {
        if (repo.getCount() == 0) {
            IO.println("No student data entered yet.");
            return;
        }

        StringBuilder report = new StringBuilder();

        report.append('\n');
        for (int i = 0; i < C.SEPARATOR; i++) report.append('=');
        report.append('\n');
        report.append(String.format("%-20s %-12s %-10s %-6s %-15s%n",
                "Name", "ID", "Average", "Rank", "Remark"));
        for (int i = 0; i < C.SEPARATOR; i++) report.append('-');
        report.append('\n');

        for (int i = 0; i < repo.getCount(); i++) {
            Student s = repo.getStudent(i);
            report.append(String.format("%-20s %-12s %-10.2f %-6c %-15s%n",
                    s.getName(),
                    s.getIdNumber(),
                    s.getRawGrade(),
                    s.getLetterRank(),
                    calculator.getRemarks(s.getLetterRank())));
        }

        for (int i = 0; i < C.SEPARATOR; i++) report.append('=');
        report.append('\n');

        IO.println(report.toString());
    }

    public void printClassStats(StudentRepository repo) {
        if (repo.getCount() == 0) {
            IO.println("No student data entered yet.");
            return;
        }

        double highest     = repo.getStudent(0).getRawGrade();
        double lowest      = repo.getStudent(0).getRawGrade();
        String highestName = repo.getStudent(0).getName();
        String lowestName  = repo.getStudent(0).getName();
        double sum = 0;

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
        String highestRank = String.valueOf(calculator.assignLetterRank(highest));
        String lowestRank  = String.valueOf(calculator.assignLetterRank(lowest));
        String meanRank    = String.valueOf(calculator.assignLetterRank(mean));

        IO.println("\n");
        printSeparatorLine();
        IO.println("\t\t\tCLASS STATISTICS REPORT");
        printSeparatorLine();
        IO.println(String.format("Total Students   : %d", repo.getCount()));
        IO.println();
        IO.println(String.format("Highest Raw Grade: %-12s (%6.2f) - Rank: %s", highestName, highest, highestRank));
        IO.println(String.format("Lowest Raw Grade : %-12s (%6.2f) - Rank: %s", lowestName, lowest, lowestRank));
        IO.println(String.format("Class Mean       : %6.2f - Rank: %s", mean, meanRank));
        IO.println("Average Remark: " + calculator.getRemarks(calculator.assignNumericGrade(mean)));
        printSeparatorLine();
    }
}