package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class MaximumHandshakes {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int students = input.nextInt();

        int handshakes = (students * (students - 1)) / 2;

        System.out.println("The maximum number of handshakes is " + handshakes);

        input.close();
    }
}