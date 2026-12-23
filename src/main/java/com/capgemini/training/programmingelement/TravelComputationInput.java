
package com.capgemini.training.programmingelement;

import java.util.Scanner;

public class TravelComputationInput {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter traveller name: ");
        String name = sc.nextLine();

        System.out.print("Enter starting city: ");
        String fromCity = sc.nextLine();

        System.out.print("Enter intermediate city: ");
        String viaCity = sc.nextLine();

        System.out.print("Enter destination city: ");
        String toCity = sc.nextLine();

        System.out.print("Enter distance from starting city to intermediate city (miles): ");
        double distanceFromToVia = sc.nextDouble();

        System.out.print("Enter distance from intermediate city to destination (miles): ");
        double distanceViaToFinalCity = sc.nextDouble();

        System.out.print("Enter travel time for first journey (hours): ");
        int hours1 = sc.nextInt();

        System.out.print("Enter travel time for first journey (minutes): ");
        int minutes1 = sc.nextInt();

        System.out.print("Enter travel time for second journey (hours): ");
        int hours2 = sc.nextInt();

        System.out.print("Enter travel time for second journey (minutes): ");
        int minutes2 = sc.nextInt();

        int timeFromToVia = hours1 * 60 + minutes1;
        int timeViaToFinalCity = hours2 * 60 + minutes2;

        double totalDistance = distanceFromToVia + distanceViaToFinalCity;
        int totalTime = timeFromToVia + timeViaToFinalCity;

        System.out.println("The total distance travelled by " + name
                + " from " + fromCity + " to " + toCity
                + " via " + viaCity + " is " + totalDistance + " miles.");

        System.out.println("The total time taken is " + totalTime + " minutes.");

        sc.close();
    }
}
