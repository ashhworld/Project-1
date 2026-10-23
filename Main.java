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
        
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();
        
        int age = getIntInput("Enter Student Age: ");
        
        System.out.print("Enter Student Grade: ");
        String grade = scanner.nextLine();
        
        double gpa = getDoubleInput("Enter Student GPA: ");
        
        Student student = new Student(id, name, age, grade, gpa);
        studentManager.addStudent(student);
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
        
        Student student = studentManager.getStudentById(id);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        
        System.out.print("Enter new Name: ");
        String name = scanner.nextLine();
        
        int age = getIntInput("Enter new Age: ");
        
        System.out.print("Enter new Grade: ");
        String grade = scanner.nextLine();
        
        double gpa = getDoubleInput("Enter new GPA: ");
        
        studentManager.updateStudent(id, name, age, grade, gpa);
    }
    
    static void deleteStudent() {
        System.out.println("\n--- Delete Student ---");
        int id = getIntInput("Enter Student ID to delete: ");
        
        studentManager.deleteStudent(id);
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
}
