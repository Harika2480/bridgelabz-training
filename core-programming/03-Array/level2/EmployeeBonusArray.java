
import java.util.Scanner;

public class EmployeeBonusArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] salary = new double[10];
        double[] years = new double[10];
        double[] bonus = new double[10];
        double[] newSalary = new double[10];

        double totalBonus = 0;
        double totalOldSalary = 0;
        double totalNewSalary = 0;

        // Get employee details
        for (int i = 0; i < salary.length; i++) {

            System.out.println("\nEmployee " + (i + 1));

            System.out.print("Enter salary: ");
            double s = sc.nextDouble();

            System.out.print("Enter years of service: ");
            double y = sc.nextDouble();

            // Validate input
            if (s <= 0 || y < 0) {
                System.out.println("Invalid input! Enter details again.");
                i--;
                continue;
            }

            salary[i] = s;
            years[i] = y;
        }

        // Calculate bonus and new salary
        for (int i = 0; i < salary.length; i++) {

            if (years[i] > 5) {
                bonus[i] = salary[i] * 0.05;
            } else {
                bonus[i] = salary[i] * 0.02;
            }

            newSalary[i] = salary[i] + bonus[i];

            totalBonus += bonus[i];
            totalOldSalary += salary[i];
            totalNewSalary += newSalary[i];
        }

        // Display employee details
        System.out.println("\nEmployee Salary Details");

        for (int i = 0; i < salary.length; i++) {
            System.out.println("\nEmployee " + (i + 1));
            System.out.println("Old Salary: " + salary[i]);
            System.out.println("Years of Service: " + years[i]);
            System.out.println("Bonus: " + bonus[i]);
            System.out.println("New Salary: " + newSalary[i]);
        }

        // Display totals
        System.out.println("\nTotal Bonus: " + totalBonus);
        System.out.println("Total Old Salary: " + totalOldSalary);
        System.out.println("Total New Salary: " + totalNewSalary);

        sc.close();
    }
}
