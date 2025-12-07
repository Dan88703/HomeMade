package org.example;

import java.util.*;

public class CarRentalImpl implements CarRental {

    private final Map<String, Customer> customers = new HashMap<>();
    private final Map<String, Car> cars = new HashMap<>();
    private final Map<String, String> rentedCars = new HashMap<>(); // carId -> customerId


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
