
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.regex.Pattern;

public class exeption_homework {

    static Scanner scanner = new Scanner(System.in);

    // 1. Reciprocal of a number
    public static void task1() {
        try {
            System.out.print("Enter an integer: ");
            int number = scanner.nextInt();

            if (number == 0) {
                throw new ArithmeticException("Cannot divide by zero!");
            }

            System.out.println("Reciprocal: " + (1.0 / number));

        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter an integer.");
            scanner.nextLine();
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 2. Sum of array elements
    public static void task2() {
        try {
            System.out.print("Enter array size: ");
            int n = scanner.nextInt();

            if (n < 0) {
                throw new IllegalArgumentException("Array size cannot be negative.");
            }

            int[] arr = new int[n];
            int sum = 0;

            System.out.println("Enter array elements:");

            for (int i = 0; i < n; i++) {
                arr[i] = scanner.nextInt();
                sum += arr[i];
            }

            System.out.println("Sum: " + sum);

        } catch (InputMismatchException e) {
            System.out.println("Error: Only integers are allowed.");
            scanner.nextLine();
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 3. Division of two numbers
    public static void task3() {
        try {
            System.out.print("Enter first number: ");
            double a = scanner.nextDouble();

            System.out.print("Enter second number: ");
            double b = scanner.nextDouble();

            if (b == 0) {
                throw new ArithmeticException("Division by zero is not allowed.");
            }

            System.out.println("Result: " + (a / b));

        } catch (InputMismatchException e) {
            System.out.println("Error: Enter valid numbers.");
            scanner.nextLine();
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 4. Read file contents
    public static void task4() {
        try {
            scanner.nextLine();

            System.out.print("Enter file name: ");
            String fileName = scanner.nextLine();

            File file = new File(fileName);

            try (Scanner fileScanner = new Scanner(file)) {
                while (fileScanner.hasNextLine()) {
                    System.out.println(fileScanner.nextLine());
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("Error: File does not exist or cannot be opened.");
        }
    }

    // 5. Square root using try-catch-finally
    public static void task5() {
        try {
            System.out.print("Enter an integer: ");
            int number = scanner.nextInt();

            if (number < 0) {
                throw new IllegalArgumentException("Invalid number");
            }

            System.out.println("Square root: " + Math.sqrt(number));

        } catch (InputMismatchException e) {
            System.out.println("Invalid number");
            scanner.nextLine();
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid number");
        } finally {
            System.out.println("Good bye");
        }
    }

    // 6. Three custom exceptions

    static class FirstException extends Exception {
        public FirstException(String message) {
            super(message);
        }
    }

    static class SecondException extends Exception {
        public SecondException(String message) {
            super(message);
        }
    }

    static class ThirdException extends Exception {
        public ThirdException(String message) {
            super(message);
        }
    }

    public static void throwExceptions(int choice)
            throws FirstException, SecondException, ThirdException {

        if (choice == 1) {
            throw new FirstException("First exception!");
        } else if (choice == 2) {
            throw new SecondException("Second exception!");
        } else {
            throw new ThirdException("Third exception!");
        }
    }

    public static void task6() {
        try {
            System.out.print("Enter 1, 2 or 3: ");
            int choice = scanner.nextInt();

            throwExceptions(choice);

        } catch (Exception e) {
            System.out.println("Caught exception: " + e.getMessage());
        }
    }

    // 7. Validate age
    public static void task7() {
        try {
            System.out.print("Enter your age: ");
            int age = scanner.nextInt();

            if (age < 0 || age > 120) {
                throw new IllegalArgumentException("Age must be between 0 and 120.");
            }

            System.out.println("Age: " + age);

        } catch (InputMismatchException e) {
            System.out.println("Error: Age must be an integer.");
            scanner.nextLine();
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 8. Validate email
    public static void task8() {
        scanner.nextLine();

        try {
            System.out.print("Enter email: ");
            String email = scanner.nextLine();

            String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

            if (!Pattern.matches(regex, email)) {
                throw new IllegalArgumentException("Invalid email address.");
            }

            System.out.println("Valid email address.");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 9. Quotient of two integers
    public static void task9() {
        try {
            System.out.print("Enter first integer: ");
            int a = scanner.nextInt();

            System.out.print("Enter second integer: ");
            int b = scanner.nextInt();

            if (b <= 0) {
                throw new ArithmeticException("Second number must be positive.");
            }

            System.out.println("Quotient: " + (a / b));

        } catch (InputMismatchException e) {
            System.out.println("Error: Enter integers only.");
            scanner.nextLine();
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 10. Count words in a file
    public static void task10() {
        scanner.nextLine();

        try {
            System.out.print("Enter file name: ");
            String fileName = scanner.nextLine();

            File file = new File(fileName);
            int count = 0;

            try (Scanner fileScanner = new Scanner(file)) {
                while (fileScanner.hasNext()) {
                    fileScanner.next();
                    count++;
                }
            }

            System.out.println("Number of words: " + count);

        } catch (FileNotFoundException e) {
            System.out.println("Error: File does not exist or cannot be opened.");
        }
    }

    // 11. String operations
    public static void task11() {
        scanner.nextLine();

        try {
            System.out.print("Enter a string: ");
            String str = scanner.nextLine();

            if (str == null || str.trim().isEmpty()) {
                throw new IllegalArgumentException("String cannot be empty.");
            }

            // Convert to uppercase
            String upper = str.toUpperCase();

            // Reverse string
            String reversed = new StringBuilder(str).reverse().toString();

            // Count vowels
            int vowels = 0;
            String lower = str.toLowerCase();

            for (int i = 0; i < lower.length(); i++) {
                char ch = lower.charAt(i);

                if ("aeiou".indexOf(ch) != -1) {
                    vowels++;
                }
            }

            System.out.println("Uppercase: " + upper);
            System.out.println("Reversed: " + reversed);
            System.out.println("Number of vowels: " + vowels);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: String operation failed.");
        }
    }

    public static void main(String[] args) {

        System.out.println("Choose task (1-11):");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1: task1(); break;
            case 2: task2(); break;
            case 3: task3(); break;
            case 4: task4(); break;
            case 5: task5(); break;
            case 6: task6(); break;
            case 7: task7(); break;
            case 8: task8(); break;
            case 9: task9(); break;
            case 10: task10(); break;
            case 11: task11(); break;
            default:
                System.out.println("Invalid task number.");
        }

        scanner.close();
    }
}
