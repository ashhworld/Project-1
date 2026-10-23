# Student Management System (CLI-Based)

A console-based application to manage student records with features like add, update, delete, and view.

## Features

- Add new students
- View student by ID
- View all students
- Update student information
- Delete students
- Persistent storage using file handling (Serialization)

## Technologies Used

- Java 8
- OOP Concepts (Encapsulation, Inheritance via Serializable, Polymorphism)
- Collections (ArrayList)
- File Handling (Object Serialization)
- Exception Handling

## How to Compile and Run

### Compile all files:
```bash
javac *.java
```

### Run the application:
```bash
java Main
```

## Project Structure

- `Student.java` - Model class representing a student with properties (id, name, age, grade, gpa)
- `StudentManager.java` - Manager class handling CRUD operations and file persistence
- `Main.java` - Main class with CLI menu interface
- `students.dat` - File created automatically to store student data (after first run)

## Usage

1. Run the application using `java Main`
2. Choose an option from the menu (1-6)
3. Follow the prompts to perform operations
4. Data is automatically saved to `students.dat` file
5. Press Enter after each operation to continue

## Key Concepts Demonstrated

- **OOP**: Encapsulation (private fields, getters/setters), Serializable interface
- **Collections**: ArrayList for storing student records
- **File Handling**: ObjectOutputStream/ObjectInputStream for serialization
- **Exception Handling**: Try-catch blocks for error handling
- **Console I/O**: Scanner for user input
