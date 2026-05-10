package org.example.task1;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class PerformOperations extends InformSystem {
    protected static void main() throws SQLException {
        if (!matricesEntered) {
            System.out.println("Сначала введите матрицы (пункт 3 меню).");
            return;
        }

        // Создаём 4 разных наследника, каждому передаём те же данные
        // Все они имеют поля matrix1/matrix2 от ArrayPI

        // 1. Умножение
        MatrixMultiply mult = new MatrixMultiply();
        mult.setMatrix1(dataHolder.getMatrix1());
        mult.setMatrix2(dataHolder.getMatrix2());
        int[][] multResult = mult.perform();

        // 2. Сложение
        MatrixAdd add = new MatrixAdd();
        add.setMatrix1(dataHolder.getMatrix1());
        add.setMatrix2(dataHolder.getMatrix2());
        int[][] addResult = add.perform();

        // 3. Вычитание
        MatrixSubtract sub = new MatrixSubtract();
        sub.setMatrix1(dataHolder.getMatrix1());
        sub.setMatrix2(dataHolder.getMatrix2());
        int[][] subResult = sub.perform();

        // 4. Возведение в степень — спросим, в какую
        scan.nextLine(); // очистка буфера
        System.out.print("\nВ какую степень возвести матрицу 1? (целое >= 1): ");
        int power;
        try {
            power = Integer.parseInt(scan.nextLine().trim());
            if (power < 1) {
                System.out.println("Степень должна быть >= 1. Использую 2.");
                power = 2;
            }
        } catch (NumberFormatException e) {
            System.out.println("Некорректный ввод. Использую степень 2.");
            power = 2;
        }
        MatrixPower pow = new MatrixPower();
        pow.setMatrix1(dataHolder.getMatrix1());
        pow.setMatrix2(dataHolder.getMatrix2()); // для совместимости, не используется
        int[][] powResult = pow.perform(power);

        // Сохраняем все результаты в БД
        String query = "INSERT INTO " + tablename + " (operation, matrix_data) VALUES (?, ?)";

        save(query, "Произведение", multResult);
        save(query, "Сумма", addResult);
        save(query, "Разность", subResult);
        save(query, "Степень " + power + " (от М1)", powResult);

        // Форматированный вывод всех результатов
        System.out.println("\n=== ПРОИЗВЕДЕНИЕ ===");
        ArrayPI.printMatrix(multResult);
        System.out.println("\n=== СУММА ===");
        ArrayPI.printMatrix(addResult);
        System.out.println("\n=== РАЗНОСТЬ ===");
        ArrayPI.printMatrix(subResult);
        System.out.println("\n=== МАТРИЦА 1 В СТЕПЕНИ " + power + " ===");
        ArrayPI.printMatrix(powResult);
        System.out.println("\n(все результаты сохранены в БД)");
    }

    private static void save(String query, String operation, int[][] data) throws SQLException {
        PreparedStatement stmt = con.prepareStatement(query);
        stmt.setString(1, operation);
        stmt.setString(2, InputMatrices.matrixToString(data));
        stmt.executeUpdate();
    }
}