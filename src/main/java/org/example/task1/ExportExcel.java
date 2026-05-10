package org.example.task1;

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
        System.out.print("Введите имя файла (например, matrix.xlsx): ");
        String fileName = scan.nextLine();

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Operations");

        Font boldFont = workbook.createFont();
        boldFont.setBold(true);
        CellStyle boldStyle = workbook.createCellStyle();
        boldStyle.setFont(boldFont);

        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM " + tablename + " ORDER BY id");

        int rowIdx = 0;
        System.out.println("\n=== Все матрицы из БД ===");

        while (rs.next()) {
            int id = rs.getInt("id");
            String operation = rs.getString("operation");
            String data = rs.getString("matrix_data");
            int[][] m = stringToMatrix(data);

            // Заголовок блока
            Row titleRow = sheet.createRow(rowIdx++);
            Cell titleCell = titleRow.createCell(0);
            titleCell.setCellValue("ID " + id + " — " + operation);
            titleCell.setCellStyle(boldStyle);

            // Сама матрица
            for (int[] mRow : m) {
                Row excelRow = sheet.createRow(rowIdx++);
                for (int j = 0; j < mRow.length; j++) {
                    excelRow.createCell(j).setCellValue(mRow[j]);
                }
            }
            rowIdx++; // пустая строка-разделитель

            // Вывод в консоль
            System.out.println("\nID " + id + " — " + operation + ":");
            ArrayPI.printMatrix(m);
        }

        for (int i = 0; i < 7; i++) {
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

    private static int[][] stringToMatrix(String s) {
        String[] rows = s.split(";");
        int[][] m = new int[rows.length][];
        for (int i = 0; i < rows.length; i++) {
            String[] parts = rows[i].split(" ");
            m[i] = new int[parts.length];
            for (int j = 0; j < parts.length; j++) {
                m[i][j] = Integer.parseInt(parts[j]);
            }
        }
        return m;
    }
}