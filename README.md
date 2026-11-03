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

### OOP Concepts
- **Encapsulation** - Private fields (`id`, `name`, `age`, `grade`, `gpa`) with public getter/setter methods in `Student.java`
- **Inheritance** - `Student implements Serializable` inherits serialization capability
- **Polymorphism** - Overridden methods: `toString()`, `equals()`, `hashCode()` from `Object` class
- **Abstraction** - `StudentManager` abstracts CRUD operations, `Main` abstracts user interface logic
- **Object Creation** - Using `new` keyword to instantiate `Student` and `StudentManager` objects

### Collections
- **ArrayList** - `List<Student> students = new ArrayList<>()` for dynamic student record storage
- **List Interface** - Used as reference type for implementation flexibility
- **Methods Used** - `add()`, `remove()`, for-each iteration, defensive copy in `getAllStudents()`

### File Handling
- **Serialization** - `ObjectOutputStream` writes objects to file, `ObjectInputStream` reads objects
- **Serializable Interface** - Implemented on `Student` class for object persistence
- **File Operations** - `saveToFile()` persists to `students.dat`, `loadFromFile()` loads on startup
- **Exception Handling** - `IOException` and `ClassNotFoundException` for file operations
- **Try-with-resources** - Automatic stream closure for resource management

### Additional Features
- **Input Validation** - ID (positive, unique), Name (letters only, not empty), Age (1-149), GPA (0.0-10.0)
- **Automatic Grade Calculation** - Based on GPA: >90=A, >=75=B, >=60=C, >=40=D, <40=F
- **Rollback Mechanism** - Data restored on save failure to prevent data loss
- **Exception Handling** - Try-catch blocks for `IllegalArgumentException` and `RuntimeException`
- **Console I/O** - `Scanner` for user input with validation loops
