
import java.util.Scanner;

public class DynamicLargestSecondLargest {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (number < 0) {
            System.out.println("Invalid number!");
            sc.close();
            return;
        }

        // Create an initial array of size 10
        int maxDigit = 10;
        int[] digits = new int[maxDigit];

        int index = 0;

        // Extract and store all digits
        while (number != 0) {

            // Increase array size when it becomes full
            if (index == maxDigit) {

                maxDigit = maxDigit + 10;

                int[] temp = new int[maxDigit];

                // Copy old elements into the new array
                for (int i = 0; i < digits.length; i++) {
                    temp[i] = digits[i];
                }

                digits = temp;
            }

            digits[index] = number % 10;
            number = number / 10;
            index++;
        }

        if (index < 2) {
            System.out.println("Enter a number with at least 2 digits.");
        } else {

            int largest = 0;
            int secondLargest = 0;

            // Find largest and second-largest distinct digits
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
