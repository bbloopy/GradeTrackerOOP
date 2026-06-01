package ph.edu.dlsu.lbycpob;

// ============================================================
// Student.java
// RESPONSIBILITY: Stores a single student's data (data model)
// SRP: Pure data container — no I/O, no computation
// STATIC CONCEPT: NO static members here — and intentionally so.
//   Each Student object holds its OWN name, rawGrade, etc.
//   If these were static, ALL students would share one name,
//   one grade, and so on — which is clearly wrong.
//   RULE: Use instance fields when each object needs its own copy.
// ============================================================
public class Student {
    // [DECLARE] Instance fields — each Student object gets its own copy
    // [UNDERSTAND] "private" means only methods inside Student can read
    //              or write these directly. Outside classes must use getters/setters.
    private String name;
    private String idNumber;
    private double rawGrade;
    private String numericGrade;
    private char letterRank;

    // [CONSTRUCT] Constructor
    public Student() {
        this.name = "";
        this.idNumber = "";
        this.rawGrade = 0.0;
        this.numericGrade = "0.0";
        this.letterRank = 'F';
    }

    // [CONSTRUCT] Constructor: accepts all fields at creation
    // [UNDERSTAND] Uses setters so validation logic is applied automatically.
    //              If a bad value is passed, the setter prints an error
    //              and leaves the field at its default (0 / null / '\0').
    public Student(String name, String idNumber, double rawGrade,
                   String numericGrade, char letterRank) {
        setName(name);
        setIdNumber(idNumber);
        setRawGrade(rawGrade);
        setNumericGrade(numericGrade);
        setLetterRank(letterRank);
    }

    // [GETTER] Returns student name
    public String getName() {
        return name;
    }

    // [SETTER] Sets student name with validation
    // [UNDERSTAND] Name cannot be null or blank
    // [DECISION] If invalid, prints error and leaves name unchanged
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return;
        }
        this.name = name.trim();
    }

    // [GETTER] Returns student ID number string
    public String getIdNumber() {
        return idNumber;
    }

    // [SETTER] Sets student ID number
    public void setIdNumber(String idNumber) {
        if (idNumber == null || idNumber.trim().isEmpty()) {
            return;
        }
        this.idNumber = idNumber.trim();
    }

    // [GETTER] Returns raw grade (weighted score)
    public double getRawGrade() {
        return rawGrade;
    }

    // [SETTER] Sets raw grade with validation
    // [UNDERSTAND] Raw grade must be between 0.0 and 100.0
    // [DECISION] If out of range, prints error and leaves rawGrade unchanged
    public void setRawGrade(double rawGrade) {
        if (Double.isNaN(rawGrade) || rawGrade < 0.0 || rawGrade > 100.0) {
            return;
        }
        this.rawGrade = rawGrade;
    }

    // [GETTER] Returns numeric grade string (e.g., "3.5")
    public String getNumericGrade() {
        return numericGrade;
    }

    // [SETTER] Sets numeric grade string with validation
    // [UNDERSTAND] Numeric grade must be a valid format (e.g., "4.0", "3.5", "0.0")
    // [DECISION] If null or blank, prints error and leaves numericGrade unchanged
    public void setNumericGrade(String numericGrade) {
        if (numericGrade == null || numericGrade.trim().isEmpty()) {
            return;
        }
        this.numericGrade = numericGrade.trim();
    }

    // [GETTER] Returns letter rank char (e.g., 'A')
    public char getLetterRank() {
        return letterRank;
    }

    // [SETTER] Sets letter rank with validation
    // [UNDERSTAND] Valid letter ranks are S, A, B, C, D, E, P, F
    // [DECISION] If invalid, prints error and leaves letterRank unchanged
    public void setLetterRank(char letterRank) {
        char upper = Character.toUpperCase(letterRank);
        if ("SABCDEPF".indexOf(upper) == -1) {
            return;
        }
        this.letterRank = upper;
    }
}