package org.example.task1;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InputMatrices extends InformSystem {
    protected static void main() throws SQLException {
        // Вводим в общий dataHolder
        dataHolder.inputFromConsole(scan);
        matricesEntered = true;

        // Сохраняем обе матрицы в БД
        String query = "INSERT INTO " + tablename + " (operation, matrix_data) VALUES (?, ?)";

        PreparedStatement stmt1 = con.prepareStatement(query);
        stmt1.setString(1, "Матрица 1");
        stmt1.setString(2, matrixToString(dataHolder.getMatrix1()));
        stmt1.executeUpdate();

        PreparedStatement stmt2 = con.prepareStatement(query);
        stmt2.setString(1, "Матрица 2");
        stmt2.setString(2, matrixToString(dataHolder.getMatrix2()));
        stmt2.executeUpdate();

        // Форматированный вывод
        System.out.println("\nМатрица 1:");
        ArrayPI.printMatrix(dataHolder.getMatrix1());
        System.out.println("\nМатрица 2:");
        ArrayPI.printMatrix(dataHolder.getMatrix2());
        System.out.println("\n(обе матрицы сохранены в БД)");
    }


    static String matrixToString(int[][] m) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                sb.append(m[i][j]);
                if (j < m[i].length - 1) sb.append(' ');
            }
            if (i < m.length - 1) sb.append(';');
        }
        return sb.toString();
    }
}