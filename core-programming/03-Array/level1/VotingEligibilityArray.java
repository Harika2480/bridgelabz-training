
import java.util.Scanner;

public class VotingEligibilityArray {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Create an array to store ages of 10 students
        int[] ages = new int[10];

        // Get ages from the user
        System.out.println("Enter the ages of 10 students:");

        for (int i = 0; i < ages.length; i++) {
            System.out.print("Student " + (i + 1) + ": ");
            ages[i] = input.nextInt();
        }

        // Check voting eligibility
        System.out.println("\nVoting Eligibility:");

        for (int i = 0; i < ages.length; i++) {

            if (ages[i] < 0) {
                System.out.println("Student " + (i + 1) + 
                                   ": Invalid age.");
            }
            else if (ages[i] >= 18) {
                System.out.println("The student with age " +
                                   ages[i] + " can vote.");
            }
            else {
                System.out.println("The student with age " +
                                   ages[i] + " cannot vote.");
            }
        }

        // Close Scanner
        input.close();
    }
}
