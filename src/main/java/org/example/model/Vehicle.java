package org.example.model;

public class Vehicle {
    public String licensePlate;
    public String type;
    public int speed;
    public String route;

    public Vehicle(String licensePlate, String type, int speed, String route) {
        this.licensePlate = licensePlate;
        this.type = type;
        this.speed = speed;
        this.route = route;
    }

    public void move() {
        System.out.println(type + " " + licensePlate + " is moving at speed " + speed + " on route " + route);
    }

    public String getType() {
        return type;
    }

    public String getLicensePlate() {
        return licensePlate;
    }
}
