import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * StudentManager - IMPROVED VERSION
 * CSC372 - Module 7 Portfolio Milestone (Module 6 CT Rewrite)
 *
 * Main program managing ArrayList of Student objects with sorting capabilities.
 *
 * IMPROVEMENTS FROM ORIGINAL:
 * ==========================
 * 1. Added menu-driven interface (NEW)
 * 2. Added multiple test cases (3 different scenarios)
 * 3. Added search functionality
 * 4. Added individual student display
 * 5. Added statistics display
 * 6. Added input validation and exception handling
 * 7. Added visualization options
 * 8. Better code organization with separate methods
 * 9. Professional formatting and user experience
 *
 * @author Joseph Pak
 * @version 2.0 (Improved)
 */
public class StudentManager {

    private static ArrayList<Student> students;
    private static Scanner scanner;

    /**
     * Main method - Entry point
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        students = new ArrayList<>();
        scanner = new Scanner(System.in);

        printWelcomeHeader();

        // IMPROVEMENT: Initialize with 10 students
        initializeStudents();

        // IMPROVEMENT: Menu-driven interface
        boolean running = true;
        while (running) {
            try {
                displayMenu();
                int choice = getMenuChoice();

                switch (choice) {
                    case 1:
                        displayAllStudents();
                        break;
                    case 2:
                        sortByName();
                        break;
                    case 3:
                        sortByRollNo();
                        break;
                    case 4:
                        searchStudent();
                        break;
                    case 5:
                        displayStatistics();
                        break;
                    case 6:
                        runTestCase1();
                        break;
                    case 7:
                        runTestCase2();
                        break;
                    case 8:
                        runTestCase3();
                        break;
                    case 9:
                        running = false;
                        printExitMessage();
                        break;
                    default:
                        System.out.println("\n✗ Invalid option. Please choose 1-9.");
                }

                if (running && choice >= 1 && choice <= 8) {
                    System.out.print("\nPress Enter to continue...");
                    scanner.nextLine();
                }

            } catch (InputMismatchException e) {
                System.out.println("\n✗ ERROR: Invalid input. Please enter a number.");
                scanner.nextLine(); // Clear buffer
            } catch (Exception e) {
                System.out.println("\n✗ ERROR: " + e.getMessage());
            }
        }

        scanner.close();
    }

    /**
     * Prints welcome header (NEW)
     * IMPROVEMENT: Professional branding
     */
    private static void printWelcomeHeader() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                                ║");
        System.out.println("║           STUDENT MANAGEMENT SYSTEM - IMPROVED v2.0            ║");
        System.out.println("║           CSC372 - Module 7 Portfolio Milestone               ║");
        System.out.println("║           (Improved Module 6 Critical Thinking)                ║");
        System.out.println("║                                                                ║");
        System.out.println("║           Author: Joseph Pak                                   ║");
        System.out.println("║                                                                ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
    }

    /**
     * Displays main menu (NEW)
     * IMPROVEMENT: Menu-driven interface
     */
    private static void displayMenu() {
        System.out.println("\n" + "═".repeat(70));
        System.out.println("MAIN MENU");
        System.out.println("═".repeat(70));
        System.out.println("1. Display All Students");
        System.out.println("2. Sort by Name");
        System.out.println("3. Sort by Roll Number");
        System.out.println("4. Search Student");
        System.out.println("5. Display Statistics");
        System.out.println("6. Run Test Case 1 (Sort by Name)");
        System.out.println("7. Run Test Case 2 (Sort by Roll Number)");
        System.out.println("8. Run Test Case 3 (Both Sorts with Visualization)");
        System.out.println("9. Exit");
        System.out.println("═".repeat(70));
    }

