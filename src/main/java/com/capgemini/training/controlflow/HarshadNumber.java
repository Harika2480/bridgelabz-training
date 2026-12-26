
package com.capgemini.training.controlflow;

import java.util.Scanner;

public class HarshadNumber {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Initialize sum and store original number
        int sum = 0;
        int originalNumber = number;

        // Calculate sum of digits
        while (number > 0) {
            int digit = number % 10;
            sum = sum + digit;
            number = number / 10;
        }

        // Check Harshad Number
        if (originalNumber > 0 && originalNumber % sum == 0) {
            System.out.println(originalNumber + " is a Harshad Number.");
        } else {
            System.out.println(originalNumber + " is not a Harshad Number.");
        }

        // Close Scanner
        input.close();
    }
}
