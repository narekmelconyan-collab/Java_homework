package inheritance_homework;

/** Represents a truck, which is a subclass of Car. */
public class Truck extends Car {
    /** Cargo capacity; initialized to the default value 0. */
    private int capacity = 0;

    /**
     * Creates a Truck and initializes inherited fields through super(...).
     * @param passengerCount number of passengers; must be at least 2
     * @param engineType exactly one English letter, A-Z or a-z
     */
    public Truck(int passengerCount, String engineType) {
        super(passengerCount, engineType);
    }

    /** @return the truck's cargo capacity */
    public int getCapacity() {
        return capacity;
    }

    /**
     * Sets the truck's cargo capacity.
     * @param capacity new capacity; must not be negative
     * @throws IllegalArgumentException if capacity is negative
     */
    public void setCapacity(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Capacity cannot be negative.");
        }
        this.capacity = capacity;
    }
}
