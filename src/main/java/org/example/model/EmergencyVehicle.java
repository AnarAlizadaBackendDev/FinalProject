package org.example.model;

public class EmergencyVehicle extends Vehicle {

    public EmergencyVehicle(String licensePlate, int speed, String route) {
        super(licensePlate, "EmergencyVehicle", speed, route);
    }

    @Override
    public void move() {
        System.out.println(type + " " + licensePlate + " is moving FAST on route " + route + " (priority)");
    }
}
