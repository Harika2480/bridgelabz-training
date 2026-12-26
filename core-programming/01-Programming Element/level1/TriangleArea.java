package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class TriangleArea {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter base in inches: ");
        double base = input.nextDouble();

        System.out.print("Enter height in inches: ");
        double height = input.nextDouble();

        double areaInSquareInches = 0.5 * base * height;
        double areaInSquareCm = areaInSquareInches * 2.54 * 2.54;

        System.out.println("Area in square inches: " + areaInSquareInches);
        System.out.println("Area in square centimeters: " + areaInSquareCm);

        input.close();
    }
}