package ru.mustaev.main;

import ru.mustaev.geography.City;
import ru.mustaev.util.ConsoleInput;

public class Task1_10 {

    private final ConsoleInput input;

    public Task1_10(ConsoleInput input) {
        this.input = input;
    }

    public void run() {
        System.out.println("\n=== Задание 1.10. Дороги ===");
        String nameA = input.readNonEmptyLine("Название первого города: ");
        String nameB;
        do {
            nameB = input.readNonEmptyLine("Название второго города (другое): ");
        } while (nameB.equals(nameA));

        City a = new City(nameA);
        City b = new City(nameB);

        a.addRoad(b);
        System.out.println("Добавили дорогу: " + a);

        try {
            a.addRoad(b);
        } catch (IllegalArgumentException e) {
            System.out.println("Повторная дорога не добавилась: " + e.getMessage());
        }

        a.removeRoad(b);
        System.out.println("Удалили дорогу: " + a);

        City c = new City("Третий", a, b);
        System.out.println("Город с заранее заданными дорогами: " + c);
    }

    @Override
    public String toString() {
        return "Task1_10{" + input + "}";
    }
}
