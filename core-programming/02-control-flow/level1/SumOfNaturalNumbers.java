
package com.capgemini.training.controlflow;

import java.util.Scanner;

// Find the sum of N natural numbers
public class SumOfNaturalNumbers {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check whether the number is natural
        if (number > 0) {

            // Calculate sum using formula
            int sum = number * (number + 1) / 2;

            // Display result
            System.out.println("The sum of " + number
                    + " natural numbers is " + sum);

        } else {
            // Display message for invalid number
            System.out.println("The number " + number
                    + " is not a natural number");
        }

        input.close();
    }
}
