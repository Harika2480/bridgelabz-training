
package com.capgemini.training.controlflow;

import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        // Initialize count
        int count = 0;

        // Store absolute value to handle negative numbers
        number = Math.abs(number);

        // Count digits using while loop
        if (number == 0) {
            count = 1;
        } else {
            while (number != 0) {
                number = number / 10;
                count++;
            }
        }

        // Display digit count
        System.out.println("Number of digits: " + count);

        // Close Scanner
        input.close();
    }
}
