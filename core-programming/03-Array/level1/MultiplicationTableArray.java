
import java.util.Scanner;

public class MultiplicationTableArray {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Create an array to store multiplication results
        int[] multiplicationResult = new int[10];

        // Calculate and store multiplication results
        for (int i = 0; i < multiplicationResult.length; i++) {
            multiplicationResult[i] = number * (i + 1);
        }

        // Display multiplication table
        System.out.println("Multiplication Table:");

        for (int i = 0; i < multiplicationResult.length; i++) {
            System.out.println(number + " * " + (i + 1) +
                               " = " + multiplicationResult[i]);
        }

        // Close Scanner
        input.close();
    }
}
