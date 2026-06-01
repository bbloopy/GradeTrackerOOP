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
}