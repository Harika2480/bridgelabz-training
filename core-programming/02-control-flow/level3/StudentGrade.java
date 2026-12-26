
package com.capgemini.training.controlflow;

import java.util.Scanner;

public class StudentGrade {
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get marks for three subjects
        System.out.print("Enter Physics marks: ");
        double physics = input.nextDouble();

        System.out.print("Enter Chemistry marks: ");
        double chemistry = input.nextDouble();

        System.out.print("Enter Mathematics marks: ");
        double maths = input.nextDouble();

        // Calculate average percentage
        double average = (physics + chemistry + maths) / 3;

        // Display average
        System.out.println("Average Mark: " + average + "%");

        // Calculate grade and remarks
        if (average >= 80) {
            System.out.println("Grade: A");
            System.out.println("Remarks: Level 4");
        } else if (average >= 70) {
            System.out.println("Grade: B");
            System.out.println("Remarks: Level 3");
        } else if (average >= 60) {
            System.out.println("Grade: C");
            System.out.println("Remarks: Level 2");
        } else if (average >= 50) {
            System.out.println("Grade: D");
            System.out.println("Remarks: Level 1");
        } else if (average >= 40) {
            System.out.println("Grade: E");
            System.out.println("Remarks: Level 1-");
        } else {
            System.out.println("Grade: R");
            System.out.println("Remarks: Remedial standards");
        }

        // Close Scanner
        input.close();
    }
}
