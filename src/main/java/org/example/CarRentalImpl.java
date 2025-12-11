package org.example;

import java.util.*;

public class CarRentalImpl implements CarRental {

    private final Map<String, Customer> customers = new HashMap<>();
    private final Map<String, Car> cars = new HashMap<>();
    private final Map<String, String> rentedCars = new HashMap<>();

    public static void main(String[] args) {
        CarRentalImpl rental = new CarRentalImpl();

        String customer1 = rental.addCustomer("Ivan", "Petrov", "DL12345");
        String customer2 = rental.addCustomer("Anna", "Sidorova", "DL54321");

        System.out.println("Customers added:");
        System.out.println(customer1);
        System.out.println(customer2);

        String car1 = rental.addCar("Toyota", "Camry", "A123BC");
        String car2 = rental.addCar("BMW", "X5", "B777BB");

        System.out.println("\nCars added:");
        System.out.println(car1);
        System.out.println(car2);

        System.out.println("\nRenting car1 to customer1...");
        rental.rentCar(car1, customer1);

        try {
            rental.rentCar(car1, customer2);
        } catch (Exception e) {
            System.out.println("Expected error: " + e.getMessage());
        }

        System.out.println("\nReturning car1...");
        rental.returnCar(car1);

        try {
            rental.returnCar(car1);
        } catch (Exception e) {
            System.out.println("Expected error: " + e.getMessage());
        }

        System.out.println("\nTest completed.");
    }

    private static class Customer {
        String firstName, lastName, license;
        Customer(String firstName, String lastName, String license) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.license = license;
        }
    }

    private static class Car {
        String brand, model, registration;
        Car(String brand, String model, String registration) {
            this.brand = brand;
            this.model = model;
            this.registration = registration;
        }
    }

    @Override
    public String addCustomer(String firstName, String lastName, String driverLicenseNumber) {
        String id = UUID.randomUUID().toString();
        customers.put(id, new Customer(firstName, lastName, driverLicenseNumber));
        return id;
    }

    @Override
    public void removeCustomer(String customerId) {
        if (!customers.containsKey(customerId)) {
            throw new IllegalArgumentException("Customer not found");
        }
        customers.remove(customerId);
    }

    @Override
    public String addCar(String brand, String model, String registrationNumber) {
        String id = UUID.randomUUID().toString();
        cars.put(id, new Car(brand, model, registrationNumber));
        return id;
    }

    @Override
    public void removeCar(String carId) {
        if (!cars.containsKey(carId)) {
            throw new IllegalArgumentException("Car not found");
        }
        cars.remove(carId);
        rentedCars.remove(carId);
    }

    @Override
    public void rentCar(String carId, String customerId) {
        if (!cars.containsKey(carId)) throw new IllegalArgumentException("Car not found");
        if (!customers.containsKey(customerId)) throw new IllegalArgumentException("Customer not found");
        if (rentedCars.containsKey(carId)) throw new IllegalStateException("Car already rented");
        rentedCars.put(carId, customerId);
    }

    @Override
    public void returnCar(String carId) {
        if (!rentedCars.containsKey(carId)) throw new IllegalStateException("Car not rented");
        rentedCars.remove(carId);
    }
}
