/**
 * Student Class - IMPROVED VERSION
 * CSC372 - Module 7 Portfolio Milestone (Module 6 CT Rewrite)
 *
 * IMPROVEMENTS FROM ORIGINAL:
 * ==========================
 * 1. Added input validation for all fields
 * 2. Added email field for more realistic student data
 * 3. Added equals() and hashCode() methods
 * 4. Added compareTo() for natural ordering
 * 5. Enhanced toString() with better formatting
 * 6. Added validation methods
 * 7. Added copy constructor
 * 8. Comprehensive JavaDoc documentation
 *
 * @author Joseph Pak
 * @version 2.0 (Improved)
 */
public class Student implements Comparable<Student> {
    // ORIGINAL FIELDS
    private int rollno;
    private String name;
    private String address;

    // NEW FIELD - Enhancement for more realistic data
    private String email;

    /**
     * Default constructor
     * IMPROVEMENT: Added default constructor for flexibility
     */
    public Student() {
        this.rollno = 0;
        this.name = "Unknown";
        this.address = "Not specified";
        this.email = "not@specified.com";
    }

    /**
     * Parameterized constructor (ORIGINAL - 3 parameters)
     * IMPROVEMENT: Added validation
     *
     * @param rollno Student roll number (must be positive)
     * @param name Student name (cannot be null or empty)
     * @param address Student address (cannot be null or empty)
     * @throws IllegalArgumentException if validation fails
     */
    public Student(int rollno, String name, String address) {
        validateRollNo(rollno);
        validateName(name);
        validateAddress(address);

        this.rollno = rollno;
        this.name = name.trim();
        this.address = address.trim();
        this.email = generateEmail(name);
    }

    /**
     * Parameterized constructor with email (NEW)
     * IMPROVEMENT: Added 4-parameter constructor
     *
     * @param rollno Student roll number
     * @param name Student name
     * @param address Student address
     * @param email Student email
     */
    public Student(int rollno, String name, String address, String email) {
        validateRollNo(rollno);
        validateName(name);
        validateAddress(address);
        validateEmail(email);

        this.rollno = rollno;
        this.name = name.trim();
        this.address = address.trim();
        this.email = email.trim();
    }

    /**
     * Copy constructor (NEW)
     * IMPROVEMENT: Added for creating deep copies
     *
     * @param other Student object to copy
     */
    public Student(Student other) {
        if (other == null) {
            throw new IllegalArgumentException("Cannot copy null Student");
        }
        this.rollno = other.rollno;
        this.name = other.name;
        this.address = other.address;
        this.email = other.email;
    }

    // ========================================================================
    // VALIDATION METHODS (NEW - IMPROVEMENT #1)
    // ========================================================================

    /**
     * Validates roll number
     * @param rollno Roll number to validate
     * @throws IllegalArgumentException if invalid
     */
    private void validateRollNo(int rollno) {
        if (rollno <= 0) {
            throw new IllegalArgumentException("Roll number must be positive");
        }
    }

    /**
     * Validates name
     * @param name Name to validate
     * @throws IllegalArgumentException if invalid
     */
    private void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
    }

    /**
     * Validates address
     * @param address Address to validate
     * @throws IllegalArgumentException if invalid
     */
    private void validateAddress(String address) {
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("Address cannot be null or empty");
        }
    }

    /**
     * Validates email (NEW)
     * @param email Email to validate
     * @throws IllegalArgumentException if invalid
     */
    private void validateEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }
        if (!email.contains("@")) {
            throw new IllegalArgumentException("Email must contain @");
        }
    }

    /**
     * Generates email from name (NEW)
     * IMPROVEMENT: Auto-generate email for convenience
     *
     * @param name Student name
     * @return Generated email address
     */
    private String generateEmail(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "student@university.edu";
        }
        String cleanName = name.trim().toLowerCase().replace(" ", ".");
        return cleanName + "@university.edu";
    }

    // ========================================================================
    // GETTERS (ORIGINAL - kept for compatibility)
    // ========================================================================

    public int getRollno() {
        return rollno;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    /**
     * Gets email (NEW)
     * @return student email
     */
    public String getEmail() {
        return email;
    }

    // ========================================================================
    // SETTERS (ORIGINAL - IMPROVED with validation)
    // ========================================================================

    /**
     * Sets roll number
     * IMPROVEMENT: Added validation
     */
    public void setRollno(int rollno) {
        validateRollNo(rollno);
        this.rollno = rollno;
    }

    /**
     * Sets name
     * IMPROVEMENT: Added validation and trimming
     */
    public void setName(String name) {
        validateName(name);
        this.name = name.trim();
    }

    /**
     * Sets address
     * IMPROVEMENT: Added validation and trimming
     */
    public void setAddress(String address) {
        validateAddress(address);
        this.address = address.trim();
    }

    /**
     * Sets email (NEW)
     */
    public void setEmail(String email) {
        validateEmail(email);
        this.email = email.trim();
    }

    // ========================================================================
    // COMPARISON METHODS (NEW - IMPROVEMENT #2)
    // ========================================================================

    /**
     * Compares students by roll number (natural ordering)
     * IMPROVEMENT: Implements Comparable interface
     *
     * @param other Student to compare to
     * @return negative if this < other, 0 if equal, positive if this > other
     */
    @Override
    public int compareTo(Student other) {
        if (other == null) {
            throw new NullPointerException("Cannot compare to null Student");
        }
        return Integer.compare(this.rollno, other.rollno);
    }

    /**
     * Checks equality based on roll number
     * IMPROVEMENT: Added proper equals() method
     *
     * @param obj Object to compare
     * @return true if equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Student student = (Student) obj;
        return rollno == student.rollno;
    }

    /**
     * Generates hash code based on roll number
     * IMPROVEMENT: Added hashCode() to complement equals()
     *
     * @return hash code
     */
    @Override
    public int hashCode() {
        return Integer.hashCode(rollno);
    }

    // ========================================================================
    // STRING REPRESENTATION (IMPROVED)
    // ========================================================================

    /**
     * Returns formatted string representation
     * IMPROVEMENT: Enhanced formatting with email field
     *
     * @return formatted string
     */
    @Override
    public String toString() {
        return String.format("Student[RollNo: %d, Name: %-25s, Email: %-30s, Address: %s]",
                           rollno, name, email, address);
    }

    /**
     * Returns detailed string representation (NEW)
     * IMPROVEMENT: Added for detailed display
     *
     * @return detailed formatted string
     */
    public String toDetailedString() {
        return String.format(
            "╔════════════════════════════════════════════════════════════════╗\n" +
            "║ STUDENT DETAILS                                                ║\n" +
            "╠════════════════════════════════════════════════════════════════╣\n" +
            "  Roll Number : %d\n" +
            "  Name        : %s\n" +
            "  Email       : %s\n" +
            "  Address     : %s\n" +
            "╚════════════════════════════════════════════════════════════════╝",
            rollno, name, email, address
        );
    }

    /**
     * Returns CSV format (NEW)
     * IMPROVEMENT: Added for data export capability
     *
     * @return CSV formatted string
     */
    public String toCSV() {
        return String.format("%d,%s,%s,%s", rollno, name, email, address);
    }
}
