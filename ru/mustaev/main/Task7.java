package ru.mustaev.main;

import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

import ru.mustaev.util.ConsoleInput;

public class Task7 {

    private final ConsoleInput input;
    private final String[] args;

    public Task7(ConsoleInput input, String[] args) {
        this.input = input;
        this.args = args;
    }

    public static double power(String x, String y) {
        return pow(parseInt(x), parseInt(y));
    }

    public void run() {
        System.out.println("\n=== Задание 7.3. Возведение в степень ===");
        String x;
        String y;
        if (args.length >= 2) {
            x = args[0];
            y = args[1];
        } else {
            x = input.readLine("X: ");
            y = input.readLine("Y: ");
        }
        try {
            System.out.println(x + " ^ " + y + " = " + power(x, y));
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: X и Y должны быть целыми числами.");
        }
    }

    @Override
    public String toString() {
        return "Task7{" + input + ", args=" + args.length + "}";
    }
}
