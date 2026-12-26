
package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class TriangularPark {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first side in meters: ");
        double side1 = sc.nextDouble();

        System.out.print("Enter second side in meters: ");
        double side2 = sc.nextDouble();

        System.out.print("Enter third side in meters: ");
        double side3 = sc.nextDouble();

        double perimeter = side1 + side2 + side3;

        double distance = 5000;

        double rounds = Math.ceil(distance / perimeter);

        System.out.println("The total number of rounds the athlete will run is "
                + rounds + " to complete 5 km.");

        sc.close();
    }
}
