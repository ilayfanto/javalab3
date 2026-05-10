package org.example.task3;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FindById extends InformSystem {
    protected static void main() throws SQLException {
        scan.nextLine();
        System.out.print("Введите ID записи: ");
        int id;
        try {
            id = Integer.parseInt(scan.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID должен быть числом.");
            return;
        }

        String query = "SELECT * FROM " + tablename + " WHERE id = ?";
        PreparedStatement stmt = con.prepareStatement(query);
        stmt.setInt(1, id);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            System.out.printf("%n%-4s | %-30s | %-30s | %-50s%n",
                    "ID", "Операция", "Входные данные", "Результат");
            System.out.println("-".repeat(120));
            System.out.printf("%-4d | %-30s | %-30s | %-50s%n",
                    rs.getInt("id"),
                    rs.getString("operation"),
                    rs.getString("input_data"),
                    rs.getString("result"));
        } else {
            System.out.println("Запись с ID " + id + " не найдена.");
        }
    }
}