    /**
     * Gets menu choice with validation (NEW)
     * IMPROVEMENT: Input validation
     *
     * @return valid menu choice
     */
    private static int getMenuChoice() {
        System.out.print("Enter your choice (1-9): ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        return choice;
    }

    /**
     * Initializes ArrayList with 10 students (ORIGINAL requirement)
     * IMPROVEMENT: Better data variety
     */
    private static void initializeStudents() {
        System.out.println("\nInitializing ArrayList with 10 students...");

        students.clear();

        // Add 10 diverse students
        students.add(new Student(105, "Alice Johnson", "123 Maple St, Boston, MA"));
        students.add(new Student(102, "Bob Smith", "456 Oak Ave, New York, NY"));
        students.add(new Student(108, "Charlie Brown", "789 Pine Rd, Chicago, IL"));
        students.add(new Student(101, "Diana Martinez", "321 Elm Dr, Los Angeles, CA"));
        students.add(new Student(107, "Eve Davis", "654 Cedar Ln, Houston, TX"));
        students.add(new Student(103, "Frank Wilson", "987 Birch Ct, Phoenix, AZ"));
        students.add(new Student(110, "Grace Lee", "147 Spruce Way, Philadelphia, PA"));
        students.add(new Student(104, "Henry Taylor", "258 Willow Pl, San Antonio, TX"));
        students.add(new Student(109, "Ivy Anderson", "369 Ash Blvd, San Diego, CA"));
        students.add(new Student(106, "Jack Thomas", "741 Walnut St, Dallas, TX"));

        System.out.println("✓ Successfully loaded " + students.size() + " students into ArrayList.\n");
    }

    /**
     * Displays all students (NEW)
     * IMPROVEMENT: Professional formatting
     */
    private static void displayAllStudents() {
        System.out.println("\n" + "─".repeat(70));
        System.out.println("ALL STUDENTS IN ARRAYLIST");
        System.out.println("─".repeat(70));

        if (students.isEmpty()) {
            System.out.println("No students in the system.");
            return;
        }

        for (int i = 0; i < students.size(); i++) {
            System.out.printf("%2d. %s\n", (i + 1), students.get(i).toString());
        }

        System.out.println("─".repeat(70));
        System.out.println("Total Students: " + students.size());
    }

    /**
     * Sorts students by name (ORIGINAL requirement)
     * IMPROVEMENT: Added visualization and statistics
     */
    private static void sortByName() {
        System.out.println("\n" + "─".repeat(70));
        System.out.println("SORTING BY NAME (Case-Insensitive)");
        System.out.println("─".repeat(70));

        System.out.println("\nBefore sorting:");
        displayStudentList();

        // Create comparator and sort
        NameComparator nameComparator = new NameComparator();
        SelectionSort.sort(students, nameComparator);

        System.out.println("\nAfter sorting by name:");
        displayStudentList();

        // IMPROVEMENT: Display statistics
        SelectionSort.printStatistics();

        // IMPROVEMENT: Verify sort
        boolean isSorted = SelectionSort.isSorted(students, nameComparator);
        System.out.println("\nSort verification: " + (isSorted ? "✓ PASSED" : "✗ FAILED"));
    }

    /**
     * Sorts students by roll number (ORIGINAL requirement)
     * IMPROVEMENT: Added visualization and statistics
     */
    private static void sortByRollNo() {
        System.out.println("\n" + "─".repeat(70));
        System.out.println("SORTING BY ROLL NUMBER (Ascending)");
        System.out.println("─".repeat(70));

        System.out.println("\nBefore sorting:");
        displayStudentList();

        // Create comparator and sort
        RollNoComparator rollNoComparator = new RollNoComparator();
        SelectionSort.sort(students, rollNoComparator);

        System.out.println("\nAfter sorting by roll number:");
        displayStudentList();

        // IMPROVEMENT: Display statistics
        SelectionSort.printStatistics();

        // IMPROVEMENT: Verify sort
        boolean isSorted = SelectionSort.isSorted(students, rollNoComparator);
        System.out.println("\nSort verification: " + (isSorted ? "✓ PASSED" : "✗ FAILED"));
    }

    /**
     * Searches for a student (NEW)
     * IMPROVEMENT: Added search functionality
     */
    private static void searchStudent() {
        System.out.println("\n" + "─".repeat(70));
        System.out.println("SEARCH STUDENT");
        System.out.println("─".repeat(70));

        System.out.print("\nEnter roll number to search: ");
        int rollNo = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Student found = null;
        for (Student student : students) {
            if (student.getRollno() == rollNo) {
                found = student;
                break;
            }
        }

        if (found != null) {
            System.out.println("\n✓ Student found:");
            System.out.println(found.toDetailedString());
        } else {
            System.out.println("\n✗ Student with roll number " + rollNo + " not found.");
        }
    }

    /**
     * Displays statistics (NEW)
     * IMPROVEMENT: Added statistics feature
     */
    private static void displayStatistics() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                    SYSTEM STATISTICS                           ║");
        System.out.println("╠════════════════════════════════════════════════════════════════╣");
        System.out.println("  Total Students      : " + students.size());
        System.out.println("  ArrayList Capacity  : Dynamic");
        System.out.println("  Data Structure      : ArrayList<Student>");
        System.out.println("  Sort Algorithm      : Selection Sort");
        System.out.println("  Time Complexity     : O(n²)");
        System.out.println("  Space Complexity    : O(1)");
        System.out.println("╚════════════════════════════════════════════════════════════════╝");
    }

