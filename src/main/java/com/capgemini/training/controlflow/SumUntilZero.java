
package com.capgemini.training.controlflow;

import java.util.Scanner;

// Calculate sum until the user enters zero
public class SumUntilZero {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Initialize total and get first number
        double total = 0.0;

        System.out.print("Enter a number (0 to stop): ");
        double number = input.nextDouble();

        // Continue adding numbers until zero is entered
        while (number != 0) {
            total = total + number;

            System.out.print("Enter a number (0 to stop): ");
            number = input.nextDouble();
        }

        // Display the final sum
        System.out.println("The sum of numbers is: " + total);

        input.close();
    }
}
