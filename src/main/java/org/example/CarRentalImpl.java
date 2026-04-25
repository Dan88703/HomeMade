package org.example;

import java.util.*;

public class CarRentalImpl implements CarRental {

    private final Map<String, Customer> customers = new HashMap<>();
    private final Map<String, Car> cars = new HashMap<>();
    private final Map<String, String> rentedCars = new HashMap<>();

    // ===== CHECKED EXCEPTIONS =====
    static class CustomerNotFoundException extends Exception {
        public CustomerNotFoundException(String message) {
            super(message);
        }
    }

    static class CarNotFoundException extends Exception {
        public CarNotFoundException(String message) {
            super(message);
        }
    }

    static class CarRentalException extends Exception {
        public CarRentalException(String message) {
            super(message);
        }
    }

    public static void main(String[] args) {
        CarRentalImpl rental = new CarRentalImpl();

        String customer1 = rental.addCustomer("Ivan", "Petrov", "DL12345");
        String customer2 = rental.addCustomer("Anna", "Sidorova", "DL54321");

        String car1 = rental.addCar("Toyota", "Camry", "A123BC");
        String car2 = rental.addCar("BMW", "X5", "B777BB");

        System.out.println("Renting car1 to customer1...");
        try {
            rental.rentCar(car1, customer1);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            rental.rentCar(car1, customer2);
        } catch (Exception e) {
            System.out.println("Expected error: " + e.getMessage());
        }

        System.out.println("Returning car1...");
        try {
            rental.returnCar(car1);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            rental.returnCar(car1);
        } catch (Exception e) {
            System.out.println("Expected error: " + e.getMessage());
        }

        System.out.println("Test completed.");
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
    public void removeCustomer(String customerId) throws CustomerNotFoundException {
        if (!customers.containsKey(customerId)) {
            throw new CustomerNotFoundException("Customer not found: " + customerId);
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
    public void removeCar(String carId) throws CarNotFoundException {
        if (!cars.containsKey(carId)) {
            throw new CarNotFoundException("Car not found: " + carId);
        }
        cars.remove(carId);
        rentedCars.remove(carId);
    }

    @Override
    public void rentCar(String carId, String customerId)
            throws CarNotFoundException, CustomerNotFoundException, CarRentalException {

        if (!cars.containsKey(carId)) {
            throw new CarNotFoundException("Car not found: " + carId);
        }

        if (!customers.containsKey(customerId)) {
            throw new CustomerNotFoundException("Customer not found: " + customerId);
        }

        if (rentedCars.containsKey(carId)) {
            throw new CarRentalException("Car already rented: " + carId);
        }

        rentedCars.put(carId, customerId);
    }

    @Override
    public void returnCar(String carId) throws CarRentalException {
        if (!rentedCars.containsKey(carId)) {
            throw new CarRentalException("Car is not rented: " + carId);
        }
        rentedCars.remove(carId);
    }
}