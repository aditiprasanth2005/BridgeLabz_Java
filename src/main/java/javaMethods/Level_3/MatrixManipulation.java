package javaMethods.Level_3;

import java.util.Scanner;

/*
 * Question 13 - Matrix Manipulation
 * Input: Matrix dimensions
 * Output: Addition, subtraction, multiplication, transpose,
 * determinant and inverse
 * Hint => Use 2D arrays and separate methods.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class MatrixManipulation {

    static double[][] createRandomMatrix(int rows, int columns) {

        double[][] matrix = new double[rows][columns];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = (int) (Math.random() * 10);
            }
        }

        return matrix;
    }

    static double[][] addMatrices(double[][] a, double[][] b) {

        double[][] result = new double[a.length][a[0].length];

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                result[i][j] = a[i][j] + b[i][j];
            }
        }

        return result;
    }

    static double[][] subtractMatrices(double[][] a, double[][] b) {

        double[][] result = new double[a.length][a[0].length];

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                result[i][j] = a[i][j] - b[i][j];
            }
        }

        return result;
    }

    static double[][] multiplyMatrices(double[][] a, double[][] b) {

        double[][] result = new double[a.length][b[0].length];

        for (int i = 0; i < a.length; i++) {

            for (int j = 0; j < b[0].length; j++) {

                for (int k = 0; k < b.length; k++) {
                    result[i][j] += a[i][k] * b[k][j];
                }
            }
        }

        return result;
    }

    static double[][] transpose(double[][] matrix) {

        double[][] result = new double[matrix[0].length][matrix.length];

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                result[j][i] = matrix[i][j];
            }
        }

        return result;
    }

    static double determinant2x2(double[][] matrix) {

        return matrix[0][0] * matrix[1][1] -
                matrix[0][1] * matrix[1][0];
    }

    static double determinant3x3(double[][] matrix) {

        return matrix[0][0] *
                (matrix[1][1] * matrix[2][2] -
                        matrix[1][2] * matrix[2][1])

                - matrix[0][1] *
                (matrix[1][0] * matrix[2][2] -
                        matrix[1][2] * matrix[2][0])

                + matrix[0][2] *
                (matrix[1][0] * matrix[2][1] -
                        matrix[1][1] * matrix[2][0]);
    }

    static double[][] inverse2x2(double[][] matrix) {

        double determinant = determinant2x2(matrix);

        if (determinant == 0) {
            return new double[0][0];
        }

        double[][] result = new double[2][2];

        result[0][0] = matrix[1][1] / determinant;
        result[0][1] = -matrix[0][1] / determinant;
        result[1][0] = -matrix[1][0] / determinant;
        result[1][1] = matrix[0][0] / determinant;

        return result;
    }

    static double[][] inverse3x3(double[][] matrix) {

        double determinant = determinant3x3(matrix);

        if (determinant == 0) {
            return new double[0][0];
        }

        double[][] inverse = new double[3][3];

        inverse[0][0] =
                (matrix[1][1] * matrix[2][2] -
                        matrix[1][2] * matrix[2][1]) / determinant;

        inverse[0][1] =
                (matrix[0][2] * matrix[2][1] -
                        matrix[0][1] * matrix[2][2]) / determinant;

        inverse[0][2] =
                (matrix[0][1] * matrix[1][2] -
                        matrix[0][2] * matrix[1][1]) / determinant;

        inverse[1][0] =
                (matrix[1][2] * matrix[2][0] -
                        matrix[1][0] * matrix[2][2]) / determinant;

        inverse[1][1] =
                (matrix[0][0] * matrix[2][2] -
                        matrix[0][2] * matrix[2][0]) / determinant;

        inverse[1][2] =
                (matrix[0][2] * matrix[1][0] -
                        matrix[0][0] * matrix[1][2]) / determinant;

        inverse[2][0] =
                (matrix[1][0] * matrix[2][1] -
                        matrix[1][1] * matrix[2][0]) / determinant;

        inverse[2][1] =
                (matrix[0][1] * matrix[2][0] -
                        matrix[0][0] * matrix[2][1]) / determinant;

        inverse[2][2] =
                (matrix[0][0] * matrix[1][1] -
                        matrix[0][1] * matrix[1][0]) / determinant;

        return inverse;
    }

    static void displayMatrix(double[][] matrix) {

        if (matrix.length == 0) {
            System.out.println("Inverse does not exist.");
            return;
        }

        for (int i = 0; i < matrix.length; i++) {

            for (int j = 0; j < matrix[i].length; j++) {
                System.out.printf("%8.2f", matrix[i][j]);
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter columns: ");
        int columns = sc.nextInt();

        if (rows <= 0 || columns <= 0) {
            System.out.println("Invalid dimensions.");
            sc.close();
            return;
        }

        double[][] a = createRandomMatrix(rows, columns);
        double[][] b = createRandomMatrix(rows, columns);

        System.out.println("\nMatrix A:");
        displayMatrix(a);

        System.out.println("\nMatrix B:");
        displayMatrix(b);

        System.out.println("\nAddition:");
        displayMatrix(addMatrices(a, b));

        System.out.println("\nSubtraction:");
        displayMatrix(subtractMatrices(a, b));

        System.out.println("\nTranspose of A:");
        displayMatrix(transpose(a));

        // Multiplication requires compatible dimensions
        if (columns == rows) {
            System.out.println("\nMultiplication:");
            displayMatrix(multiplyMatrices(a, b));
        } else {
            System.out.println("\nMultiplication not possible for these dimensions.");
        }

        // Determinant and inverse are supported for square 2x2 and 3x3 matrices
        if (rows == columns && rows == 2) {

            System.out.println("\nDeterminant of A: " + determinant2x2(a));

            System.out.println("\nInverse of A:");
            displayMatrix(inverse2x2(a));

        } else if (rows == columns && rows == 3) {

            System.out.println("\nDeterminant of A: " + determinant3x3(a));

            System.out.println("\nInverse of A:");
            displayMatrix(inverse3x3(a));

        } else {
            System.out.println("\nDeterminant and inverse supported here only for 2x2 and 3x3.");
        }

        sc.close();
    }
}