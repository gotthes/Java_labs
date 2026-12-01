package ru.mustaev.main;

import ru.mustaev.math.Fraction;
import ru.mustaev.util.ConsoleInput;

public class Task4_2 {

    private final ConsoleInput input;

    public Task4_2(ConsoleInput input) {
        this.input = input;
    }

    public void run() {
        System.out.println("\n=== Задание 4.2. Дробь - это число ===");
        System.out.println("Введите дробь:");
        Number number = input.readFraction();
        System.out.println("Дробь: " + number + ", как вещественное: " + number.doubleValue());
    }

    @Override
    public String toString() {
        return "Task4_2{" + input + "}";
    }
}
