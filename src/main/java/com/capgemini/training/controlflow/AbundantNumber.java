
package com.capgemini.training.controlflow;

import java.util.Scanner;

public class AbundantNumber {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        // Initialize sum
        int sum = 0;

        // Check whether number is positive
        if (number <= 0) {
            System.out.println("Please enter a positive number.");
        } else {

            // Find divisors using for loop
            for (int i = 1; i < number; i++) {
                if (number % i == 0) {
                    sum = sum + i;
                }
            }

            // Check abundant number
            if (sum > number) {
                System.out.println(number + " is an Abundant Number.");
            } else {
                System.out.println(number + " is not an Abundant Number.");
            }
        }

        // Close Scanner
        input.close();
    }
}
