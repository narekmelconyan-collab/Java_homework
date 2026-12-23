public class Motorcycle extends Vehicle {

    private int engineCapacity;

    public Motorcycle(int id, String brand, String model, double pricePerDay, int engineCapacity) {
        super(id, brand, model, pricePerDay);
        this.engineCapacity = engineCapacity;
    }

    public int getEngineCapacity() {
        return engineCapacity;
    }

    public void setEngineCapacity(int engineCapacity) {
        this.engineCapacity = engineCapacity;
    }

    @Override
    public String getVehicleDetails() {
        return "Brand: " + getBrand() +
                ", Model: " + getModel() +
                ", Status: " + getStatus() +
                ", Engine Capacity: " + engineCapacity + " cc";
    }

    @Override
    public double calculateRentalPrice(int days) {
        // TODO:
        // Calculate rental price for a motorcycle.
        // Apply a 10% discount.
        return 0;
    }

    @Override
    public double calculateRentalPrice(int days) {
        double totalPrice = getPricePerDay() * days;
        return totalPrice * 0.90;
    }

    @Override
    public void returnVehicle() {
        setStatus(VehicleStatus.AVAILABLE);
    }
}

