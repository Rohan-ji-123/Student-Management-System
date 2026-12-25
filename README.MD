# Student Management System (Java + MySQL)

A console-based Java project to manage students using OOP, JDBC and MySQL.

## Features
- Add a student
- View all students
- Update a student
- Delete a student

## Concepts used
- OOP: abstraction (Person), inheritance (Student extends Person), polymorphism (displayInfo), encapsulation (private fields + getters)
- Collections: ArrayList, HashMap
- Interface: StudentService
- JDBC with PreparedStatement
- DAO pattern (StudentDAO)
- Exception handling (try-catch)

## Technologies
Java, MySQL, JDBC (MySQL Connector/J), VS Code

## Project structure
- Person.java, Student.java : classes
- StudentService.java, StudentManager.java : interface and HashMap version
- DBConnection.java : database connection
- StudentDAO.java : all database operations
- Main.java : menu
- schema.sql : creates database and table
- lib/ : MySQL connector jar

## How to run
1. Run schema.sql in MySQL
2. Put the MySQL connector jar in the lib folder
3. Set your MySQL password in DBConnection.java
4. Compile and run:

```
javac -cp ".;lib/*" *.java
java -cp ".;lib/*" Main
```