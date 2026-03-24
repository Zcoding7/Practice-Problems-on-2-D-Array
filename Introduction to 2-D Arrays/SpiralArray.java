import java.util.Scanner;

public class SpiralArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the number of rows: ");
        int rows = scanner.nextInt();

        System.out.println("Enter the number of columns: ");
        int columns = scanner.nextInt();

        int[][] matrix = new int[rows][columns];

        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = scanner.nextInt();
            }
        }

        int rmin = 0, cmin = 0, rmax = rows - 1, cmax = columns - 1;
        int count = 0;
        int total = rows * columns;

        System.out.println("Spiral order traversal of the array: ");
        while (count < total) {
            for (int col = cmin; col <= cmax && count < total; col++) {
                System.out.print(matrix[rmin][col] + " ");
                count++;
            }
            rmin++;

            for (int row = rmin; row <= rmax && count < total; row++) {
                System.out.print(matrix[row][cmax] + " ");
                count++;
            }
            cmax--;

            for (int col = cmax; col >= cmin && count < total; col--) {
                System.out.print(matrix[rmax][col] + " ");
                count++;
            }
            rmax--;

            for (int row = rmax; row >= rmin && count < total; row--) {
                System.out.print(matrix[row][cmin] + " ");
                count++;
            }
            cmin++;
        }
    }
}
