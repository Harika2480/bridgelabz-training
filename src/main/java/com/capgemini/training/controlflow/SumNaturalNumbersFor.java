
package com.capgemini.training.controlflow;

import java.util.Scanner;

// Calculate sum using for loop and formula
public class SumNaturalNumbersFor {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        if (number > 0) {

            // Calculate sum using for loop
            int sum = 0;

            for (int i = 1; i <= number; i++) {
                sum = sum + i;
            }

            // Calculate sum using formula
            int formulaSum = number * (number + 1) / 2;

            // Display both results
            System.out.println("Sum using for loop: " + sum);
            System.out.println("Sum using formula: " + formulaSum);

            // Compare both results
            if (sum == formulaSum) {
                System.out.println("Both results are correct.");
            } else {
                System.out.println("Both results are not equal.");
            }

        } else {
            System.out.println("Please enter a natural number.");
        }

        input.close();
    }
}
