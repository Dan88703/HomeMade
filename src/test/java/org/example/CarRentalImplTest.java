package org.example;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class CarRentalImplTest {

    private CarRentalImpl carRental;

    @BeforeEach
    void setUp() {
        carRental = new CarRentalImpl();
    }

    @Test
    void addCustomer() {
        String customerId = carRental.addCustomer("John", "Doe", "DL12345");
        assertNotNull(customerId, "Customer ID should not be null");
    }

    @Test
    void removeCustomer() throws CarRentalImpl.CustomerNotFoundException {
        String customerId = carRental.addCustomer("Jane", "Smith", "DL67890");
        carRental.removeCustomer(customerId);
        // Assuming getCustomer returns null if customer not found
        assertThrows(IllegalArgumentException.class, () -> carRental.removeCustomer(customerId));
    }

    @Test
    void addCar() {
        String carId = carRental.addCar("Toyota", "Corolla", "ABC123");
        assertNotNull(carId, "Car ID should not be null");
    }

    @Test
    void removeCar() throws CarRentalImpl.CarNotFoundException {
        String carId = carRental.addCar("Honda", "Civic", "XYZ789");
        carRental.removeCar(carId);
        assertThrows(IllegalArgumentException.class, () -> carRental.removeCar(carId));
    }

    @Test
    void rentCar() throws CarRentalImpl.CarNotFoundException, CarRentalImpl.CustomerNotFoundException, CarRentalImpl.CarRentalException {
        String customerId = carRental.addCustomer("Alice", "Brown", "DL55555");
        String carId = carRental.addCar("Ford", "Focus", "FO1234");

        carRental.rentCar(carId, customerId);
        // Assuming rentCar will throw exception if the car is already rented
        assertThrows(IllegalStateException.class, () -> carRental.rentCar(carId, customerId));
    }

    @Test
    void returnCar() throws CarRentalImpl.CarNotFoundException, CarRentalImpl.CustomerNotFoundException, CarRentalImpl.CarRentalException {
        String customerId = carRental.addCustomer("Bob", "White", "DL99999");
        String carId = carRental.addCar("BMW", "X3", "BMWX3");

        carRental.rentCar(carId, customerId);
        carRental.returnCar(carId);

        // Now it should be rentable again
        assertDoesNotThrow(() -> carRental.rentCar(carId, customerId));
    }
}
