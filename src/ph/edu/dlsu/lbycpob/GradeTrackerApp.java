package ph.edu.dlsu.lbycpob;

import java.util.Scanner;

public class GradeTrackerApp {
    private IDVerifier idVerifier;
    private StudentInputHandler inputHandler;
    private ReportPrinter printer;
    private StudentRepository repo;
    private GradeConstants C;
    private Scanner sc = new Scanner(System.in);

    public GradeTrackerApp() {
        C = new GradeConstants();

        GradeCalculator calculator = new GradeCalculator(C);

        repo = new StudentRepository();
        repo.setC(C);

        inputHandler = new StudentInputHandler(calculator, C);
        printer      = new ReportPrinter(C, calculator);
        idVerifier   = new IDVerifier(C);
    }

    public void displayMenu() {
        IO.println("\n");
        printer.printSeparatorLine();
        IO.println("\t\t\t\tGRADE TRACKER MENU");
        printer.printSeparatorLine();
        IO.println("1. Enter Student Data");
        IO.println("2. View Report");
        IO.println("3. View Class Statistics");
        IO.println("4. Verify ID");
        IO.println("5. Exit");
        printer.printSeparatorLine();
        IO.print("Choose an option: ");
    }

    public void inputStudentData() {
        int count = inputHandler.inputStudentCount();
        repo.setCount(0);

        for (int i = 0; i < count; i++) {
            Student student = inputHandler.inputOneStudent(i);
            repo.addStudent(student);
        }

        IO.println("\nData entry complete!");
    }
}