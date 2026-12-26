
package com.capgemini.training.controlflow;

import java.util.Scanner;

public class GreatestFactorWhile {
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
            int counter = number - 1;

            // Find the greatest factor
            while (counter >= 1) {
                if (number % counter == 0) {
                    greatestFactor = counter;
                    break;
                }
                counter--;
            }

            // Display the greatest factor
            System.out.println("Greatest factor of " + number +
                    " excluding itself is: " + greatestFactor);
        }

        sc.close();
    }
}
