
package com.capgemini.training.controlflow;

import java.util.Scanner;

public class FactorsBelow100For {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Get the number from the user
        System.out.print("Enter a positive integer less than 100: ");
        int number = sc.nextInt();

        // Validate the input
        if (number <= 0 || number >= 100) {
            System.out.println("Please enter a number between 1 and 99.");
        } else {
            System.out.println("Factors of " + number + " are:");

            // Check factors from 100 down to 1
            for (int i = 100; i >= 1; i--) {
                if (number % i == 0) {
                    System.out.println(i);
                }
            }
        }

        sc.close();
    }
}
