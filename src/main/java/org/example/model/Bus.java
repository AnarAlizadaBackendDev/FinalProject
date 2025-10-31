package org.example.model;

public class Bus extends Vehicle {

    private int passengerCapacity;

    public Bus(String licensePlate, int speed, String route, int passengerCapacity) {
        super(licensePlate, "Bus", speed, route);
        this.passengerCapacity = passengerCapacity;
    }

    @Override
    public void move() {
        System.out.println(type + " " + licensePlate + " with " + passengerCapacity + " passengers is moving at speed " + speed);
    }
}
