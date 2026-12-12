package fleets;

import interfaces.*;

public class ColdCargo extends Fleets implements GPSTrack, CargoCooler {
    public ColdCargo(String plateNumber, double maxCapacityKilo) {
        super(plateNumber, maxCapacityKilo);
    }

    @Override
    public double calcOperationalCost(double distanceKilo) {
        return (distanceKilo * 5000) + 100000;
    }

    @Override
    public void setTemperature(int temperature) {
        if (temperature > MAX_TEMP) {
            System.out.println("WARNING: Temperature exceeds the safe limit for cargo.");
        }
        System.out.println("Cargo temperature set to: " + temperature + " DegC");
    }

    @Override
    public String getCoordinate() {
        return "-7.2575, 112.7521 (Intercity through Highway)";
    }
}