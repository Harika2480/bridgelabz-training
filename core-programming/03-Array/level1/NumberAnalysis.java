
import java.util.Scanner;

public class NumberAnalysis {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Create an array to store 5 numbers
        int[] numbers = new int[5];

        // Get 5 numbers from the user
        System.out.println("Enter 5 numbers:");

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = input.nextInt();
        }

        // Check positive, negative, zero, even or odd
        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] > 0) {

                if (numbers[i] % 2 == 0) {
                    System.out.println(numbers[i] + " is Positive and Even");
                } else {
                    System.out.println(numbers[i] + " is Positive and Odd");
                }

            } else if (numbers[i] < 0) {
                System.out.println(numbers[i] + " is Negative");

            } else {
                System.out.println(numbers[i] + " is Zero");
            }
        }

        // Compare first and last elements
        if (numbers[0] == numbers[4]) {
            System.out.println("First and last elements are Equal");

        } else if (numbers[0] > numbers[4]) {
            System.out.println("First element is Greater");

        } else {
            System.out.println("Last element is Greater");
        }

        // Close Scanner
        input.close();
    }
}
