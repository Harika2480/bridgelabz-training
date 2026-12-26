
import java.util.Scanner;

public class FactorsUsingArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int number = sc.nextInt();

        if (number <= 0) {
            System.out.println("Please enter a positive number.");
        } else {

            int[] factors = new int[10];
            int count = 0;

            for (int i = 1; i <= number; i++) {

                if (number % i == 0) {

                    if (count == factors.length) {
                        int[] temp = new int[factors.length * 2];

                        for (int j = 0; j < factors.length; j++) {
                            temp[j] = factors[j];
                        }

                        factors = temp;
                    }

                    factors[count] = i;
                    count++;
                }
            }

            System.out.println("Factors of " + number + ":");

            for (int i = 0; i < count; i++) {
                System.out.print(factors[i] + " ");
            }
        }

        sc.close();
    }
}
