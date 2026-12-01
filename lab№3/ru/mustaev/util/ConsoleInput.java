package ru.mustaev.util;

import ru.mustaev.math.Fraction;

import java.util.Scanner;


public class ConsoleInput {

    private final Scanner scanner;

    public ConsoleInput(Scanner scanner) {
        this.scanner = scanner;
    }

    public String readLine(String txt) {
        System.out.print(txt);
        return scanner.nextLine().trim();
    }

    public String readNonEmptyLine(String txt) {
        while (true) {
            String line = readLine(txt);
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Ошибка: строка не должна быть пустой.");
        }
    }

    public int readInt(String txt) {
        while (true) {
            try {
                return Integer.parseInt(readLine(txt));
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: нужно ввести целое число.");
            }
        }
    }

    public Fraction readFraction() {
        while (true) {
            int numerator = readInt("Числитель: ");
            int denominator = readInt("Знаменатель: ");
            try {
                return new Fraction(numerator, denominator);
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage() + ". Введите дробь заново.");
            }
        }
    }

    @Override
    public String toString() {
        return "ConsoleInput{источник: клавиатура}";
    }
}
