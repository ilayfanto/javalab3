package org.example.task2;

import java.sql.SQLException;
import java.sql.Statement;

public class CreateTable extends InformSystem {
    protected static void main() throws SQLException {
        Statement stmt = con.createStatement();
        // student_type — "Бакалавр" или "Магистрант"
        // student_id — ID, который вводит пользователь (отдельно от SERIAL id таблицы)
        String query = "CREATE TABLE IF NOT EXISTS " + tablename + " (" +
                "id SERIAL PRIMARY KEY, " +
                "student_id INTEGER, " +
                "student_type VARCHAR(20), " +
                "direction VARCHAR(100), " +
                "fio VARCHAR(100), " +
                "student_group VARCHAR(50))";
        stmt.executeUpdate(query);
        System.out.println("Таблица '" + tablename + "' создана (или уже существовала).");
    }
}