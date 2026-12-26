package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class PurchasePrice {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the unit price of the item: ");
        double unitPrice = input.nextDouble();

        System.out.print("Enter the quantity: ");
        int quantity = input.nextInt();

        double totalPrice = unitPrice * quantity;

        System.out.println("Total purchase price is INR " + totalPrice);

        input.close();
    }
}