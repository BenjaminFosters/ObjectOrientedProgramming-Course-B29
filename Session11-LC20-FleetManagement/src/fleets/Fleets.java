package fleets;

public abstract class Fleets {
    protected String plateNumber;
    protected double maxCapacityKilo;

    public Fleets(String plateNumber, double maxCapacityKilo) {
        if (!plateNumber.matches("^[A-Z]{1,2} [0-9]{1,4}( [A-Z]{1,3})?$")) {
            ; // Regex pattern for plate number validation. This one is helped by Claude Sonnet 5.5.
            throw new IllegalArgumentException("""
                    Invalid Plate Format. Here's some valid one:
                    - B 1234 ABC
                    - AB 1234
                    - B 1 RI
                    Anything that follows - ^[A-Z]{1,2} [0-9]{1,4}( [A-Z]{1,3})?$ - this regex pattern is valid, use Regex101.com to test your plate number.""");
        }

        if (maxCapacityKilo < 1) {
            throw new IllegalArgumentException("Max Capacity must be greater than 0");
        }

        this.plateNumber = plateNumber;
        this.maxCapacityKilo = maxCapacityKilo;
    }

    public void infoArmada() {
        System.out.printf("Fleets [%s] - Max Capacity: %.2f kg%n", this.plateNumber, this.maxCapacityKilo);
    }

    public abstract double calcOperationalCost(double distanceKilo);
}
