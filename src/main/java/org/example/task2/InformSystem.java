package org.example.task2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class InformSystem {
    protected static Scanner scan = new Scanner(System.in);

    protected static String pgUrl = "jdbc:postgresql://localhost:5432/javalab";
    protected static String tablename = "students";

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
            System.out.println("\n===== ЛАБА №3. ЧАСТЬ 2. СТУДЕНТЫ =====");
            System.out.println("1. Вывести все таблицы из PostgreSQL.");
            System.out.println("2. Создать таблицу в PostgreSQL.");
            System.out.println("3. Ввести данные о студентах и сохранить в БД.");
            System.out.println("4. Вывести данные о студенте по ID.");
            System.out.println("5. Удалить студента по ID.");
            System.out.println("6. Сохранить результаты из PostgreSQL в Excel и вывести в консоль.");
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
                case 3 -> InputStudents.main();
                case 4 -> FindById.main();
                case 5 -> DeleteById.main();
                case 6 -> ExportExcel.main();
            }
        }
        System.out.println("Пока! :)");
        con.close();
    }
}