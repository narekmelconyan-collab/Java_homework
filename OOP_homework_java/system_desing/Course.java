
package system_desing;

/**
 * Represents a course that stores enrolled students.
 * Each course has a name, a maximum capacity,
 * and an array of Student objects.
 */
public class Course {

    /** The name of the course. */
    private String courseName;

    /** The maximum number of students allowed in the course. */
    private int capacity;

    /** An array that stores enrolled students. */
    private Student[] students;

    /** The current number of enrolled students. */
    private int studentCount;

    /**
     * Constructs a new Course object.
     * If the given capacity is negative, it is set to zero.
     *
     * @param courseName the name of the course
     * @param capacity the maximum number of students
     */
    public Course(String courseName, int capacity) {
        this.courseName = courseName;
        this.capacity = Math.max(0, capacity);
        this.students = new Student[this.capacity];
        this.studentCount = 0;
    }

    /**
     * Returns the name of the course.
     *
     * @return the course name
     */
    public String getCourseName() {
        return courseName;
    }

    /**
     * Returns the maximum capacity of the course.
     *
     * @return the course capacity
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * Adds a student to the course.
     * A student cannot be added if another student
     * with the same ID is already enrolled or if
     * the course has reached its maximum capacity.
     *
     * @param student the student to enroll
     */
    void addStudent(Student student) {
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getId() == student.getId()) {
                System.out.println(student.getName()
                        + " was not enrolled in " + courseName
                        + ": this ID is already registered.");
                return;
            }
        }

        if (studentCount >= capacity) {
            System.out.println(student.getName()
                    + " was not enrolled in " + courseName
                    + ": the course is full.");
            return;
        }

        students[studentCount] = student;
        studentCount++;

        System.out.println(student.getName()
                + " enrolled in " + courseName + ".");
    }

    /**
     * Displays all students enrolled in the course.
     * If there are no enrolled students, displays
     * an appropriate message.
     */
    public void showStudents() {
        System.out.println("\nCourse: " + courseName);
        System.out.println("Students:");

        if (studentCount == 0) {
            System.out.println("No students enrolled.");
            return;
        }

        for (int i = 0; i < studentCount; i++) {
            System.out.println((i + 1) + ". " + students[i]);
        }
    }
}
