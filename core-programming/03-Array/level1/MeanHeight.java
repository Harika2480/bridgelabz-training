
import java.util.Scanner;

public class MeanHeight {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Create array to store heights of 11 players
        double[] heights = new double[11];

        // Initialize sum
        double sum = 0.0;

        // Get heights from user
        System.out.println("Enter heights of 11 football players:");

        for (int i = 0; i < heights.length; i++) {
            System.out.print("Player " + (i + 1) + ": ");
            heights[i] = input.nextDouble();

            // Add height to sum
            sum += heights[i];
        }

        // Calculate mean height
        double mean = sum / heights.length;

        // Display results
        System.out.println("\nTotal Height = " + sum);
        System.out.println("Mean Height = " + mean);

        // Close Scanner
        input.close();
    }
}
