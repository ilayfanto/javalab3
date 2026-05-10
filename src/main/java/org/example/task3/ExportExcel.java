package org.example.task3;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ExportExcel extends InformSystem {
    protected static void main() throws SQLException {
        scan.nextLine();
        System.out.print("Введите имя файла (например, geometry.xlsx): ");
        String fileName = scan.nextLine();

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Results");

        // Жирные заголовки
        Font boldFont = workbook.createFont();
        boldFont.setBold(true);
        CellStyle boldStyle = workbook.createCellStyle();
        boldStyle.setFont(boldFont);

        String[] headers = {"ID", "Операция", "Входные данные", "Результат"};
        Row headerRow = sheet.createRow(0);
        for (int i = 0; i < headers.length; i++) {
            Cell c = headerRow.createCell(i);
            c.setCellValue(headers[i]);
            c.setCellStyle(boldStyle);
        }

        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM " + tablename + " ORDER BY id");

        int rowIdx = 1;
        // Вывод в консоль
        System.out.printf("%n%-4s | %-30s | %-30s | %-50s%n",
                "ID", "Операция", "Входные данные", "Результат");
        System.out.println("-".repeat(120));

        while (rs.next()) {
            int id = rs.getInt("id");
            String operation = rs.getString("operation");
            String input = rs.getString("input_data");
            String result = rs.getString("result");

            Row row = sheet.createRow(rowIdx++);
            row.createCell(0).setCellValue(id);
            row.createCell(1).setCellValue(operation);
            row.createCell(2).setCellValue(input);
            row.createCell(3).setCellValue(result);

            System.out.printf("%-4d | %-30s | %-30s | %-50s%n",
                    id, operation, input, result);
        }

        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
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