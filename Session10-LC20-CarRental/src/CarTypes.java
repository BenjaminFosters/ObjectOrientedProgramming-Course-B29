class Car {
    private String brand;
    private int year;
    private String name;
    private String renter;
    private int period;

    public Car(String brand, int year, String name) {
        if (brand.isEmpty()) {
            throw new IllegalArgumentException("Brand cannot be empty");
        }
        if (year <= 1886) {
            throw new IllegalArgumentException("Year must be a positive integer and/or newer than 1886.\nBecause, that was when a car was invented.");
        }
        if (name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        this.brand = brand;
        this.year = year;
        this.name = name;
    }

    public void setRent(String renter, int period) {
        if (renter.isEmpty()) {
            throw new IllegalArgumentException("Renter cannot be empty");
        }
        if (period <= 0) {
            throw new IllegalArgumentException("Period must be 1 day or more.");
        }
        this.renter = renter;
        this.period = period;
    }

    public void removeRent() {
        this.renter = null;
        this.period = 0;
    }

    public String getBrand() {
        return brand;
    }
    public int getYear() {
        return year;
    }
    public String getName() {
        return name;
    }
    public String getRenter() {
        return renter;
    }
    public int getPeriod() {
        return period;
    }
    public int calculatePrice(int day) {
        return 0;
    }
}

class Sedan extends Car {
    public Sedan(String brand, int year, String name) {
        super(brand, year, name);
    }

    @Override
    public int calculatePrice(int day) {
        if (day <= 0) {
            throw new IllegalArgumentException("Day must be a positive integer.");
        }
        if (day == 1) {
            return 50;
        } else {
            return 50 + ((day - 1) * 30);
        }
    }
}

class SUV extends Car {
    public SUV(String brand, int year, String name) {
        super(brand, year, name);
    }

    @Override
    public int calculatePrice(int day) {
        if (day <= 0) {
            throw new IllegalArgumentException("Day must be a positive integer.");
        }
        if (day == 1) {
            return 80;
        } else {
            return 80 + ((day - 1) * 75);
        }
    }
}

class Truck extends Car {
    public Truck(String brand, int year, String name) {
        super(brand, year, name);
    }

    @Override
    public int calculatePrice(int day) {
        if (day <= 0) {
            throw new IllegalArgumentException("Day must be a positive integer.");
        }
        if (day == 1) {
            return 120;
        } else {
            return 120 + ((day - 1) * 115);
        }
    }
}