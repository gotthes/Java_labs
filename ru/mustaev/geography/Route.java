package ru.mustaev.geography;

import java.util.ArrayDeque;
import java.util.IdentityHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;


public class Route {

    private City start;
    private City end;

    public Route(City start, City end) {
        setStart(start);
        setEnd(end);
    }

    public City getStart() {
        return start;
    }

    public City getEnd() {
        return end;
    }

    public void setStart(City start) {
        if (start == null) {
            throw new IllegalArgumentException("Город начала маршрута не может быть null");
        }
        this.start = start;
    }

    public void setEnd(City end) {
        if (end == null) {
            throw new IllegalArgumentException("Город конца маршрута не может быть null");
        }
        this.end = end;
    }

    public City[] getCities() {
        Map<City, City> previous = new IdentityHashMap<>();
        Queue<City> queue = new ArrayDeque<>();
        previous.put(start, null);
        queue.add(start);

        while (!queue.isEmpty()) {
            City current = queue.poll();
            if (current == end) {
                LinkedList<City> path = new LinkedList<>();
                for (City city = end; city != null; city = previous.get(city)) {
                    path.addFirst(city);
                }
                return path.toArray(new City[0]);
            }
            for (City next : current.getRoads()) {
                if (!previous.containsKey(next)) {
                    previous.put(next, current);
                    queue.add(next);
                }
            }
        }
        return new City[0];
    }

    @Override
    public String toString() {
        City[] cities = getCities();
        if (cities.length == 0) {
            return "путь из " + start.getName() + " в " + end.getName() + " не найден";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < cities.length; i++) {
            if (i > 0) {
                sb.append(" -> ");
            }
            sb.append(cities[i].getName());
        }
        return sb.toString();
    }
}
