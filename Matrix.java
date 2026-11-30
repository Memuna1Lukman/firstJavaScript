import java.util.Scanner;

public class Matrix {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = scanner.nextInt();

        System.out.print("Enter number of columns: ");
        int cols = scanner.nextInt();

        if (rows <= 0 || cols <= 0) {
            System.out.println("Rows and columns must be positive integers.");
            scanner.close();
            return;
        }

        double[][] matrix1 = readMatrix(scanner, "Matrix 1", rows, cols);
        double[][] matrix2 = readMatrix(scanner, "Matrix 2", rows, cols);

        double[][] sum = new double[rows][cols];
        double[][] minus = new double[rows][cols];
        double[][] transpose = new double[cols][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sum[i][j] = matrix1[i][j] + matrix2[i][j];
                minus[i][j] = matrix1[i][j] - matrix2[i][j];
                transpose[j][i] = matrix1[i][j];
            }
        }

        System.out.println("\n--- Results ---");
        printMatrix("Matrix 1", matrix1);
        printMatrix("Matrix 2", matrix2);
        printMatrix("Sum (Matrix 1 + Matrix 2)", sum);
        printMatrix("Difference (Matrix 1 - Matrix 2)", minus);
        printMatrix("Transpose of Matrix 1", transpose);

        scanner.close();
    }

    private static double[][] readMatrix(Scanner scanner, String name, int rows, int cols) {
        double[][] matrix = new double[rows][cols];
        System.out.println("\nEnter elements for " + name + " (" + rows + "x" + cols + "):");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("Element [" + i + "][" + j + "]: ");
                matrix[i][j] = scanner.nextDouble();
            }
        }
        return matrix;
    }

    private static void printMatrix(String title, double[][] matrix) {
        System.out.println("\n" + title + ":");
        for (double[] row : matrix) {
            System.out.print("[ ");
            for (double val : row) {
                System.out.printf("%8.2f ", val);
            }
            System.out.println("]");
        }
    }
}