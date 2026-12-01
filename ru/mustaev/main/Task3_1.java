package ru.mustaev.main;

import ru.mustaev.math.Fraction;
import ru.mustaev.util.ConsoleInput;

import java.lang.reflect.Modifier;

public class Task3_1 {

    private final ConsoleInput input;

    public Task3_1(ConsoleInput input) {
        this.input = input;
    }

    public void run() {
        System.out.println("\n=== Задание 3.1. Запретная дробь ===");
        System.out.println("Класс Fraction final (наследоваться нельзя)? "
                + Modifier.isFinal(Fraction.class.getModifiers()));
    }

    @Override
    public String toString() {
        return "Task3_1{" + input + "}";
    }
}
