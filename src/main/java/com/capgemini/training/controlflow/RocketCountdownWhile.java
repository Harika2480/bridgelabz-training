
package com.capgemini.training.controlflow;

import java.util.Scanner;

// Perform a rocket countdown using while loop
public class RocketCountdownWhile {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get countdown starting number
        System.out.print("Enter countdown number: ");
        int counter = input.nextInt();

        // Print countdown using while loop
        while (counter >= 1) {
            System.out.println(counter);
            counter--;
        }

        // Display launch message
        System.out.println("Rocket Launched!");

        input.close();
    }
}
