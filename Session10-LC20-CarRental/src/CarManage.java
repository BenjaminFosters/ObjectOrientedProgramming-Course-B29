import java.util.ArrayList;
import java.util.Scanner;

public class CarManage {
    ArrayList<Object> cars = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);

    private int chooseCarType() {
        int option = 0;
        System.out.print("""
                Choose Car Type:
                1. Sedan
                2. SUV
                3. Truck
                
                """);

        while (true) {
            System.out.print("Now, choose (1-3): ");
            option = scanner.nextInt();
            scanner.nextLine();
            if (option < 1 || option > 3) {
                System.out.println("Invalid option. Please choose a valid car type (1-3).");
            } else {
                break;
            }
        }

        return option;
    }

    public void insertCar() {
        String model = "";
        String brand = "";
        int year = 0;

        int option = chooseCarType();

        while (true) {
            System.out.print("Enter car brand: ");
            brand = scanner.nextLine();
            if (brand.isEmpty()) {
                System.out.println("Brand cannot be empty. Please enter a valid brand.");
            } else {
                break;
            }
        }

        while (true) {
            System.out.print("Enter car model: ");
            model = scanner.nextLine();
            if (model.isEmpty()) {
                System.out.println("Model cannot be empty. Please enter a valid model.");
            } else {
                break;
            }
        }

        while (true) {
            System.out.print("Enter car year: ");
            year = scanner.nextInt();
            scanner.nextLine();
            if (year <= 1886) {
                System.out.println("You know, 1886 is the year where a car was invented.");
            } else {
                break;
            }
        }

        switch (option) {
            case 1:
                cars.add(new Sedan(brand, year, model));
                break;
            case 2:
                cars.add(new SUV(brand, year, model));
                break;
            case 3:
                cars.add(new Truck(brand, year, model));
                break;
        }
    }

    public void rentCar() {
        int choice = 0;
        String renterName = "";
        int rentingDays = 0;

        if (cars.isEmpty()) {
            System.out.println("No cars. Add one, go.");
            return;
        }

        System.out.println("Available cars:");
        for (int i = 0; i < cars.size(); i++) {
            Car car = (Car) cars.get(i);
            if (car.getRenter() == null) {
                System.out.printf("%d. %s %s (%d)\n", i + 1, car.getBrand(), car.getName(), car.getYear());
            }
        }

        while (true) {
            System.out.print("Choose a car to rent (1-" + cars.size() + "): ");
            choice = scanner.nextInt();
            scanner.nextLine();
            if (choice < 1 || choice > cars.size()) {
                System.out.println("Invalid choice. Please choose a valid car number.");
            } else {
                break;
            }
        }

        Car selectedCar = (Car) cars.get(choice - 1);
        if (selectedCar.getRenter() != null) {
            System.out.println("This car is already rented.");
            return;
        }

        while (true) {
            System.out.print("Enter renter's name: ");
            renterName = scanner.nextLine();
            if (renterName.isEmpty()) {
                System.out.println("Renter's name cannot be empty. Please enter a valid name.");
            } else {
                break;
            }
        }

        while (true) {
            System.out.print("Enter the number of days to rent: ");
            rentingDays = scanner.nextInt();
            scanner.nextLine();
            if (rentingDays <= 0) {
                System.out.println("Days must be a positive integer. Please enter a valid number of days.");
            } else {
                break;
            }
        }

        while (true) {
            System.out.print("The total price is: " + selectedCar.calculatePrice(rentingDays) + ". Confirm rental? (yes/no): ");
            String confirmation = scanner.nextLine().trim().toLowerCase();
            if (confirmation.equals("yes")) {
                break;
            } else if (confirmation.equals("no")) {
                System.out.println("Rental cancelled.");
                return;
            } else {
                System.out.println("Invalid input. Please enter 'yes' or 'no'.");
            }
        }

        selectedCar.setRent(renterName, rentingDays);

        System.out.println("Car rented successfully to " + renterName + ".");
    }

    public void returnCar() {
        int choice = 0;

        if (cars.isEmpty()) {
            System.out.println("No cars. Add one, go.");
            return;
        }

        System.out.println("Rented cars:");
        for (int i = 0; i < cars.size(); i++) {
            Car car = (Car) cars.get(i);
            if (car.getRenter() != null) {
                System.out.printf("%d. %s %s (%d) - Rented by: %s for %d days\n", i + 1, car.getBrand(), car.getName(), car.getYear(), car.getRenter(), car.getPeriod());
            }
        }

        while (true) {
            System.out.print("Choose a car to return (1-" + cars.size() + "): ");
            choice = scanner.nextInt();
            scanner.nextLine();
            if (choice < 1 || choice > cars.size()) {
                System.out.println("Invalid choice. Please choose a valid car number.");
            } else {
                break;
            }
        }

        Car selectedCar = (Car) cars.get(choice - 1);
        if (selectedCar.getRenter() == null) {
            System.out.println("This car is not currently rented.");
            return;
        }

        selectedCar.removeRent();
        System.out.println("Car returned successfully.");
    }

    public void removeCar() {
        int choice = 0;

        if (cars.isEmpty()) {
            System.out.println("No cars. Add one, go.");
            return;
        }

        System.out.println("Available cars:");
        for (int i = 0; i < cars.size(); i++) {
            Car car = (Car) cars.get(i);
            System.out.printf("%d. %s %s (%d)\n", i + 1, car.getBrand(), car.getName(), car.getYear());
        }

        while (true) {
            System.out.print("Choose a car to remove (1-" + cars.size() + "): ");
            choice = scanner.nextInt();
            scanner.nextLine();
            if (choice < 1 || choice > cars.size()) {
                System.out.println("Invalid choice. Please choose a valid car number.");
            } else {
                break;
            }
        }

        Car selectedCar = (Car) cars.get(choice - 1);
        if (selectedCar.getRenter() != null) {
            System.out.println("This car is currently rented and can't be removed.");
            return;
        }

        cars.remove(choice - 1);
        System.out.println("Car removed successfully.");
    }
}
