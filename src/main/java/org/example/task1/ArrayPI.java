package org.example.task1;

import java.util.Scanner;


public class ArrayPI {
    public static final int SIZE = 7;

    protected int[][] matrix1 = new int[SIZE][SIZE];
    protected int[][] matrix2 = new int[SIZE][SIZE];


    public void inputFromConsole(Scanner scan) {
        System.out.println("\nВвод матрицы 1 (" + SIZE + "x" + SIZE + "):");
        readMatrix(matrix1, scan);

        System.out.println("\nВвод матрицы 2 (" + SIZE + "x" + SIZE + "):");
        readMatrix(matrix2, scan);
    }

    private void readMatrix(int[][] m, Scanner scan) {
        for (int i = 0; i < SIZE; i++) {
            System.out.print("Строка " + (i + 1) + ": ");
            for (int j = 0; j < SIZE; j++) {
                m[i][j] = scan.nextInt();
            }
        }
    }

    public int[][] getMatrix1() { return matrix1; }
    public int[][] getMatrix2() { return matrix2; }
    public void setMatrix1(int[][] m) { this.matrix1 = m; }
    public void setMatrix2(int[][] m) { this.matrix2 = m; }


    public static void printMatrix(int[][] m) {
        for (int[] row : m) {
            for (int v : row) {
                System.out.printf("%8d", v);
            }
            System.out.println();
        }
    }
}