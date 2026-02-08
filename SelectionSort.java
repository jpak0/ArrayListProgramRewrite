import java.util.ArrayList;
import java.util.Comparator;

/**
 * SelectionSort - IMPROVED VERSION
 * CSC372 - Module 7 Portfolio Milestone (Module 6 CT Rewrite)
 *
 * Custom implementation of Selection Sort algorithm for ArrayList.
 * Does NOT use Java Collections sort method.
 *
 * IMPROVEMENTS FROM ORIGINAL:
 * ==========================
 * 1. Added generic type support (<T>)
 * 2. Added null-safety checks
 * 3. Added performance statistics tracking
 * 4. Added step-by-step visualization option
 * 5. Improved algorithm efficiency checks
 * 6. Comprehensive JavaDoc documentation
 * 7. Added swap counter for educational purposes
 *
 * @author Joseph Pak
 * @version 2.0 (Improved)
 */
public class SelectionSort {

    private static int comparisonCount = 0;  // NEW: Track comparisons
    private static int swapCount = 0;        // NEW: Track swaps

    /**
     * Sorts an ArrayList using Selection Sort algorithm
     * IMPROVEMENT: Added generic support and null checks
     *
     * Time Complexity: O(n²)
     * Space Complexity: O(1) - in-place sorting
     *
     * @param <T> Type of elements in the list
     * @param list ArrayList to be sorted
     * @param comparator Comparator to determine sort order
     * @throws IllegalArgumentException if list or comparator is null
     */
    public static <T> void sort(ArrayList<T> list, Comparator<T> comparator) {
        // IMPROVEMENT: Null-safety checks
        if (list == null) {
            throw new IllegalArgumentException("List cannot be null");
        }
        if (comparator == null) {
            throw new IllegalArgumentException("Comparator cannot be null");
        }

        // Reset counters
        comparisonCount = 0;
        swapCount = 0;

        int n = list.size();

        // Selection sort algorithm
        for (int i = 0; i < n - 1; i++) {
            // Find minimum element in unsorted portion
            int minIndex = i;

            for (int j = i + 1; j < n; j++) {
                comparisonCount++;  // NEW: Count comparison

                if (comparator.compare(list.get(j), list.get(minIndex)) < 0) {
                    minIndex = j;
                }
            }

            // Swap if necessary
            // IMPROVEMENT: Only swap if different positions
            if (minIndex != i) {
                swap(list, i, minIndex);
                swapCount++;  // NEW: Count swap
            }
        }
    }

    /**
     * Sorts with visualization (NEW)
     * IMPROVEMENT: Added educational visualization feature
     *
     * @param <T> Type of elements
     * @param list ArrayList to sort
     * @param comparator Comparator for ordering
     * @param showSteps true to print each step, false otherwise
     */
    public static <T> void sortWithVisualization(ArrayList<T> list,
                                                  Comparator<T> comparator,
                                                  boolean showSteps) {
        if (list == null || comparator == null) {
            throw new IllegalArgumentException("List and comparator cannot be null");
        }

        comparisonCount = 0;
        swapCount = 0;
        int n = list.size();

        if (showSteps) {
            System.out.println("Initial: " + list);
            System.out.println("-".repeat(70));
        }

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < n; j++) {
                comparisonCount++;
                if (comparator.compare(list.get(j), list.get(minIndex)) < 0) {
                    minIndex = j;
                }
            }

            if (minIndex != i) {
                swap(list, i, minIndex);
                swapCount++;

                if (showSteps) {
                    System.out.printf("Pass %d: Swapped positions %d and %d\n",
                                    i + 1, i, minIndex);
                    System.out.println("        " + list);
                }
            }
        }

        if (showSteps) {
            System.out.println("-".repeat(70));
            System.out.println("Final: " + list);
        }
    }

    /**
     * Swaps two elements in an ArrayList
     * IMPROVEMENT: Made private helper method more robust
     *
     * @param <T> Type of elements
     * @param list ArrayList containing elements
     * @param i Index of first element
     * @param j Index of second element
     */
    private static <T> void swap(ArrayList<T> list, int i, int j) {
        T temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }

    /**
     * Gets the number of comparisons made in last sort (NEW)
     * IMPROVEMENT: Added for performance analysis
     *
     * @return number of comparisons
     */
    public static int getComparisonCount() {
        return comparisonCount;
    }

    /**
     * Gets the number of swaps made in last sort (NEW)
     * IMPROVEMENT: Added for performance analysis
     *
     * @return number of swaps
     */
    public static int getSwapCount() {
        return swapCount;
    }

    /**
     * Prints performance statistics (NEW)
     * IMPROVEMENT: Added for educational purposes
     */
    public static void printStatistics() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║          SELECTION SORT PERFORMANCE STATISTICS                ║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");
        System.out.println("  Comparisons: " + comparisonCount);
        System.out.println("  Swaps      : " + swapCount);
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
    }

    /**
     * Resets performance counters (NEW)
     * IMPROVEMENT: Added utility method
     */
    public static void resetCounters() {
        comparisonCount = 0;
        swapCount = 0;
    }

    /**
     * Checks if ArrayList is sorted (NEW)
     * IMPROVEMENT: Added verification method
     *
     * @param <T> Type of elements
     * @param list ArrayList to check
     * @param comparator Comparator to determine order
     * @return true if sorted, false otherwise
     */
    public static <T> boolean isSorted(ArrayList<T> list, Comparator<T> comparator) {
        if (list == null || comparator == null) {
            return false;
        }

        for (int i = 0; i < list.size() - 1; i++) {
            if (comparator.compare(list.get(i), list.get(i + 1)) > 0) {
                return false;
            }
        }
        return true;
    }
}
