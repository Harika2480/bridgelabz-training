
import java.util.Scanner;

public class Copy2DTo1DArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter number of columns: ");
        int columns = sc.nextInt();

        if (rows <= 0 || columns <= 0) {
            System.out.println("Please enter valid dimensions.");
        } else {

            int[][] array2D = new int[rows][columns];
            int[] array1D = new int[rows * columns];

            System.out.println("Enter array elements:");

            // Get elements into 2D array
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < columns; j++) {
                    array2D[i][j] = sc.nextInt();
                }
            }

            // Copy 2D array into 1D array
            int index = 0;

            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < columns; j++) {
                    array1D[index] = array2D[i][j];
                    index++;
                }
            }

            System.out.println("Elements of 1D array:");

            for (int i = 0; i < array1D.length; i++) {
                System.out.print(array1D[i] + " ");
            }
        }

        sc.close();
    }
}