    /**
     * Test Case 1: Sort by Name (NEW)
     * IMPROVEMENT: Dedicated test case method
     */
    private static void runTestCase1() {
        System.out.println("\n" + "═".repeat(70));
        System.out.println("TEST CASE 1: SORT BY NAME");
        System.out.println("═".repeat(70));

        // Reinitialize for fresh test
        initializeStudents();

        System.out.println("Original order:");
        displayStudentList();

        System.out.println("\nSorting by name...");
        NameComparator nameComparator = new NameComparator();
        SelectionSort.sort(students, nameComparator);

        System.out.println("\nSorted by name:");
        displayStudentList();

        SelectionSort.printStatistics();
        System.out.println("\n✓ Test Case 1 completed successfully!");
    }

    /**
     * Test Case 2: Sort by Roll Number (NEW)
     * IMPROVEMENT: Dedicated test case method
     */
    private static void runTestCase2() {
        System.out.println("\n" + "═".repeat(70));
        System.out.println("TEST CASE 2: SORT BY ROLL NUMBER");
        System.out.println("═".repeat(70));

        // Reinitialize for fresh test
        initializeStudents();

        System.out.println("Original order:");
        displayStudentList();

        System.out.println("\nSorting by roll number...");
        RollNoComparator rollNoComparator = new RollNoComparator();
        SelectionSort.sort(students, rollNoComparator);

        System.out.println("\nSorted by roll number:");
        displayStudentList();

        SelectionSort.printStatistics();
        System.out.println("\n✓ Test Case 2 completed successfully!");
    }

    /**
     * Test Case 3: Both sorts with visualization (NEW)
     * IMPROVEMENT: Comprehensive test with visualization
     */
    private static void runTestCase3() {
        System.out.println("\n" + "═".repeat(70));
        System.out.println("TEST CASE 3: BOTH SORTS WITH STEP-BY-STEP VISUALIZATION");
        System.out.println("═".repeat(70));

        // Reinitialize for fresh test
        initializeStudents();

        // Test 1: Sort by name with visualization
        System.out.println("\n--- Part A: Sort by Name with Visualization ---");
        NameComparator nameComparator = new NameComparator();
        SelectionSort.sortWithVisualization(students, nameComparator, true);
        SelectionSort.printStatistics();

        // Test 2: Sort by roll number with visualization
        System.out.println("\n--- Part B: Sort by Roll Number with Visualization ---");
        initializeStudents(); // Refresh data
        RollNoComparator rollNoComparator = new RollNoComparator();
        SelectionSort.sortWithVisualization(students, rollNoComparator, true);
        SelectionSort.printStatistics();

        System.out.println("\n✓ Test Case 3 completed successfully!");
    }

    /**
     * Helper method to display student list (NEW)
     * IMPROVEMENT: Reusable display method
     */
    private static void displayStudentList() {
        for (int i = 0; i < students.size(); i++) {
            System.out.printf("  %2d. %s\n", (i + 1), students.get(i).toString());
        }
    }

    /**
     * Prints exit message (NEW)
     * IMPROVEMENT: Professional exit message
     */
    private static void printExitMessage() {
        System.out.println("\n╔════════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                                ║");
        System.out.println("║        Thank you for using Student Management System!         ║");
        System.out.println("║                    Exiting program. Goodbye!                   ║");
        System.out.println("║                                                                ║");
        System.out.println("╚════════════════════════════════════════════════════════════════╝\n");
    }
}
