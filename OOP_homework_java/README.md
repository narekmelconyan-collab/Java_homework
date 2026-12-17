OOP Homework - Java

Package: system_desing

Files:
- Book.java, Library.java
- Student.java, Course.java
- Employee.java
- Main.java

Run from the project folder:

1. Compile:
   javac -d out src/system_desing/*.java

2. Run:
   java -cp out system_desing.Main

Notes:
- Task 1 creates five Book objects. One Book object is shared between the two
  libraries so each library contains three books.
- Task 2 prevents duplicate student IDs within each individual course and
  checks course capacity.
- Task 3 demonstrates constructor chaining with this().
