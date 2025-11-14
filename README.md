# Student Management System

A simple Java console application for managing student records with CRUD operations.

## Features

- Add new students with roll number, name, department, and GPA
- View all students
- Search students by roll number
- Update student information
- Delete students
- Data persistence using file storage

## How to Run

1. Compile the Java files:
   ```bash
   javac src/app/Main.java src/model/Student.java
   ```

2. Run the application:
   ```bash
   java -cp src app.Main
   ```

## Project Structure

```
StudentManagement/
├── src/
│   ├── app/
│   │   └── Main.java
│   └── model/
│       └── Student.java
└── README.md
```

## Technologies Used

- Java
- File I/O for data persistence
- Object serialization