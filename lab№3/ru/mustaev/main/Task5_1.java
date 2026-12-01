package ru.mustaev.main;

import ru.mustaev.math.Fraction;
import ru.mustaev.util.ConsoleInput;

public class Task5_1 {

    private final ConsoleInput input;

    public Task5_1(ConsoleInput input) {
        this.input = input;
    }

    public static double sum(Number... numbers) {
        double result = 0;
        for (Number number : numbers) {
            result += number.doubleValue();
        }
        return result;
    }

    public void run() {
        System.out.println("\n=== Задание 5.1. Сложение ===");
        System.out.println("2 + 3/5 + 2.3 = " + sum(2, new Fraction(3, 5), 2.3));
        System.out.println("3.6 + 49/12 + 3 + 3/2 = " + sum(3.6, new Fraction(49, 12), 3, new Fraction(3, 2)));
        System.out.println("1/3 + 1 = " + sum(new Fraction(1, 3), 1));
    }

    @Override
    public String toString() {
        return "Task5_1{" + input + "}";
    }
}
