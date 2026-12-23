import java.util.ArrayList;

public class RentalService {

    private final ArrayList<Vehicle> vehicles = new ArrayList<>();
    private final ArrayList<Customer> customers = new ArrayList<>();
    private final ArrayList<Rental> rentals = new ArrayList<>();

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public Vehicle findVehicleById(int id) {
        for (Vehicle vehicle : vehicles) {
            if (vehicle.getId() == id) {
                return vehicle;
            }
        }
        return null;
    }

    public Customer findCustomerById(int id) {
        for (Customer customer : customers) {
            if (customer.getId() == id) {
                return customer;
            }
        }
        return null;
    }

    public ArrayList<Vehicle> getAvailableVehicles() {
        ArrayList<Vehicle> availableVehicles = new ArrayList<>();

        for (Vehicle vehicle : vehicles) {
            if (vehicle.getStatus() == VehicleStatus.AVAILABLE) {
                availableVehicles.add(vehicle);
            }
        }

        return availableVehicles;
    }

    public Rental rentVehicle(int customerId, int vehicleId, int days) {

        Customer customer = findCustomerById(customerId);
        Vehicle vehicle = findVehicleById(vehicleId);

        if (customer == null || vehicle == null || days <= 0) {
            return null;
        }

        if (vehicle.getStatus() != VehicleStatus.AVAILABLE) {
            return null;
        }

        double price = vehicle.calculateRentalPrice(days);

        vehicle.rent();

        Rental rental = new Rental(
                rentals.size() + 1,
                customer,
                vehicle,
                days,
                price
        );

        rentals.add(rental);

        return rental;
    }

    public boolean returnVehicle(int vehicleId) {
        Vehicle vehicle = findVehicleById(vehicleId);

        if (vehicle == null || vehicle.getStatus() != VehicleStatus.RENTED) {
            return false;
        }

        vehicle.returnVehicle();

        return true;
    }
    public ArrayList<Rental> findRentalsByCustomer(int customerId) {
        ArrayList<Rental> customerRentals = new ArrayList<>();

        for (Rental rental : rentals) {
            if (rental.getCustomer().getId() == customerId) {
                customerRentals.add(rental);
            }
        }

        return customerRentals;
    }

    public double calculateTotalRevenue() {
        double total = 0;

        for (Rental rental : rentals) {
            total += rental.getTotalPrice();
        }

        return total;
    }

    public void printVehicleInformation() {
        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getVehicleDetails());
        }
    }
}

