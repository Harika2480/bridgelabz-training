
package com.capgemini.training.controlflow;

import java.util.Scanner;

public class FactorsOfNumberFor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Get the number from the user
        System.out.print("Enter a positive integer: ");
        int number = sc.nextInt();

        // Check whether the number is positive
        if (number <= 0) {
            System.out.println("Please enter a positive integer.");
        } else {
            // Find and print the factors
            System.out.println("Factors of " + number + " are:");

            for (int i = 1; i < number; i++) {
                if (number % i == 0) {
                    System.out.println(i);
                }
            }
        }

        sc.close();
    }
}
