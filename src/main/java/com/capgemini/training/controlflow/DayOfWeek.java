
package com.capgemini.training.controlflow;

public class DayOfWeek {
    public static void main(String[] args) {

        // Check command-line arguments
        if (args.length != 3) {
            System.out.println("Usage: java DayOfWeek <month> <day> <year>");
            return;
        }

        // Get month, day and year
        int m = Integer.parseInt(args[0]);
        int d = Integer.parseInt(args[1]);
        int y = Integer.parseInt(args[2]);

        // Validate input
        if (m < 1 || m > 12 || d < 1 || y < 1) {
            System.out.println("Invalid date.");
            return;
        }

        // Calculate year value
        int y0 = y - (14 - m) / 12;

        // Calculate x value
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;

        // Calculate month value
        int m0 = m + 12 * ((14 - m) / 12) - 2;

        // Calculate day of the week
        int d0 = (d + x + (31 * m0) / 12) % 7;

        // Display result
        System.out.println("Day of the week: " + d0);

        // Display day name
        String[] days = {
            "Sunday", "Monday", "Tuesday",
            "Wednesday", "Thursday", "Friday", "Saturday"
        };

        System.out.println("Day: " + days[d0]);
    }
}
