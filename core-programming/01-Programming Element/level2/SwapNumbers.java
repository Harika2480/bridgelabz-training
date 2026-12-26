
package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class SwapNumbers {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int first = sc.nextInt();

        System.out.print("Enter second number: ");
        int second = sc.nextInt();

        System.out.println("Before swapping:");
        System.out.println("First number: " + first);
        System.out.println("Second number: " + second);

        int temp = first;
        first = second;
        second = temp;

        System.out.println("After swapping:");
        System.out.println("First number: " + first);
        System.out.println("Second number: " + second);

        sc.close();
    }
}
