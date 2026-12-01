package ru.mustaev.main;

import ru.mustaev.geometry.Point;
import ru.mustaev.util.ConsoleInput;

public class Task8_4 {

    private final ConsoleInput input;

    public Task8_4(ConsoleInput input) {
        this.input = input;
    }

    public void run() {
        System.out.println("\n=== Задание 8.4. Клонирование точки ===");
        int x = input.readInt("x: ");
        int y = input.readInt("y: ");
        Point original = new Point(x, y);
        Point copy = original.clone();
        copy.setX(copy.getX() + 10);

        System.out.println("Оригинал: " + original);
        System.out.println("Клон (x увеличен на 10): " + copy);
    }

    @Override
    public String toString() {
        return "Task8_4{" + input + "}";
    }
}
