
package com.capgemini.training.controlflow;

import java.util.Scanner;

// Perform a rocket countdown using for loop
public class RocketCountdownFor {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get countdown starting number
        System.out.print("Enter countdown number: ");
        int counter = input.nextInt();

        // Print countdown using for loop
        for (int i = counter; i >= 1; i--) {
            System.out.println(i);
        }

        // Display launch message
        System.out.println("Rocket Launched!");

        input.close();
    }
}
