
package com.capgemini.training.controlflow;

import java.util.Scanner;

// Check which of the three numbers is the largest
public class LargestOfThree {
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

        // Check which number is the largest
        boolean firstLargest =
                number1 > number2 && number1 > number3;

        boolean secondLargest =
                number2 > number1 && number2 > number3;

        boolean thirdLargest =
                number3 > number1 && number3 > number2;

        // Display results
        System.out.println("Is the first number the largest? "
                + firstLargest);

        System.out.println("Is the second number the largest? "
                + secondLargest);

        System.out.println("Is the third number the largest? "
                + thirdLargest);

        input.close();
    }
}
