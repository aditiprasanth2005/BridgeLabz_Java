package javaMethods.Level_3;

/*
 * Question 13 - Matrix Manipulation
 * Input: Random matrices with specified rows and columns
 * Output: Addition, subtraction, multiplication, transpose,
 *         determinant and inverse of matrices
 * Hint => Create separate methods for each matrix operation.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class MatrixManipulation {

    // Method to generate a random matrix
    static int[][] createMatrix(int rows, int columns) {

        int[][] matrix = new int[rows][columns];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = (int) (Math.random() * 9) + 1;
            }
        }

        return matrix;
    }

    // Method to add two matrices
    static int[][] addMatrices(int[][] a, int[][] b) {

        int[][] result = new int[a.length][a[0].length];

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                result[i][j] = a[i][j] + b[i][j];
            }
        }

        return result;
    }

    // Method to subtract two matrices
    static int[][] subtractMatrices(int[][] a, int[][] b) {

        int[][] result = new int[a.length][a[0].length];

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                result[i][j] = a[i][j] - b[i][j];
            }
        }

        return result;
    }

    // Method to multiply two matrices
    static int[][] multiplyMatrices(int[][] a, int[][] b) {

        int[][] result = new int[a.length][b[0].length];

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b[0].length; j++) {
                for (int k = 0; k < a[0].length; k++) {
                    result[i][j] += a[i][k] * b[k][j];
                }
            }
        }

        return result;
    }

    // Method to find the transpose of a matrix
    static int[][] transposeMatrix(int[][] matrix) {

        int[][] transpose = new int[matrix[0].length][matrix.length];

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                transpose[j][i] = matrix[i][j];
            }
        }

        return transpose;
    }

    // Method to calculate determinant of a 2x2 matrix
    static int determinant2x2(int[][] matrix) {

        return matrix[0][0] * matrix[1][1]
                - matrix[0][1] * matrix[1][0];
    }

    // Method to calculate determinant of a 3x3 matrix
    static int determinant3x3(int[][] matrix) {

        return matrix[0][0] * (matrix[1][1] * matrix[2][2]
                - matrix[1][2] * matrix[2][1])
                - matrix[0][1] * (matrix[1][0] * matrix[2][2]
                - matrix[1][2] * matrix[2][0])
                + matrix[0][2] * (matrix[1][0] * matrix[2][1]
                - matrix[1][1] * matrix[2][0]);
    }

    // Method to calculate inverse of a 2x2 matrix
    static double[][] inverse2x2(int[][] matrix) {

        int determinant = determinant2x2(matrix);

        if (determinant == 0) {
            return null;
        }

        double[][] inverse = new double[2][2];

        inverse[0][0] = (double) matrix[1][1] / determinant;
        inverse[0][1] = (double) -matrix[0][1] / determinant;
        inverse[1][0] = (double) -matrix[1][0] / determinant;
        inverse[1][1] = (double) matrix[0][0] / determinant;

        return inverse;
    }

    // Method to calculate inverse of a 3x3 matrix
    static double[][] inverse3x3(int[][] matrix) {

        int determinant = determinant3x3(matrix);

        if (determinant == 0) {
            return null;
        }

        double[][] inverse = new double[3][3];

        inverse[0][0] = (double) (matrix[1][1] * matrix[2][2]
                - matrix[1][2] * matrix[2][1]) / determinant;

        inverse[0][1] = (double) (matrix[0][2] * matrix[2][1]
                - matrix[0][1] * matrix[2][2]) / determinant;

        inverse[0][2] = (double) (matrix[0][1] * matrix[1][2]
                - matrix[0][2] * matrix[1][1]) / determinant;

        inverse[1][0] = (double) (matrix[1][2] * matrix[2][0]
                - matrix[1][0] * matrix[2][2]) / determinant;

        inverse[1][1] = (double) (matrix[0][0] * matrix[2][2]
                - matrix[0][2] * matrix[2][0]) / determinant;

        inverse[1][2] = (double) (matrix[0][2] * matrix[1][0]
                - matrix[0][0] * matrix[1][2]) / determinant;

        inverse[2][0] = (double) (matrix[1][0] * matrix[2][1]
                - matrix[1][1] * matrix[2][0]) / determinant;

        inverse[2][1] = (double) (matrix[0][1] * matrix[2][0]
                - matrix[0][0] * matrix[2][1]) / determinant;

        inverse[2][2] = (double) (matrix[0][0] * matrix[1][1]
                - matrix[0][1] * matrix[1][0]) / determinant;

        return inverse;
    }

    // Method to display an integer matrix
    static void displayMatrix(int[][] matrix) {

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
    }

    // Method to display a double matrix
    static void displayDoubleMatrix(double[][] matrix) {

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                System.out.printf("%.2f\t", matrix[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        int[][] a = createMatrix(2, 2);
        int[][] b = createMatrix(2, 2);

        System.out.println("Matrix A:");
        displayMatrix(a);

        System.out.println("\nMatrix B:");
        displayMatrix(b);

        System.out.println("\nAddition:");
        displayMatrix(addMatrices(a, b));

        System.out.println("\nSubtraction:");
        displayMatrix(subtractMatrices(a, b));

        System.out.println("\nMultiplication:");
        displayMatrix(multiplyMatrices(a, b));

        System.out.println("\nTranspose of Matrix A:");
        displayMatrix(transposeMatrix(a));

        // Display determinant and inverse for the 2x2 matrix
        System.out.println("\nDeterminant of A: " + determinant2x2(a));

        double[][] inverse = inverse2x2(a);

        if (inverse == null) {
            System.out.println("Inverse does not exist.");
        } else {
            System.out.println("\nInverse of A:");
            displayDoubleMatrix(inverse);
        }

        // Generate a 3x3 matrix to demonstrate 3x3 determinant and inverse
        int[][] c = createMatrix(3, 3);

        System.out.println("\n3x3 Matrix:");
        displayMatrix(c);

        System.out.println("\nDeterminant of 3x3 Matrix: " + determinant3x3(c));

        double[][] inverse3 = inverse3x3(c);

        if (inverse3 == null) {
            System.out.println("Inverse does not exist.");
        } else {
            System.out.println("\nInverse of 3x3 Matrix:");
            displayDoubleMatrix(inverse3);
        }
    }
}