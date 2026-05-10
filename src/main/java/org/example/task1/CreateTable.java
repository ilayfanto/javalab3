package org.example.task1;

import java.sql.SQLException;
import java.sql.Statement;

public class CreateTable extends InformSystem {
    protected static void main() throws SQLException {
        Statement stmt = con.createStatement();
        String query = "CREATE TABLE IF NOT EXISTS " + tablename + " (" +
                "id SERIAL PRIMARY KEY, " +
                "operation VARCHAR(50), " +
                "matrix_data TEXT)";
        stmt.executeUpdate(query);
        System.out.println("Таблица '" + tablename + "' создана (или уже существовала).");
    }
}