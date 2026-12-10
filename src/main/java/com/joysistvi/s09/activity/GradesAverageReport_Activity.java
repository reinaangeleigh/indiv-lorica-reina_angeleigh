package com.joysistvi.s09.activity;
import java.util.Scanner;
public class GradesAverageReport_Activity {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // 1. Ask for number of students and subjects
            System.out.print("Enter number of students: ");
            int numStudents = scanner.nextInt();

            System.out.print("Enter number of subjects: ");
            int numSubjects = scanner.nextInt();
            scanner.nextLine(); // Consume leftover newline

            // Declare arrays dynamically based on user input
            String[] subjects = new String[numSubjects];
            String[] students = new String[numStudents];
            double[][] grades = new double[numStudents][numSubjects];
            double[] averages = new double[numStudents];

            // 2. Ask for and store subject names
            System.out.println("\nEnter subject names:");
            for (int j = 0; j < numSubjects; j++) {
                System.out.print("Subject " + (j + 1) + ": ");
                subjects[j] = scanner.nextLine();
            }

            // 3. Ask for each student's name and grades per subject
            for (int i = 0; i < numStudents; i++) {
                System.out.print("\nName of Student " + (i + 1) + ": ");
                students[i] = scanner.nextLine();

                System.out.println("Enter grades for each subject:");
                double rowSum = 0;
                for (int j = 0; j < numSubjects; j++) {
                    System.out.print(subjects[j] + ": ");
                    grades[i][j] = scanner.nextDouble();
                    rowSum += grades[i][j];
                }
                scanner.nextLine(); // Consume leftover newline before next student name

                // 4. Calculate each student's average using only their row
                averages[i] = rowSum / numSubjects;
            }

            // 5. Build and display the Grades Report table with borders (Stretch Goal)
            String border = "+---------------+";
            for (int j = 0; j < numSubjects; j++) {
                border += "---------------+";
            }
            border += "-----------+";

            System.out.println("\nGrades Report");
            System.out.println(border);

            // Table Header
            System.out.printf("| %-13s |", "Student");
            for (int j = 0; j < numSubjects; j++) {
                System.out.printf(" %-13s |", subjects[j]);
            }
            System.out.printf(" %-9s |%n", "Average");
            System.out.println(border);

            // Table Rows
            for (int i = 0; i < numStudents; i++) {
                System.out.printf("| %-13s |", students[i]);
                for (int j = 0; j < numSubjects; j++) {
                    // Format whole numbers cleanly while keeping decimals if entered
                    if (grades[i][j] == (long) grades[i][j]) {
                        System.out.printf(" %-13d |", (long) grades[i][j]);
                    } else {
                        System.out.printf(" %-13.2f |", grades[i][j]);
                    }
                }
                System.out.printf(" %-9.2f |%n", averages[i]);
            }
            System.out.println(border);

            scanner.close();
        }


}
