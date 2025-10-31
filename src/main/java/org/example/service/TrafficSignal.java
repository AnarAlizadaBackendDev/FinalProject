package org.example.service;

public class TrafficSignal {
    private String location;
    private String color; // red, yellow, green

    public TrafficSignal(String location) {
        this.location = location;
        this.color = "red";
    }

    public void changeColor(String color) {
        this.color = color;
        System.out.println("Traffic signal at " + location + " is now " + color.toUpperCase());
    }

    public String getColor() {
        return color;
    }
}
