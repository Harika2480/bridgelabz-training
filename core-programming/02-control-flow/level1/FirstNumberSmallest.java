
package com.capgemini.training.controlflow;

import java.util.Scanner;

// Check whether the first number is the smallest
public class FirstNumberSmallest {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get three numbers from user
        System.out.print("Enter first number: ");
        int number1 = input.nextInt();

        System.out.print("Enter second number: ");
        int number2 = input.nextInt();

        System.out.print("Enter third number: ");
        int number3 = input.nextInt();

        // Check whether the first number is the smallest
        boolean isSmallest =
                number1 < number2 && number1 < number3;

        // Display result
        System.out.println("Is the first number the smallest? "
                + isSmallest);

        input.close();
    }
}
