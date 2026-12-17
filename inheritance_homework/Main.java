package inheritance_homework;

/** Runs examples for all three inheritance homework tasks. */
public class Main {
    /**
     * Program entry point. Runs all three task demonstrations.
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        runFirstTask();
        runSecondTask();
        runThirdTask();
    }

    /** Demonstrates overriding and calls both versions using one Child object. */
    private static void runFirstTask() {
        System.out.println("Task 1:");
        Child child = new Child();
        child.showParentMessage();
        child.showMessage();
    }

    /** Demonstrates access to hidden superclass and subclass fields. */
    private static void runSecondTask() {
        System.out.println("\nTask 2:");
        SubClass object = new SubClass();
        object.showSuperClassMessage();
        object.showSubClassMessage();
    }

    /** Demonstrates Truck inheritance, super(...), getters, and setters. */
    private static void runThirdTask() {
        System.out.println("\nTask 3:");
        Truck truck = new Truck(2, "D");

        System.out.println("Passenger count: " + truck.getPassengerCount());
        System.out.println("Engine type: " + truck.getEngineType());
        System.out.println("Default capacity: " + truck.getCapacity());

        truck.setPassengerCount(3);
        truck.setEngineType("T");
        truck.setCapacity(5000);

        System.out.println("Updated passenger count: " + truck.getPassengerCount());
        System.out.println("Updated engine type: " + truck.getEngineType());
        System.out.println("Updated capacity: " + truck.getCapacity());
    }
}
