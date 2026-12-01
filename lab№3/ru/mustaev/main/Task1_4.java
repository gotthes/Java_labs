package ru.mustaev.main;

import ru.mustaev.math.Fraction;
import ru.mustaev.util.ConsoleInput;

public class Task1_4 {

    private final ConsoleInput input;

    public Task1_4(ConsoleInput input) {
        this.input = input;
    }

    public void run() {
        System.out.println("\n=== Задание 1.4. Дроби ===");
        System.out.println("Введите дробь (знаменатель можно сделать отрицательным, нулём нельзя):");
        Fraction fraction = input.readFraction();
        System.out.println("Дробь: " + fraction);
    }

    @Override
    public String toString() {
        return "Task1_4{" + input + "}";
    }
}
