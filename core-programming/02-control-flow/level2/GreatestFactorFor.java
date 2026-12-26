
package com.capgemini.training.controlflow;

import java.util.Scanner;

public class GreatestFactorFor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Get the number from the user
        System.out.print("Enter a positive integer: ");
        int number = sc.nextInt();

        // Check whether the number is positive
        if (number <= 0) {
            System.out.println("Please enter a positive integer.");
        } else {
            int greatestFactor = 1;

            // Search for the greatest factor
            for (int i = number - 1; i >= 1; i--) {
                if (number % i == 0) {
                    greatestFactor = i;
                    break;
                }
            }

            // Display the greatest factor
            System.out.println("Greatest factor of " + number +
                    " excluding itself is: " + greatestFactor);
        }

        sc.close();
    }
}
