import java.util.InputMismatchException;
import java.util.Scanner;

public class StudentGradeCalculator {

    private static final int NUM_SUBJECTS = 5;
    private static final int MAX_MARKS_PER_SUBJECT = 100;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Student Grade Calculator ---");
        int totalMarks = 0;

        for (int i = 1; i <= NUM_SUBJECTS; i++) {
            totalMarks += getSubjectMarks(scanner, i);
        }

        double averagePercentage = (double) totalMarks / NUM_SUBJECTS;
        char grade = calculateGrade(averagePercentage);

        displayResults(totalMarks, averagePercentage, grade);

        scanner.close();
    }

    /**
     * Prompts the user to enter marks for a subject and validates the input.
     * @param scanner The Scanner object for input.
     * @param subjectNumber The number of the current subject (e.g., 1 for 1st subject).
     * @return Validated marks for the subject.
     */
    private static int getSubjectMarks(Scanner scanner, int subjectNumber) {
        while (true) {
            System.out.print("Enter marks for subject " + subjectNumber + " (out of " + MAX_MARKS_PER_SUBJECT + "): ");
            try {
                int marks = scanner.nextInt();
                if (marks >= 0 && marks <= MAX_MARKS_PER_SUBJECT) {
                    return marks;
                } else {
                    System.out.println("Invalid marks. Please enter a value between 0 and " + MAX_MARKS_PER_SUBJECT + ".");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a whole number for marks.");
                scanner.next(); // Consume the invalid input
            }
        }
    }

    /**
     * Calculates the grade based on the average percentage.
     * @param averagePercentage The calculated average percentage.
     * @return The corresponding grade character.
     */
    private static char calculateGrade(double averagePercentage) {
        if (averagePercentage >= 90) {
            return 'A';
        } else if (averagePercentage >= 80) {
            return 'B';
        } else if (averagePercentage >= 70) {
            return 'C';
        } else if (averagePercentage >= 60) {
            return 'D';
        } else {
            return 'F';
        }
    }

    /**
     * Displays the total marks, average percentage, and grade.
     * @param totalMarks The sum of marks from all subjects.
     * @param averagePercentage The average percentage.
     * @param grade The calculated grade.
     */
    private static void displayResults(int totalMarks, double averagePercentage, char grade) {
        System.out.println("\n--- Results ---");
        System.out.println("Total Marks: " + totalMarks);
        System.out.printf("Average Percentage: %.2f%%\n", averagePercentage); // Format to 2 decimal places
        System.out.println("Grade: " + grade);
        System.out.println("-----------------");
    }
}