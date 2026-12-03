import java.util.Scanner;

class Main {
    private static int menu() {
        System.out.print("""
                Welcome to Car Rental System
                1. Insert Car
                2. Rent Car
                3. Return Car
                4. Remove Car
                5. Exit
                """);
        Scanner scanner = new Scanner(System.in);
        int option = 0;
        while (true) {
            System.out.print("Now, choose (1-5): ");
            option = scanner.nextInt();
            scanner.nextLine();
            if (option < 1 || option > 5) {
                System.out.println("Anything but 1-5. Do it again, go.");
            } else {
                break;
            }
        }
        return option;
    }

    public static void main(String[] args) {
        CarManage management = new CarManage();
        int option = 0;
        while (true) {
            option = menu();
            switch (option) {
                case 1:
                    management.insertCar();
                    break;

                case 2:
                    management.rentCar();
                    break;

                case 3:
                    management.returnCar();
                    break;

                case 4:
                    management.removeCar();
                    break;

                case 5:
                    System.out.println("Goodbye. Now, touch grass.");
                    return;
            }

            System.out.println();
        }
    }
}