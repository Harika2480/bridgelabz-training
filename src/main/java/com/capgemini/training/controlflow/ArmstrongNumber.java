
package com.capgemini.training.controlflow;

import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Store original number and initialize sum
        int originalNumber = number;
        int sum = 0;

        // Check each digit using while loop
        while (number != 0) {

            // Extract last digit
            int digit = number % 10;

            // Find cube and add to sum
            sum = sum + (digit * digit * digit);

            // Remove last digit
            number = number / 10;
        }

        // Check Armstrong number
        if (originalNumber == sum && originalNumber >= 0) {
            System.out.println(originalNumber + " is an Armstrong Number.");
        } else {
            System.out.println(originalNumber + " is not an Armstrong Number.");
        }

        // Close Scanner
        input.close();
    }
}
