
package system_desing;

/**
 * Main class for demonstrating the three OOP homework tasks:
 * Book and Library, Student and Course, and Employee.
 */
public class Main {

    /**
     * Main method of the program.
     * Calls all three task methods.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        runBookLibraryExample();
        runStudentCourseExample();
        runEmployeeExample();
    }

    /**
     * Demonstrates the Book and Library classes.
     * Creates five Book objects, creates two libraries,
     * adds three books to each library, and displays their books.
     */
    private static void runBookLibraryExample() {
        System.out.println("Task 1");

        // Create five Book objects
        Book book1 = new Book("The Little Prince", "Antoine de Saint-Exupery", 4500);
        Book book2 = new Book("1984", "George Orwell", 5200);
        Book book3 = new Book("The Hobbit", "J. R. R. Tolkien", 6000);
        Book book4 = new Book("Animal Farm", "George Orwell", 4000);
        Book book5 = new Book("The Alchemist", "Paulo Coelho", 4800);

        // Create two libraries
        Library library1 = new Library("Central Library");
        Library library2 = new Library("University Library");

        // Add three books to the first library
        library1.addBook(book1);
        library1.addBook(book2);
        library1.addBook(book3);

        // Add three books to the second library
        library2.addBook(book4);
        library2.addBook(book5);
        library2.addBook(book1);

        // Display books in both libraries
        library1.showBooks();
        library2.showBooks();
    }

    /**
     * Demonstrates the Student and Course classes.
     * Creates six students and two courses.
     * Enrolls students in the courses and checks
     * that duplicate student IDs are not accepted.
     */
    private static void runStudentCourseExample() {
        System.out.println("\nTask 2");

        // Create six Student objects
        Student s1 = new Student("Ani", 101);
        Student s2 = new Student("Aram", 102);
        Student s3 = new Student("Mariam", 103);
        Student s4 = new Student("David", 104);
        Student s5 = new Student("Narek", 105);
        Student s6 = new Student("Anna", 106);

        // Create two courses
        Course javaCourse = new Course("Java Programming", 4);
        Course mathCourse = new Course("Mathematics", 4);

        // Enroll students in Java Programming
        s1.enroll(javaCourse);
        s2.enroll(javaCourse);
        s3.enroll(javaCourse);

        // Enroll students in Mathematics
        s3.enroll(mathCourse);
        s4.enroll(mathCourse);
        s5.enroll(mathCourse);
        s6.enroll(mathCourse);

        // Test duplicate ID restriction
        Student duplicateIdStudent =
                new Student("Another Student", 101);

        duplicateIdStudent.enroll(javaCourse);

        // Display enrolled students
        javaCourse.showStudents();
        mathCourse.showStudents();
    }

    /**
     * Demonstrates constructor overloading and constructor chaining.
     * Creates two Employee objects using different constructors.
     * The second constructor calls the first one using this().
     */
    private static void runEmployeeExample() {
        System.out.println("\nTask 3");

        // Constructor with name and salary
        Employee employee1 = new Employee("Arman", 250000);

        // Constructor with name only
        Employee employee2 = new Employee("Mane");

        // Display employee information
        employee1.printInfo();
        employee2.printInfo();
    }
}
