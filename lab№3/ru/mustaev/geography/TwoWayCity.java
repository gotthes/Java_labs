package ru.mustaev.geography;

public class TwoWayCity extends City {

    public TwoWayCity(String name) {
        super(name);
    }

    @Override
    public void addRoad(City to) {
        super.addRoad(to);
        if (!to.hasRoadTo(this)) {
            to.addRoad(this);
        }
    }

    @Override
    public String toString() {
        return "Двусторонний " + super.toString();
    }
}
