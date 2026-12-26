
package com.capgemini.training.controlflow;

import java.util.Scanner;

public class LeapYearSingleIf {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get year from user
        System.out.print("Enter a year: ");
        int year = input.nextInt();

        // Check valid year and leap year conditions
        if (year >= 1582 &&
            (year % 400 == 0 ||
            (year % 4 == 0 && year % 100 != 0))) {

            System.out.println(year + " is a Leap Year.");

        } else {
            System.out.println(year + " is not a Leap Year.");
        }

        // Close Scanner
        input.close();
    }
}
