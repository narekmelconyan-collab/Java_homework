package inheritance_homework;

/** Represents a car with a passenger count and an engine type. */
public class Car {
    /** Number of passengers; must be at least 2. */
    private int passengerCount;

    /** Engine type represented by exactly one English letter. */
    private String engineType;

    /**
     * Creates a Car with the given passenger count and engine type.
     * @param passengerCount number of passengers; must be at least 2
     * @param engineType exactly one English letter, A-Z or a-z
     * @throws IllegalArgumentException if either value is invalid
     */
    public Car(int passengerCount, String engineType) {
        setPassengerCount(passengerCount);
        setEngineType(engineType);
    }

    /** @return the number of passengers */
    public int getPassengerCount() {
        return passengerCount;
    }

    /**
     * Sets the passenger count.
     * @param passengerCount new passenger count; must be at least 2
     * @throws IllegalArgumentException if passengerCount is less than 2
     */
    public void setPassengerCount(int passengerCount) {
        if (passengerCount < 2) {
            throw new IllegalArgumentException("Passenger count cannot be less than 2.");
        }
        this.passengerCount = passengerCount;
    }

    /** @return the one-letter engine type */
    public String getEngineType() {
        return engineType;
    }

    /**
     * Sets the engine type.
     * @param engineType exactly one English letter, A-Z or a-z
     * @throws IllegalArgumentException if engineType is not one English letter
     */
    public void setEngineType(String engineType) {
        if (engineType == null || !engineType.matches("[a-zA-Z]")) {
            throw new IllegalArgumentException(
                    "Engine type must be exactly one English letter (A-Z or a-z).");
        }
        this.engineType = engineType;
    }
}
