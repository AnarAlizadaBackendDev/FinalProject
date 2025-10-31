package org.example.service;

import org.example.exception.AccidentException;
import org.example.model.EmergencyVehicle;
import org.example.model.Vehicle;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class TrafficSystem {
    private List<Vehicle> vehicles;
    private List<Road> roads;
    private List<TrafficSignal> signals;
    private Random random;

    public TrafficSystem() {
        vehicles = new ArrayList<>();
        roads = new ArrayList<>();
        signals = new ArrayList<>();
        random = new Random();
    }

    public void addVehicle(Vehicle v) {
        vehicles.add(v);
        System.out.println(v.getType() + " " + v.getLicensePlate() + " added to the system.");
    }

    public void addRoad(Road r) {
        roads.add(r);
        System.out.println("Road " + r.getName() + " added to the system.");
    }

    public void addSignal(TrafficSignal s) {
        signals.add(s);
        System.out.println("Traffic signal at " + s.getColor() + " added.");
    }

    public void simulateTraffic() {
        System.out.println("\n--- Simulating Traffic ---");
        for (Vehicle v : vehicles) {
            try {
                // Random chance of accident
                if (random.nextInt(100) < 5) {
                    throw new AccidentException("Accident on route " + v.route + " for vehicle " + v.getLicensePlate());
                }
                // Slow down cars if road is congested
                for (Road r : roads) {
                    if (v.route.equalsIgnoreCase(r.getName()) && r.getCongestionLevel() > 70 && !(v instanceof EmergencyVehicle)) {
                        v.speed -= 10;
                        if (v.speed < 0) v.speed = 0;
                        System.out.println(v.getType() + " " + v.getLicensePlate() + " slowed due to congestion on " + r.getName());
                    }
                }
                v.move();
            } catch (AccidentException e) {
                System.out.println("ALERT: " + e.getMessage());
            }
        }
    }

    public void generateReport() {
        StringBuilder report = new StringBuilder();
        report.append("\n--- Traffic Report ---\n");
        for (Road r : roads) {
            report.append("Road: ").append(r.getName())
                    .append(", Congestion: ").append(r.getCongestionLevel()).append("%\n");
        }
        for (Vehicle v : vehicles) {
            report.append("Vehicle: ").append(v.getType()).append(" ").append(v.getLicensePlate()).append("\n");
        }
        System.out.println(report);
    }
}
