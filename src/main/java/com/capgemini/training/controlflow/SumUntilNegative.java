
package com.capgemini.training.controlflow;

import java.util.Scanner;

// Calculate sum until zero or a negative number is entered
public class SumUntilNegative {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double sum = 0;

        while (true) {
            System.out.print("Enter a number: ");
            double number = input.nextDouble();

            // Stop when zero or a negative number is entered
            if (number <= 0) {
                break;
            }

            sum = sum + number;
        }

        System.out.println("The sum is: " + sum);

        input.close();
    }
}
