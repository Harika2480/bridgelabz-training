package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class KilometersToMilesInput {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter distance in kilometers: ");
        double kilometers = input.nextDouble();

        double miles = kilometers / 1.6;

        System.out.println(kilometers + " kilometers is equal to " + miles + " miles.");

        input.close();
    }
}