import java.util.Scanner;

public class MarksCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("📚 Welcome to the Marks & Grade Calculator 📚\n");

        // Step 1: Ask for number of subjects
        System.out.print("How many subjects do you have? ");
        int numSubjects = sc.nextInt();

        double totalMarks = 0;

        // Step 2: Get marks for each subject
        for (int i = 1; i <= numSubjects; i++) {
            System.out.print("Enter marks for Subject " + i + " (out of 100): ");
            double mark = sc.nextDouble();
            totalMarks += mark;
        }

        // Step 3: Calculate average percentage
        double averagePercentage = totalMarks / numSubjects;

        // Step 4: Determine grade
        String grade;
        if (averagePercentage >= 90) {
            grade = "A+ (Excellent!)";
        } else if (averagePercentage >= 80) {
            grade = "A (Very Good)";
        } else if (averagePercentage >= 70) {
            grade = "B (Good)";
        } else if (averagePercentage >= 60) {
            grade = "C (Average)";
        } else if (averagePercentage >= 50) {
            grade = "D (Pass)";
        } else {
            grade = "F (Fail)";
        }

        // Step 5: Display final results
        System.out.println("\n🎯 Final Results 🎯");
        System.out.println("--------------------");
        System.out.println("Total Marks: " + totalMarks + " / " + (numSubjects * 100));
        System.out.printf("Average Percentage: %.2f%%\n", averagePercentage);
        System.out.println("Grade: " + grade);

        sc.close();
    }
}
