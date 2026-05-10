package org.example.task2;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FindById extends InformSystem {
    protected static void main() throws SQLException {
        scan.nextLine();
        System.out.print("Введите ID студента: ");
        int sid;
        try {
            sid = Integer.parseInt(scan.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: ID должен быть числом.");
            return;
        }

        // PreparedStatement — защита от SQL-инъекций
        String query = "SELECT * FROM " + tablename + " WHERE student_id = ?";
        PreparedStatement stmt = con.prepareStatement(query);
        stmt.setInt(1, sid);
        ResultSet rs = stmt.executeQuery();

        boolean found = false;
        System.out.println();
        while (rs.next()) {
            if (!found) {
                // Печатаем шапку только перед первой найденной строкой
                System.out.printf("%-4s | %-12s | %-30s | %-30s | %-10s%n",
                        "ID", "Тип", "Направление", "ФИО", "Группа");
                System.out.println("-".repeat(95));
                found = true;
            }

            // Создаём правильный тип объекта в зависимости от student_type в БД

            String type = rs.getString("student_type");
            Student student;
            if ("Магистрант".equals(type)) {
                student = new MasterStudent(
                        rs.getInt("student_id"),
                        rs.getString("direction"),
                        rs.getString("fio"),
                        rs.getString("student_group"));
            } else {
                student = new BachelorStudent(
                        rs.getInt("student_id"),
                        rs.getString("direction"),
                        rs.getString("fio"),
                        rs.getString("student_group"));
            }
            student.displayInfo();
        }

        if (!found) {
            System.out.println("Студент с ID " + sid + " не найден.");
        }
    }
}