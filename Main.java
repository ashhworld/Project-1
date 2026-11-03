import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static StudentManager studentManager = new StudentManager();
    
    public static void main(String[] args) {
        while (true) {
            displayMenu();
            int choice = getIntInput("Enter your choice: ");
            
            if (choice == 1) {
                addStudent();
            } else if (choice == 2) {
                viewStudent();
            } else if (choice == 3) {
                viewAllStudents();
            } else if (choice == 4) {
                updateStudent();
            } else if (choice == 5) {
                deleteStudent();
            } else if (choice == 6) {
                System.out.println("Exiting Student Management System. Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
            
            System.out.println("\nPress Enter to continue...");
            scanner.nextLine();
        }
    }
    
    static void displayMenu() {
        System.out.println("\n========================================");
        System.out.println("   STUDENT MANAGEMENT SYSTEM");
        System.out.println("========================================");
        System.out.println("1. Add Student");
        System.out.println("2. View Student by ID");
        System.out.println("3. View All Students");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
        System.out.println("========================================");
    }
    
    static void addStudent() {
        System.out.println("\n--- Add New Student ---");
        int id = getIntInput("Enter Student ID: ");
        if (id <= 0) {
            System.out.println("Error: ID must be a positive integer.");
            return;
        }
        
        String name = getValidNameInput("Enter Student Name: ");
        int age = getValidAgeInput("Enter Student Age: ");
        double gpa = getValidGpaInput("Enter Student GPA (0.0-10.0): ");
        String grade = calculateGrade(gpa);
        System.out.println("Calculated Grade: " + grade);
        
        Student student = new Student(id, name, age, grade, gpa);
        try {
            studentManager.addStudent(student);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    static void viewStudent() {
        System.out.println("\n--- View Student ---");
        int id = getIntInput("Enter Student ID: ");
        
        Student student = studentManager.getStudentById(id);
        
        if (student != null) {
            System.out.println("\nStudent Details:");
            System.out.println(student.toString());
        } else {
            System.out.println("Student not found.");
        }
    }
    
    static void viewAllStudents() {
        studentManager.displayAllStudents();
    }
    
    static void updateStudent() {
        System.out.println("\n--- Update Student ---");
        int id = getIntInput("Enter Student ID to update: ");
        if (id <= 0) {
            System.out.println("Error: ID must be a positive integer.");
            return;
        }
        
        Student student = studentManager.getStudentById(id);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        
        String name = getValidNameInput("Enter new Name: ");
        int age = getValidAgeInput("Enter new Age: ");
        double gpa = getValidGpaInput("Enter new GPA (0.0-10.0): ");
        String grade = calculateGrade(gpa);
        System.out.println("Calculated Grade: " + grade);
        
        try {
            studentManager.updateStudent(id, name, age, grade, gpa);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    static void deleteStudent() {
        System.out.println("\n--- Delete Student ---");
        int id = getIntInput("Enter Student ID to delete: ");
        if (id <= 0) {
            System.out.println("Error: ID must be a positive integer.");
            return;
        }
        
        try {
            studentManager.deleteStudent(id);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Error: ID should be an integer. Please try again.");
                scanner.nextLine();
            }
        }
    }
    
    static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = scanner.nextDouble();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Error: GPA should be a number. Please try again.");
                scanner.nextLine();
            }
        }
    }
    
    static String calculateGrade(double gpa) {
        double percentage = gpa * 10;
        if (percentage > 90) {
            return "A";
        } else if (percentage >= 75) {
            return "B";
        } else if (percentage >= 60) {
            return "C";
        } else if (percentage >= 40) {
            return "D";
        } else {
            return "F";
        }
    }
    
    static String getValidNameInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String name = scanner.nextLine();
            if (name == null || name.trim().isEmpty()) {
                System.out.println("Error: Name cannot be empty. Please try again.");
            } else if (!name.matches("[a-zA-Z ]+")) {
                System.out.println("Error: Name must contain only letters. Please try again.");
            } else {
                return name;
            }
        }
    }
    
    static int getValidAgeInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int age = scanner.nextInt();
                scanner.nextLine();
                if (age < 1 || age >= 150) {
                    System.out.println("Error: Age must be a positive integer less than 150. Please try again.");
                } else {
                    return age;
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Age should be an integer. Please try again.");
                scanner.nextLine();
            }
        }
    }
    
    static double getValidGpaInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double gpa = scanner.nextDouble();
                scanner.nextLine();
                if (gpa < 0.0 || gpa > 10.0) {
                    System.out.println("Error: GPA must be between 0.0 and 10.0. Please try again.");
                } else {
                    return gpa;
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: GPA should be a number. Please try again.");
                scanner.nextLine();
            }
        }
    }
}
