
import java.util.Scanner;

public class YoungestTallestFriends {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] names = {"Amar", "Akbar", "Anthony"};
        int[] ages = new int[3];
        double[] heights = new double[3];

        // Get age and height of three friends
        for (int i = 0; i < names.length; i++) {

            System.out.println("\nEnter details of " + names[i]);

            System.out.print("Enter age: ");
            int age = sc.nextInt();

            System.out.print("Enter height in feet: ");
            double height = sc.nextDouble();

            // Validate input
            if (age <= 0 || height <= 0) {
                System.out.println("Invalid input! Enter details again.");
                i--;
                continue;
            }

            ages[i] = age;
            heights[i] = height;
        }

        // Assume first friend is youngest and tallest
        int youngestIndex = 0;
        int tallestIndex = 0;

        // Find youngest and tallest
        for (int i = 1; i < names.length; i++) {

            if (ages[i] < ages[youngestIndex]) {
                youngestIndex = i;
            }

            if (heights[i] > heights[tallestIndex]) {
                tallestIndex = i;
            }
        }

        // Display results
        System.out.println("\nYoungest Friend: " +
                           names[youngestIndex]);

        System.out.println("Age: " + ages[youngestIndex]);

        System.out.println("\nTallest Friend: " +
                           names[tallestIndex]);

        System.out.println("Height: " + heights[tallestIndex] + " feet");

        sc.close();
    }
}
