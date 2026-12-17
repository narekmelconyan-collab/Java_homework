
package system_desing;

/**
 * Represents a student with a name and an ID.
 * A student can enroll in a course.
 */
public class Student {

    /** The name of the student. */
    private String name;

    /** The unique ID of the student. */
    private int id;

    /**
     * Constructs a new Student object.
     *
     * @param name the name of the student
     * @param id the ID of the student
     */
    public Student(String name, int id) {
        this.name = name;
        this.id = id;
    }

    /**
     * Returns the name of the student.
     *
     * @return the student's name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the ID of the student.
     *
     * @return the student's ID
     */
    public int getId() {
        return id;
    }

    /**
     * Enrolls this student in the specified course.
     * If the course is null, the student cannot enroll.
     *
     * @param course the course in which the student wants to enroll
     */
    public void enroll(Course course) {
        if (course == null) {
            System.out.println("Course does not exist.");
            return;
        }

        course.addStudent(this);
    }

    /**
     * Returns a string representation of the student.
     *
     * @return the student's name and ID
     */
    @Override
    public String toString() {
        return "Name: " + name + ", ID: " + id;
    }
}
