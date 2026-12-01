package ru.mustaev.main;

import ru.mustaev.util.ConsoleInput;

import java.io.Console;
import java.nio.charset.Charset;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {

    private final ConsoleInput input;
    private final String[] args;

    public Main(ConsoleInput input, String[] args) {
        this.input = input;
        this.args = args;
    }

    public static void main(String[] args) {
        Main app = new Main(new ConsoleInput(new Scanner(System.in, inputCharset())), args);
        try {
            app.run();
        } catch (NoSuchElementException e) {
            System.out.println("\nВвод завершён. До свидания!");
        }
    }

    private static Charset inputCharset() {
        Console console = System.console();
        if (console != null) {
            return console.charset();
        }
        String stdin = System.getProperty("stdin.encoding");
        return stdin != null ? Charset.forName(stdin) : Charset.defaultCharset();
    }

    private void run() {
        System.out.println("ЛАБОРАТОРНАЯ РАБОТА №3. Вариант 2");

        new Task1_4(input).run();
        new Task1_10(input).run();
        new Task2_5(input).run();
        new Task3_1(input).run();
        new Task4_2(input).run();
        new Task5_1(input).run();
        new Task6_5(input).run();
        new Task7(input, args).run();
        new Task8_4(input).run();

        System.out.println("\nВсе задания выполнены.");
    }

    @Override
    public String toString() {
        return "Main{" + input + ", args=" + args.length + "}";
    }
}
