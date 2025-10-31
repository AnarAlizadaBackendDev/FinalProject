package org.example.management;

import org.example.exception.AccidentException;
import org.example.model.Bus;
import org.example.model.Car;
import org.example.model.EmergencyVehicle;
import org.example.model.Truck;
import org.example.service.Road;
import org.example.service.TrafficSignal;
import org.example.service.TrafficSystem;

public class SmartCityTrafficSystem {

    public static int tryCount = 3;
    public static int speed;

    public static void main(String[] args) throws AccidentException {

        if(speed > 100) {//0
            while (tryCount != 0) {
                tryCount--;
                throw new AccidentException("qeza");
            }
            System.out.println("you have reached your limit");
            System.exit(0);
        }


        TrafficSystem system = new TrafficSystem();

        // Add roads
        Road mainStreet = new Road("Main Street", 3);
        Road secondAve = new Road("Second Avenue", 2);
        system.addRoad(mainStreet);
        system.addRoad(secondAve);

        // Add vehicles
        system.addVehicle(new Car("ABC123", 60, "Main Street"));
        system.addVehicle(new Bus("BUS001", 50, "Main Street", 40));
        system.addVehicle(new Truck("TRK789", 40, "Second Avenue", 10));
        system.addVehicle(new EmergencyVehicle("EMS100", 80, "Second Avenue"));

        // Add traffic signals
        system.addSignal(new TrafficSignal("Main Street & Second Avenue"));

        // Simulate congestion
        mainStreet.increaseCongestion(80);
        secondAve.increaseCongestion(30);

        // Simulate traffic
        system.simulateTraffic();

        // Generate traffic report
        system.generateReport();
    }
}
