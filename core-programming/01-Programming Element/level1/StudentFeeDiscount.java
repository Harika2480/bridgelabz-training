package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class StudentFeeDiscount {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter student fee: ");
        double fee = input.nextDouble();

        System.out.print("Enter discount percentage: ");
        double discountPercent = input.nextDouble();

        double discount = (fee * discountPercent) / 100;
        double finalFee = fee - discount;

        System.out.println("Discount amount is INR " + discount);
        System.out.println("Final fee after discount is INR " + finalFee);

        input.close();
    }
}