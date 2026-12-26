
import java.util.Scanner;

public class LargestSecondLargestDigit {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number < 0) {
            System.out.println("Invalid number!");
            sc.close();
            return;
        }

        // Create an array with maximum size 10
        int maxDigit = 10;
        int[] digits = new int[maxDigit];

        int index = 0;

        // Extract digits and store them in array
        while (number != 0 && index < maxDigit) {

            digits[index] = number % 10;
            number = number / 10;
            index++;
        }

        // Check whether at least two digits are available
        if (index < 2) {
            System.out.println("Enter a number with at least 2 digits.");
        } else {

            int largest = 0;
            int secondLargest = 0;

            // Find largest and second-largest digits
            for (int i = 0; i < index; i++) {

                if (digits[i] > largest) {
                    secondLargest = largest;
                    largest = digits[i];
                } else if (digits[i] > secondLargest &&
                           digits[i] < largest) {
                    secondLargest = digits[i];
                }
            }

            System.out.println("Largest digit: " + largest);
            System.out.println("Second largest digit: " + secondLargest);
        }

        sc.close();
    }
}
