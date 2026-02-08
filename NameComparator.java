import java.util.Comparator;

/**
 * NameComparator - IMPROVED VERSION
 * CSC372 - Module 7 Portfolio Milestone (Module 6 CT Rewrite)
 *
 * Comparator for sorting Student objects by name.
 *
 * IMPROVEMENTS FROM ORIGINAL:
 * ==========================
 * 1. Added null-safety checks
 * 2. Added case-insensitive comparison option
 * 3. Added comprehensive JavaDoc documentation
 * 4. Added secondary sort by roll number when names are equal
 * 5. Better error handling
 *
 * @author Joseph Pak
 * @version 2.0 (Improved)
 */
public class NameComparator implements Comparator<Student> {

    private boolean caseSensitive;

    /**
     * Default constructor
     * IMPROVEMENT: Creates case-insensitive comparator by default
     */
    public NameComparator() {
        this.caseSensitive = false;
    }

    /**
     * Parameterized constructor (NEW)
     * IMPROVEMENT: Allows user to specify case sensitivity
     *
     * @param caseSensitive true for case-sensitive, false for case-insensitive
     */
    public NameComparator(boolean caseSensitive) {
        this.caseSensitive = caseSensitive;
    }

    /**
     * Compares two Student objects by name
     * IMPROVEMENT: Added null-safety and secondary sort
     *
     * Primary sort: By name (case-insensitive by default)
     * Secondary sort: By roll number if names are equal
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

        // Get names
        String name1 = s1.getName();
        String name2 = s2.getName();

        // Primary comparison by name
        int nameComparison;
        if (caseSensitive) {
            nameComparison = name1.compareTo(name2);
        } else {
            // IMPROVEMENT: Case-insensitive comparison by default
            nameComparison = name1.compareToIgnoreCase(name2);
        }

        // IMPROVEMENT: Secondary sort by roll number if names are equal
        if (nameComparison == 0) {
            return Integer.compare(s1.getRollno(), s2.getRollno());
        }

        return nameComparison;
    }

    /**
     * Checks if this comparator is case-sensitive (NEW)
     * IMPROVEMENT: Added getter for case sensitivity
     *
     * @return true if case-sensitive, false otherwise
     */
    public boolean isCaseSensitive() {
        return caseSensitive;
    }

    /**
     * Sets case sensitivity (NEW)
     * IMPROVEMENT: Added setter for flexibility
     *
     * @param caseSensitive true for case-sensitive, false for case-insensitive
     */
    public void setCaseSensitive(boolean caseSensitive) {
        this.caseSensitive = caseSensitive;
    }

    /**
     * Returns string representation (NEW)
     * IMPROVEMENT: Added for debugging
     *
     * @return description of this comparator
     */
    @Override
    public String toString() {
        return "NameComparator[caseSensitive=" + caseSensitive + "]";
    }
}
