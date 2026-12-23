
package com.capgemini.training.controlflow;

import java.util.Scanner;

public class PowerOfNumberWhile {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int number = sc.nextInt();

        System.out.print("Enter the power: ");
        int power = sc.nextInt();

        if (number <= 0 || power < 0) {
            System.out.println("Enter a positive number and non-negative power.");
        } else {
            int result = 1;
            int counter = 0;

            while (counter < power) {
                result = result * number;
                counter++;
            }

            System.out.println(number + " raised to the power " +
                    power + " = " + result);
        }

        sc.close();
    }
}
