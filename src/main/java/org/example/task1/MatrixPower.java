package org.example.task1;


public final class MatrixPower extends ArrayPI {


    public int[][] perform(int power) {
        if (power < 1) {
            throw new IllegalArgumentException("Степень должна быть >= 1");
        }

        // Начинаем с копии matrix1
        int[][] result = copyOf(matrix1);

        // Умножаем result на matrix1 (power - 1) раз
        for (int p = 1; p < power; p++) {
            result = multiply(result, matrix1);
        }

        return result;
    }


    private int[][] multiply(int[][] a, int[][] b) {
        int[][] r = new int[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                int sum = 0;
                for (int k = 0; k < SIZE; k++) {
                    sum += a[i][k] * b[k][j];
                }
                r[i][j] = sum;
            }
        }
        return r;
    }


    private int[][] copyOf(int[][] m) {
        int[][] c = new int[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            System.arraycopy(m[i], 0, c[i], 0, SIZE);
        }
        return c;
    }
}