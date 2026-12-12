package fleets;

import interfaces.*;

public class RegularBoxCar extends Fleets {
    public RegularBoxCar(String plateNumber, double maxCapacityKilo) {
        super(plateNumber, maxCapacityKilo);
    }

    @Override
    public double calcOperationalCost(double distanceKilo) {
        return distanceKilo * 3000;
    }
}