package ru.mustaev.main;

import ru.mustaev.geography.City;
import ru.mustaev.geography.TwoWayCity;
import ru.mustaev.util.ConsoleInput;

public class Task6_5 {

    private final ConsoleInput input;

    public Task6_5(ConsoleInput input) {
        this.input = input;
    }

    public void run() {
        System.out.println("\n=== Задание 6.5. Сравнение городов ===");
        City d = new City("D");
        City p = new City("P", d);
        City q = new City("Q", d);
        System.out.println("P и Q (у обоих дорога в D) равны? " + p.equals(q));
        System.out.println("P и R (у R дорог нет) равны? " + p.equals(new City("R")));
        System.out.println("Двусторонний T и обычный S (дорог нет) равны? "
                + new TwoWayCity("T").equals(new City("S")));
    }

    @Override
    public String toString() {
        return "Task6_5{" + input + "}";
    }
}
