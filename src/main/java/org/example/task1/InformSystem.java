package org.example.task1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class InformSystem {
    protected static Scanner scan = new Scanner(System.in);

    protected static String pgUrl = "jdbc:postgresql://localhost:5432/javalab";
    protected static String tablename = "matrix_operations";

    // Храним матрицы в одном экземпляре любого наследника.
    // Все наследники имеют одинаковые поля matrix1/matrix2 от ArrayPI,

    protected static ArrayPI dataHolder = new ArrayPI();
    protected static boolean matricesEntered = false;

    protected static Connection con;

    static {
        try {
            con = DriverManager.getConnection(pgUrl, "postgres", "postgres");
            System.out.println("Подключение к PostgreSQL установлено.");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) throws SQLException {
        int x = 0;
        String s = "";
        while (!"0".equals(s)) {
            System.out.println("\n===== ЛАБА №3. ЧАСТЬ 1. ОПЕРАЦИИ С МАТРИЦАМИ =====");
            System.out.println("1. Вывести все таблицы из PostgreSQL.");
            System.out.println("2. Создать таблицу в PostgreSQL.");
            System.out.println("3. Ввести две матрицы с клавиатуры и сохранить в БД.");
            System.out.println("4. Выполнить операции (умножение, сложение, вычитание, степень).");
            System.out.println("5. Сохранить результаты из PostgreSQL в Excel и вывести в консоль.");
            System.out.println("0. Выход.");
            System.out.print("Выберите пункт: ");
            s = scan.next();

            try {
                x = Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Неверный формат ввода");
                continue;
            }

            switch (x) {
                case 1 -> ShowTables.main();
                case 2 -> CreateTable.main();
                case 3 -> InputMatrices.main();
                case 4 -> PerformOperations.main();
                case 5 -> ExportExcel.main();
            }
        }
        System.out.println("Пока! :)");
        con.close();
    }
}