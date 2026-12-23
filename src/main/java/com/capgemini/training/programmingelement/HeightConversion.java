package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class HeightConversion {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter height in centimeters: ");
        double heightCm = input.nextDouble();

        double totalInches = heightCm / 2.54;

        int feet = (int) (totalInches / 12);
        double inches = totalInches % 12;

        System.out.println("Height in feet and inches: " +
                feet + " feet and " + inches + " inches");

        input.close();
    }
}