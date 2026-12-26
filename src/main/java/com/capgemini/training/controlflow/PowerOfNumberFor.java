
package com.capgemini.training.controlflow;

import java.util.Scanner;

public class PowerOfNumberFor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Get number and power from the user
        System.out.print("Enter the number: ");
        int number = sc.nextInt();

        System.out.print("Enter the power: ");
        int power = sc.nextInt();

        // Validate the inputs
        if (number <= 0 || power < 0) {
            System.out.println("Enter a positive number and non-negative power.");
        } else {
            int result = 1;

            // Calculate power using for loop
            for (int i = 1; i <= power; i++) {
                result = result * number;
            }

            // Display the result
            System.out.println(number + " raised to the power " +
                    power + " = " + result);
        }

        sc.close();
    }
}
