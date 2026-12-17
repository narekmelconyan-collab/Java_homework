package system_desing;

/**
 * Represents an employee with a name and salary.
 * Demonstrates constructor overloading and constructor chaining.
 */
public class Employee {

    /** The name of the employee. */
    private String name;

    /** The salary of the employee. */
    private double salary;

    /**
     * Constructs an Employee object with a name and salary.
     *
     * @param name   the name of the employee
     * @param salary the salary of the employee
     */
    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    /**
     * Constructs an Employee object with a name only.
     * Uses this() to call the two-parameter constructor
     * and sets the default salary to 0.0.
     *
     * @param name the name of the employee
     */
    public Employee(String name) {
        this(name, 0.0);
    }

    /**
     * Prints the employee's name and salary.
     */
    public void printInfo() {
        System.out.println("Name: " + name + ", Salary: " + salary);
    }
}
