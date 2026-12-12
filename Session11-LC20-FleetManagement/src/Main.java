import java.util.ArrayList;

import fleets.*;
import interfaces.*;

public class Main {
    public static void main(String[] args) {
        ArrayList<Fleets> vehicles = new ArrayList<>();
        vehicles.add(new CourierMotorbike("N 1234 AB", 50));
        vehicles.add(new ColdCargo("N 8899 CD", 400));
        vehicles.add(new RegularBoxCar("N 5566 EF", 1200));

        for (Fleets vehicle : vehicles) {
            vehicle.infoArmada();
            System.out.println("Operational Cost for 100km: " + vehicle.calcOperationalCost(100.0));

            if (vehicle instanceof CourierMotorbike || vehicle instanceof ColdCargo) {
                ((GPSTrack) vehicle).showSignalStatus();
                ((GPSTrack) vehicle).getCoordinate();
            }

            if (vehicle instanceof ColdCargo) {
                ((ColdCargo) vehicle).setTemperature(8);
                ((ColdCargo) vehicle).setTemperature(-2);
            }

            System.out.println("\n=== NEXT FLEET ===\n");
        }
    }
}