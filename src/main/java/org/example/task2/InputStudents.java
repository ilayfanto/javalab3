package org.example.task2;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class InputStudents extends InformSystem {
    protected static void main() throws SQLException {
        scan.nextLine(); // очистка буфера

        // Запрашиваем количество
        System.out.print("Сколько студентов вводить? (минимум 5): ");
        int count;
        try {
            count = Integer.parseInt(scan.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: количество должно быть числом.");
            return;
        }
        if (count < 5) {
            System.out.println("Минимум 5 студентов. Установлено 5.");
            count = 5;
        }


        // Тип List<Student> — но в нём могут лежать и BachelorStudent, и MasterStudent
        List<Student> students = new ArrayList<>();

        for (int i = 1; i <= count; i++) {
            System.out.println("\n--- Студент " + i + " ---");

            System.out.print("Тип (1 - Бакалавр, 2 - Магистрант): ");
            String typeChoice = scan.nextLine().trim();

            System.out.print("ID студента: ");
            int sid;
            try {
                sid = Integer.parseInt(scan.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: ID должен быть числом. Пропускаю.");
                continue;
            }

            System.out.print("Направление подготовки: ");
            String direction = scan.nextLine();

            System.out.print("ФИО: ");
            String fio = scan.nextLine();

            System.out.print("Группа: ");
            String group = scan.nextLine();

            // Создаём конкретного наследника в зависимости от выбора

            Student student;
            String type;
            if ("2".equals(typeChoice)) {
                student = new MasterStudent(sid, direction, fio, group);
                type = "Магистрант";
            } else {
                student = new BachelorStudent(sid, direction, fio, group);
                type = "Бакалавр";
            }

            students.add(student);

            // Сохраняем в БД
            String query = "INSERT INTO " + tablename +
                    " (student_id, student_type, direction, fio, student_group) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement stmt = con.prepareStatement(query);
            stmt.setInt(1, sid);
            stmt.setString(2, type);
            stmt.setString(3, direction);
            stmt.setString(4, fio);
            stmt.setString(5, group);
            stmt.executeUpdate();
        }

        // Полиморфный табличный вывод —
        // но фактически выполняется метод нужного наследника
        System.out.println("\n=== Список студентов (полиморфный вывод) ===");
        System.out.printf("%-4s | %-12s | %-30s | %-30s | %-10s%n",
                "ID", "Тип", "Направление", "ФИО", "Группа");
        System.out.println("-".repeat(95));
        for (Student s : students) {
            s.displayInfo();

        }
        System.out.println("\n(всего сохранено в БД: " + students.size() + ")");
    }
}