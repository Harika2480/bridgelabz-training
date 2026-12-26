
package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class TotalIncome {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter employee salary: ");
        double salary = sc.nextDouble();

        System.out.print("Enter bonus: ");
        double bonus = sc.nextDouble();

        double totalIncome = salary + bonus;

        System.out.println("Total income is: " + totalIncome);

        sc.close();
    }
}
