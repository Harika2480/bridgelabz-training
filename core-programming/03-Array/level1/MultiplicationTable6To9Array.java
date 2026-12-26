
import java.util.Scanner;

public class MultiplicationTable6To9Array {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Create array to store multiplication results
        int[] multiplicationResult = new int[4];

        // Calculate and store results from 6 to 9
        for (int i = 0; i < multiplicationResult.length; i++) {
            multiplicationResult[i] = number * (i + 6);
        }

        // Display multiplication table
        System.out.println("Multiplication Table from 6 to 9:");

        for (int i = 0; i < multiplicationResult.length; i++) {
            System.out.println(number + " * " + (i + 6) +
                               " = " + multiplicationResult[i]);
        }

        // Close Scanner
        input.close();
    }
}
