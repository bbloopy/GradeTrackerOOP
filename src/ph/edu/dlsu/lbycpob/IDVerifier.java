package ph.edu.dlsu.lbycpob;

import java.util.Scanner;

public class IDVerifier {
    private GradeConstants C;
    private Scanner sc = new Scanner(System.in);

    public IDVerifier(GradeConstants C) {
        this.C = C;
    }

    public void verifyID() {
        char again;
        do {
            IO.print("Enter ID: ");
            String id = sc.nextLine().trim();

            String result = validateID(id);
            IO.println(result);

            String answer;
            while (true) {
                IO.print("Check another ID? (yes/y to continue or no/n to quit): ");
                answer = sc.nextLine().trim().toLowerCase();
                if (answer.equals("y") || answer.equals("yes")) {
                    again = 'y';
                    break;
                } else if (answer.equals("n") || answer.equals("no")) {
                    again = 'n';
                    break;
                } else {
                    IO.println("Invalid response. Please try again.");
                }
            }
        } while (again == 'y');
    }

    public String validateID(String id) {
        if (id.length() != C.ID_LENGTH || !id.matches("\\d{" + C.ID_LENGTH + "}")) {
            return "Invalid ID number. Dot product must be divisible by " + C.ID_DIVISOR + ".";
        }

        int dotProduct = calculateDotProduct(id);

        if (dotProduct % C.ID_DIVISOR == 0 && (dotProduct / C.ID_DIVISOR) >= C.FACULTY_THRESHOLD) {
            return "Valid faculty ID number.";
        } else if (dotProduct % C.ID_DIVISOR == 0) {
            return "Valid Student ID number.";
        } else {
            return "Invalid ID number. Dot product must be divisible by " + C.ID_DIVISOR + ".";
        }
    }

    public int calculateDotProduct(String id) {
        if (id == null || id.length() != C.ID_LENGTH || !id.matches("\\d{" + C.ID_LENGTH + "}")) {
            return 0;
        }
        int sum = 0;
        for (int i = 0; i < C.ID_LENGTH; i++) {
            int digit = id.charAt(i) - '0';
            sum += digit * C.ID_WEIGHTS[i];
        }
        return sum;
    }
}