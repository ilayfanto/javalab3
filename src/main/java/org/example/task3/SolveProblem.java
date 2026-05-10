package org.example.task3;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SolveProblem extends InformSystem {
    protected static void main() throws SQLException {
        scan.nextLine(); // очистка буфера

        // ============ ПОДЗАДАЧА 1: ТРЕУГОЛЬНИК ============
        System.out.println("\n--- Подзадача 1: треугольник ---");

        // Произвольный треугольник
        System.out.print("Введите три стороны треугольника через пробел (a b c): ");
        double a, b, c;
        try {
            String[] parts = scan.nextLine().trim().split("\\s+");
            a = Double.parseDouble(parts[0]);
            b = Double.parseDouble(parts[1]);
            c = Double.parseDouble(parts[2]);
        } catch (Exception e) {
            System.out.println("Ошибка ввода. Должно быть три числа через пробел.");
            return;
        }

        Triangle triangle = new Triangle(a, b, c);
        if (!triangle.isValid()) {
            System.out.println("Внимание: такой треугольник не существует (нарушено неравенство треугольника).");
        }

        double perim = triangle.perimeter();
        double area = triangle.area();
        String triangleResult = String.format("Периметр = %.4f, Площадь = %.4f", perim, area);

        System.out.println("Треугольник: " + triangleResult);
        saveResult("Произвольный треугольник",
                String.format("a=%.2f, b=%.2f, c=%.2f", a, b, c),
                triangleResult);

        // Прямоугольный треугольник
        System.out.print("\nВведите два катета прямоугольного треугольника (через пробел): ");
        double legA, legB;
        try {
            String[] parts = scan.nextLine().trim().split("\\s+");
            legA = Double.parseDouble(parts[0]);
            legB = Double.parseDouble(parts[1]);
        } catch (Exception e) {
            System.out.println("Ошибка ввода. Должно быть два числа.");
            return;
        }

        RightTriangle right = new RightTriangle(legA, legB);
        // Используем тот же perimeter() (унаследован) и переопределённый area()
        double rightPerim = right.perimeter();
        double rightArea = right.area();
        double hyp = right.getHypotenuse();
        String rightResult = String.format("Гипотенуза = %.4f, Периметр = %.4f, Площадь = %.4f",
                hyp, rightPerim, rightArea);

        System.out.println("Прямоугольный: " + rightResult);
        saveResult("Прямоугольный треугольник",
                String.format("катеты: %.2f, %.2f", legA, legB),
                rightResult);

        // ============ ПОДЗАДАЧА 2: ФАКТОРИАЛЫ ============
        System.out.println("\n--- Подзадача 2: факториалы ---");

        System.out.print("Введите число n для вычисления факториалов: ");
        int n;
        try {
            n = Integer.parseInt(scan.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: должно быть целое число.");
            return;
        }
        if (n < 0) {
            System.out.println("Число должно быть >= 0.");
            return;
        }

        FactorialCalc calc = new FactorialCalc();
        long evenF = calc.evenFactorial(n);
        long oddF = calc.oddFactorial(n);

        String evenResult = "Чётный факториал (произведение чётных от 2 до " + n + ") = " + evenF;
        String oddResult = "Нечётный факториал (произведение нечётных от 1 до " + n + ") = " + oddF;

        System.out.println(evenResult);
        System.out.println(oddResult);

        saveResult("Чётный факториал", "n=" + n, String.valueOf(evenF));
        saveResult("Нечётный факториал", "n=" + n, String.valueOf(oddF));

        System.out.println("\n(все результаты сохранены в БД)");
    }


    private static void saveResult(String operation, String inputData, String result) throws SQLException {
        String query = "INSERT INTO " + tablename +
                " (operation, input_data, result) VALUES (?, ?, ?)";
        PreparedStatement stmt = con.prepareStatement(query);
        stmt.setString(1, operation);
        stmt.setString(2, inputData);
        stmt.setString(3, result);
        stmt.executeUpdate();
    }
}