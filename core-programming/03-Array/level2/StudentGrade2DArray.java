
import java.util.Scanner;

public class StudentGrade2DArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int number = sc.nextInt();

        if (number <= 0) {
            System.out.println("Invalid number of students!");
            sc.close();
            return;
        }

        // Store marks of three subjects
        int[][] marks = new int[number][3];

        double[] percentage = new double[number];
        char[] grade = new char[number];

        // Get student marks
        for (int i = 0; i < number; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter Physics marks: ");
            int p = sc.nextInt();

            System.out.print("Enter Chemistry marks: ");
            int c = sc.nextInt();

            System.out.print("Enter Maths marks: ");
            int m = sc.nextInt();

            // Validate marks
            if (p < 0 || p > 100 ||
                c < 0 || c > 100 ||
                m < 0 || m > 100) {

                System.out.println("Invalid marks! Enter again.");
                i--;
                continue;
            }

            marks[i][0] = p;
            marks[i][1] = c;
            marks[i][2] = m;
        }

        // Calculate percentage and grade
        for (int i = 0; i < number; i++) {

            int total = 0;

            for (int j = 0; j < 3; j++) {
                total += marks[i][j];
            }

            percentage[i] = total / 3.0;

            if (percentage[i] >= 80) {
                grade[i] = 'A';
            } else if (percentage[i] >= 70) {
                grade[i] = 'B';
            } else if (percentage[i] >= 60) {
                grade[i] = 'C';
            } else if (percentage[i] >= 50) {
                grade[i] = 'D';
            } else if (percentage[i] >= 40) {
                grade[i] = 'E';
            } else {
                grade[i] = 'R';
            }
        }

        // Display results
        System.out.println("\nStudent Results");

        for (int i = 0; i < number; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.println("Physics: " + marks[i][0]);
            System.out.println("Chemistry: " + marks[i][1]);
            System.out.println("Maths: " + marks[i][2]);

            System.out.printf("Percentage: %.2f%%%n",
                              percentage[i]);

            System.out.println("Grade: " + grade[i]);
        }

        sc.close();
    }
}
