
import java.util.Scanner;

public class ArraySum {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Create an array to store 10 numbers
        double[] numbers = new double[10];

        // Initialize variables
        int index = 0;
        double total = 0.0;

        // Get numbers from user
        while (true) {

            System.out.print("Enter a positive number: ");
            double number = input.nextDouble();

            // Stop if number is zero or negative
            if (number <= 0) {
                break;
            }

            // Stop if array is full
            if (index == numbers.length) {
                break;
            }

            // Store number in array
            numbers[index] = number;
            index++;
        }

        // Display numbers and calculate sum
        System.out.println("\nEntered Numbers:");

        for (int i = 0; i < index; i++) {
            System.out.println(numbers[i]);
            total += numbers[i];
        }

        // Display total
        System.out.println("Total Sum = " + total);

        // Close Scanner
        input.close();
    }
}
