package org.example.model;

public class Truck extends Vehicle {

    private int loadCapacity;

    public Truck(String licensePlate, int speed, String route, int loadCapacity) {
        super(licensePlate, "Truck", speed, route);
        this.loadCapacity = loadCapacity;
    }

    @Override
    public void move() {
        System.out.println(type + " " + licensePlate + " carrying " + loadCapacity + " tons is moving at speed " + speed);
    }
}
