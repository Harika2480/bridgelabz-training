
package com.capgemini.training.controlflow;

import java.util.Scanner;

// Calculate sum using while loop and formula
public class SumNaturalNumbersWhile {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        if (number > 0) {

            // Calculate sum using while loop
            int sum = 0;
            int i = 1;

            while (i <= number) {
                sum = sum + i;
                i++;
            }

            // Calculate sum using formula
            int formulaSum = number * (number + 1) / 2;

            // Display both results
            System.out.println("Sum using while loop: " + sum);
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
