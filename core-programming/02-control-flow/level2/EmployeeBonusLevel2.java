
package com.capgemini.training.controlflow;

import java.util.Scanner;

public class EmployeeBonusLevel2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter employee salary: ");
        double salary = sc.nextDouble();

        System.out.print("Enter years of service: ");
        int years = sc.nextInt();

        double bonus = 0;

        if (years > 5) {
            bonus = salary * 0.05;
        }

        System.out.println("Employee bonus is: " + bonus);

        sc.close();
    }
}
