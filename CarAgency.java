import java.util.ArrayList;
// use for take input from user
import java.util.Scanner;

// Class representing a Car
class Car {
    String model;
    double price;
    boolean availableForRent;

    public Car(String model, double price) {
        this.model = model;
        this.price = price;
        this.availableForRent = true;
    }

    public void displayCarInfo() {
        System.out.println("Model: " + model);
        System.out.println("Price: $" + price);
        System.out.println("Available for Rent: " + (availableForRent ? "Yes" : "No"));
    }

    public void rentCar() {
        if (availableForRent) {
            System.out.println("Renting the " + model + " for $" + price);
            availableForRent = false;
        } else {
            System.out.println("Sorry, the " + model + " is not available for rent.");
        }
    }

    public void buyCar() {
        System.out.println("Buying the " + model + " for $" + price);
        availableForRent = false;
    }
}

// Class representing a Person
class Person {
    String name;

    public Person(String name) {
        this.name = name;
    }
}

// Class representing an Employee
class Employee extends Person {
    int employeeID;

    public Employee(String name, int employeeID) {
        super(name);
        this.employeeID = employeeID;
    }
}

// Class representing a Customer
class Customer extends Person {
    int customerID;

    public Customer(String name, int customerID) {
        super(name);
        this.customerID = customerID;
    }
}

// Class representing the CarAgency system
public class CarAgency {
    ArrayList<Car> cars;
    ArrayList<Employee> employees;
    ArrayList<Customer> customers;

    public CarAgency() {
        cars = new ArrayList<>();
        employees = new ArrayList<>();
        customers = new ArrayList<>();
    }

    // Methods for adding cars, employees, and customers

    // Additional methods for buying/renting cars, handling exceptions, etc.
    public void buyOrRentCar(int carIndex) {
        Car selectedCar = cars.get(carIndex);
        selectedCar.displayCarInfo();

        Scanner scanner = new Scanner(System.in);
        System.out.println("Choose an option:");
        System.out.println("1. Rent this car");
        System.out.println("2. Buy this car");
        System.out.println("3. Go back to the main menu");
        int option = scanner.nextInt();

        switch (option) {
            case 1:
                selectedCar.rentCar();
                break;
            case 2:
                selectedCar.buyCar();
                break;
            case 3:
                break;
            default:
                System.out.println("Invalid option");
        }
    }


    public static void main(String[] args) {
        CarAgency carAgency = new CarAgency();
        carAgency.cars.add(new Car("Sedan", 25000.0));
        carAgency.cars.add(new Car("SUV", 35000.0));
        carAgency.employees.add(new Employee("John", 101));
        carAgency.customers.add(new Customer("Alice", 201));

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("Welcome to the Car Agency!");
            System.out.println("Choose an option:");
            System.out.println("1. Display Cars");
            System.out.println("2. Buy/Rent a Car");
            System.out.println("3. Exit");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    // Display available cars
                    for (int i = 0; i < carAgency.cars.size(); i++) {
                        System.out.println("Car " + (i + 1));
                        carAgency.cars.get(i).displayCarInfo();
                        System.out.println("-------------------------");
                    }
                    break;

                case 2:
                    // Buy/Rent a car
                    System.out.println("Enter the car number you want to buy/rent:");
                    int carIndex = scanner.nextInt();
                    if (carIndex >= 1 && carIndex <= carAgency.cars.size()) {
                        carAgency.buyOrRentCar(carIndex - 1);
                    } else {
                        System.out.println("Invalid car number");
                    }
                    break;

                case 3:
                    System.out.println("Exiting the Car Agency. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 3);

        scanner.close();
    }
}
