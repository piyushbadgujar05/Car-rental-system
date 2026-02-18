import java.util.*;

class Car {
    private String carId;
    private String model;
    private double pricePerDay;
    private boolean isAvailable;

    public Car(String carId, String model, double pricePerDay) {
        this.carId = carId;
        this.model = model;
        this.pricePerDay = pricePerDay;
        this.isAvailable = true;
    }

    public String getCarId() { return carId; }
    public String getModel() { return model; }
    public double getPricePerDay() { return pricePerDay; }
    public boolean isAvailable() { return isAvailable; }

    public void rentCar() { isAvailable = false; }
    public void returnCar() { isAvailable = true; }
}

class Customer {
    private String customerId;
    private String name;

    public Customer(String customerId, String name) {
        this.customerId = customerId;
        this.name = name;
    }

    public String getName() { return name; }
}

class Rental {
    private Car car;
    private Customer customer;
    private int days;

    public Rental(Car car, Customer customer, int days) {
        this.car = car;
        this.customer = customer;
        this.days = days;
    }

    public double calculateTotal() {
        double total = car.getPricePerDay() * days;

        
        if (days >= 7) {
            total = total * 0.9; 
        }

        return total;
    }
}

class CarRentalSystem {
    private List<Car> cars = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    public void addCar(Car car) {
        cars.add(car);
    }

    public void displayCars() {
        System.out.println("\n🚗 Available Cars:");
        for (Car car : cars) {
            String status = car.isAvailable() ? "Available" : "Currently Rented";
            System.out.println("-----------------------------------");
            System.out.println("Car ID     : " + car.getCarId());
            System.out.println("Model      : " + car.getModel());
            System.out.println("Price/Day  : Rs. " + car.getPricePerDay());
            System.out.println("Status     : " + status);
        }
        System.out.println("-----------------------------------");
    }

    public void rentCar() {
        System.out.print("\nEnter Car ID you want to rent: ");
        String id = scanner.nextLine();

        for (Car car : cars) {
            if (car.getCarId().equalsIgnoreCase(id) && car.isAvailable()) {

                System.out.print("Enter Your Name: ");
                String name = scanner.nextLine();

                System.out.print("Enter number of rental days: ");
                int days = scanner.nextInt();
                scanner.nextLine();

                Customer customer = new Customer(UUID.randomUUID().toString(), name);
                Rental rental = new Rental(car, customer, days);

                car.rentCar();

                System.out.println("\nRental Confirmed!");
                System.out.println("Customer Name : " + customer.getName());
                System.out.println("Car Model     : " + car.getModel());
                System.out.println("Total Bill    : Rs. " + rental.calculateTotal());

                if (days >= 7) {
                    System.out.println(" You received a 10% weekly discount!");
                }

                return;
            }
        }
        System.out.println(" Sorry, the car is not available or invalid ID.");
    }

    public void returnCar() {
        System.out.print("\nEnter Car ID to return: ");
        String id = scanner.nextLine();

        for (Car car : cars) {
            if (car.getCarId().equalsIgnoreCase(id) && !car.isAvailable()) {
                car.returnCar();
                System.out.println("Car returned successfully. Thank you!");
                return;
            }
        }
        System.out.println(" Invalid Car ID or car was not rented.");
    }

    public void menu() {
        while (true) {
            System.out.println("\n===============================");
            System.out.println(" Welcome to Car Rental System");
            System.out.println("===============================");
            System.out.println("1. View Cars");
            System.out.println("2. Rent a Car");
            System.out.println("3. Return a Car");
            System.out.println("4. Exit");
            System.out.print("Select an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: displayCars(); break;
                case 2: rentCar(); break;
                case 3: returnCar(); break;
                case 4:
                    System.out.println("Thank you for using our service!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        CarRentalSystem system = new CarRentalSystem();

        system.addCar(new Car("C1", "Swift", 2000));
        system.addCar(new Car("C2", "Creta", 3000));
        system.addCar(new Car("C3", "Fortuner", 5000));

        system.menu();
    }
}
