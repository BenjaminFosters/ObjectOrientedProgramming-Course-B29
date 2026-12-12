package fleets;

import interfaces.*;

public class CourierMotorbike extends Fleets implements GPSTrack {
    public CourierMotorbike(String plateNumber, double maxCapacityKilo) {
        super(plateNumber, maxCapacityKilo);
    }

    @Override
    public double calcOperationalCost(double distanceKilo) {
        return distanceKilo * 1500;
    }

    @Override
    public String getCoordinate() {
        return "-7.9666, 112.6326 (In-City Area)";
    }
}