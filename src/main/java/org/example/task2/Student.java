package org.example.task2;

/**
 * Супер-класс из задания.
 * public — как требуется в условии.
 *
 * Поля private — инкапсуляция (Лекция №2).
 * Доступ к ним — через геттеры/сеттеры.
 */
public class Student {

    private int id;            // ID студента
    private String direction;  // Направление подготовки
    private String fio;        // ФИО
    private String group;      // Группа

    // Конструктор для удобного создания
    public Student(int id, String direction, String fio, String group) {
        this.id = id;
        this.direction = direction;
        this.fio = fio;
        this.group = group;
    }

    // Пустой конструктор
    public Student() {}

    // Геттеры и сеттеры
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDirection() { return direction; }
    public void setDirection(String direction) { this.direction = direction; }

    public String getFio() { return fio; }
    public void setFio(String fio) { this.fio = fio; }

    public String getGroup() { return group; }
    public void setGroup(String group) { this.group = group; }


    public void displayInfo() {
        System.out.printf("%-4d | %-30s | %-30s | %-10s%n",
                id, direction, fio, group);
    }


    public static void printTableHeader() {
        System.out.printf("%-4s | %-30s | %-30s | %-10s%n",
                "ID", "Направление", "ФИО", "Группа");
        System.out.println("-".repeat(85));
    }
}