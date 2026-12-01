package ru.mustaev.geography;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


public class City {

    private final String name;
    private final Map<String, City> roads = new LinkedHashMap<>();

    public City(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название города не может быть пустым");
        }
        this.name = name.trim();
    }

    public City(String name, City... roads) {
        this(name);
        for (City road : roads) {
            addRoad(road);
        }
    }

    public String getName() {
        return name;
    }

    public void addRoad(City to) {
        if (to == null) {
            throw new IllegalArgumentException("Город назначения не может быть null");
        }
        if (to.name.equals(name)) {
            throw new IllegalArgumentException("Нельзя проложить дорогу из города в него же");
        }
        if (roads.containsKey(to.name)) {
            throw new IllegalArgumentException("Дорога " + name + " -> " + to.name + " уже существует");
        }
        roads.put(to.name, to);
    }

    public boolean removeRoad(City to) {
        return to != null && roads.remove(to.name) != null;
    }

    public boolean hasRoadTo(City to) {
        return to != null && roads.containsKey(to.name);
    }

    public List<City> getRoads() {
        return new ArrayList<>(roads.values());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof City)) {
            return false;
        }
        return roads.keySet().equals(((City) obj).roads.keySet());
    }

    @Override
    public int hashCode() {
        return roads.keySet().hashCode();
    }

    @Override
    public String toString() {
        if (roads.isEmpty()) {
            return "Город " + name + " (дорог нет)";
        }
        return "Город " + name + " (дороги в: " + String.join(", ", roads.keySet()) + ")";
    }
}
