package org.example.task2;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ExportExcel extends InformSystem {
    protected static void main() throws SQLException {
        scan.nextLine();
        System.out.print("Введите имя файла (например, students.xlsx): ");
        String fileName = scan.nextLine();

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Students");

        // Заголовки
        Font boldFont = workbook.createFont();
        boldFont.setBold(true);
        CellStyle boldStyle = workbook.createCellStyle();
        boldStyle.setFont(boldFont);

        String[] headers = {"ID", "Тип", "Направление", "ФИО", "Группа"};
        Row headerRow = sheet.createRow(0);
        for (int i = 0; i < headers.length; i++) {
            Cell c = headerRow.createCell(i);
            c.setCellValue(headers[i]);
            c.setCellStyle(boldStyle);
        }

        // Загружаем всех в список (для полиморфного вывода в консоль)
        List<Student> students = new ArrayList<>();
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM " + tablename + " ORDER BY student_id");

        int rowIdx = 1;
        while (rs.next()) {
            int sid = rs.getInt("student_id");
            String type = rs.getString("student_type");
            String direction = rs.getString("direction");
            String fio = rs.getString("fio");
            String group = rs.getString("student_group");

            // Запись в Excel
            Row row = sheet.createRow(rowIdx++);
            row.createCell(0).setCellValue(sid);
            row.createCell(1).setCellValue(type);
            row.createCell(2).setCellValue(direction);
            row.createCell(3).setCellValue(fio);
            row.createCell(4).setCellValue(group);

            // Создаём объект нужного типа для полиморфного вывода
            Student student;
            if ("Магистрант".equals(type)) {
                student = new MasterStudent(sid, direction, fio, group);
            } else {
                student = new BachelorStudent(sid, direction, fio, group);
            }
            students.add(student);
        }

        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }

        // Полиморфный вывод в консоль
        System.out.println("\n=== Все студенты из БД ===");
        System.out.printf("%-4s | %-12s | %-30s | %-30s | %-10s%n",
                "ID", "Тип", "Направление", "ФИО", "Группа");
        System.out.println("-".repeat(95));
        for (Student s : students) {
            s.displayInfo();
        }

        try (FileOutputStream fos = new FileOutputStream(fileName)) {
            workbook.write(fos);
            workbook.close();
            System.out.println("\nДанные успешно экспортированы в файл: " + fileName);
        } catch (IOException e) {
            System.out.println("Ошибка при сохранении файла: " + e.getMessage());
        }
    }
}