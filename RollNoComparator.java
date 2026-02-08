import java.util.Comparator;

/**
 * RollNoComparator - IMPROVED VERSION
 * CSC372 - Module 7 Portfolio Milestone (Module 6 CT Rewrite)
 *
 * Comparator for sorting Student objects by roll number.
 *
 * IMPROVEMENTS FROM ORIGINAL:
 * ==========================
 * 1. Added null-safety checks
 * 2. Added descending order option
 * 3. Added comprehensive JavaDoc documentation
 * 4. Added secondary sort by name when roll numbers are equal
 * 5. Better error handling
 *
 * @author Joseph Pak
 * @version 2.0 (Improved)
 */
public class RollNoComparator implements Comparator<Student> {

    private boolean descending;

    /**
     * Default constructor
     * IMPROVEMENT: Creates ascending order comparator by default
     */
    public RollNoComparator() {
        this.descending = false;
    }

    /**
     * Parameterized constructor (NEW)
     * IMPROVEMENT: Allows user to specify sort order
     *
     * @param descending true for descending order, false for ascending
     */
    public RollNoComparator(boolean descending) {
        this.descending = descending;
    }

    /**
     * Compares two Student objects by roll number
     * IMPROVEMENT: Added null-safety and secondary sort
     *
     * Primary sort: By roll number (ascending by default)
     * Secondary sort: By name if roll numbers are equal
     *
     * @param s1 First student
     * @param s2 Second student
     * @return negative if s1 < s2, 0 if equal, positive if s1 > s2
     * @throws NullPointerException if either student is null
     */
    @Override
    public int compare(Student s1, Student s2) {
        // IMPROVEMENT: Null-safety checks
        if (s1 == null && s2 == null) {
            return 0;
        }
        if (s1 == null) {
            return -1;
        }
        if (s2 == null) {
            return 1;
        }

        // Primary comparison by roll number
        int rollNoComparison;
        if (descending) {
            // IMPROVEMENT: Support for descending order
            rollNoComparison = Integer.compare(s2.getRollno(), s1.getRollno());
        } else {
            rollNoComparison = Integer.compare(s1.getRollno(), s2.getRollno());
        }

        // IMPROVEMENT: Secondary sort by name if roll numbers are equal
        if (rollNoComparison == 0) {
            return s1.getName().compareToIgnoreCase(s2.getName());
        }

        return rollNoComparison;
    }

    /**
     * Checks if this comparator sorts in descending order (NEW)
     * IMPROVEMENT: Added getter for sort order
     *
     * @return true if descending, false if ascending
     */
    public boolean isDescending() {
        return descending;
    }

    /**
     * Sets sort order (NEW)
     * IMPROVEMENT: Added setter for flexibility
     *
     * @param descending true for descending, false for ascending
     */
    public void setDescending(boolean descending) {
        this.descending = descending;
    }

    /**
     * Returns string representation (NEW)
     * IMPROVEMENT: Added for debugging
     *
     * @return description of this comparator
     */
    @Override
    public String toString() {
        return "RollNoComparator[order=" + (descending ? "descending" : "ascending") + "]";
    }
}
