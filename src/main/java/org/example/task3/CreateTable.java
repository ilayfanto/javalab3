package org.example.task3;

import java.sql.SQLException;
import java.sql.Statement;

public class CreateTable extends InformSystem {
    protected static void main() throws SQLException {
        Statement stmt = con.createStatement();
        // Универсальная таблица для двух подзадач:
        // operation - название (Произвольный треугольник, Прямоугольный, Чётный факториал, Нечётный факториал)

        String query = "CREATE TABLE IF NOT EXISTS " + tablename + " (" +
                "id SERIAL PRIMARY KEY, " +
                "operation VARCHAR(50), " +
                "input_data VARCHAR(100), " +
                "result VARCHAR(200))";
        stmt.executeUpdate(query);
        System.out.println("Таблица '" + tablename + "' создана (или уже существовала).");
    }
}