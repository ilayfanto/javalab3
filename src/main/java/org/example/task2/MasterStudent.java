package org.example.task2;


public class MasterStudent extends Student {

    public MasterStudent(int id, String direction, String fio, String group) {
        super(id, direction, fio, group);
    }

    public MasterStudent() {}

    @Override
    public void displayInfo() {
        System.out.printf("%-4d | %-12s | %-30s | %-30s | %-10s%n",
                getId(), "[Магистрант]", getDirection(), getFio(), getGroup());
    }
}