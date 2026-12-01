package ru.mustaev.main;

import ru.mustaev.geography.City;
import ru.mustaev.geography.Route;
import ru.mustaev.util.ConsoleInput;

public class Task2_5 {

    private final ConsoleInput input;

    public Task2_5(ConsoleInput input) {
        this.input = input;
    }

    public void run() {
        System.out.println("\n=== Задание 2.5. Маршрут ===");
        City d = new City("D");
        City c = new City("C", d);
        City b = new City("B", c);
        City a = new City("A", b, c);
        City e = new City("E", b);
        City f = new City("F", a, e);

        Route route = new Route(f, d);
        System.out.println("Маршрут из F в D: " + route);
    }

    @Override
    public String toString() {
        return "Task2_5{" + input + "}";
    }
}
