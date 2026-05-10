package org.example.task2;


public class BachelorStudent extends Student {

    public BachelorStudent(int id, String direction, String fio, String group) {
        super(id, direction, fio, group); // вызов конструктора родителя
    }

    public BachelorStudent() {}

    @Override
    public void displayInfo() {
        // Добавляем колонку "Тип" — слева
        System.out.printf("%-4d | %-12s | %-30s | %-30s | %-10s%n",
                getId(), "[Бакалавр]", getDirection(), getFio(), getGroup());
    }
}