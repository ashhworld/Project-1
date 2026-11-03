import java.io.*;
import java.util.*;
 
public class StudentManager {
    private List<Student> students;
    private static final String FILE_NAME = "students.dat";
 
    public StudentManager() {
        students = new ArrayList<>();
        loadFromFile();
    }
 
    public void addStudent(Student student) {
        if (getStudentById(student.getId()) != null) {
            throw new IllegalArgumentException("Student with ID " + student.getId() + " already exists");
        }
        List<Student> backup = new ArrayList<>(students);
        students.add(student);
        if (!saveToFile()) {
            students = backup;
            throw new RuntimeException("Failed to save data. Changes rolled back.");
        }
        System.out.println("Student added successfully!");
    }
 
    public void updateStudent(int id, String name, int age, String grade, double gpa) {
        Student student = getStudentById(id);
        if (student == null) {
            throw new IllegalArgumentException("Student with ID " + id + " not found");
        }
        Student studentBackup = new Student(student.getId(), student.getName(), student.getAge(), student.getGrade(), student.getGpa());
        student.setName(name);
        student.setAge(age);
        student.setGrade(grade);
        student.setGpa(gpa);
        if (!saveToFile()) {
            student.setId(studentBackup.getId());
            student.setName(studentBackup.getName());
            student.setAge(studentBackup.getAge());
            student.setGrade(studentBackup.getGrade());
            student.setGpa(studentBackup.getGpa());
            throw new RuntimeException("Failed to save data. Changes rolled back.");
        }
        System.out.println("Student updated successfully!");
    }
 
    public void deleteStudent(int id) {
        Student student = getStudentById(id);
        if (student == null) {
            throw new IllegalArgumentException("Student with ID " + id + " not found");
        }
        List<Student> backup = new ArrayList<>(students);
        students.remove(student);
        if (!saveToFile()) {
            students = backup;
            throw new RuntimeException("Failed to save data. Changes rolled back.");
        }
        System.out.println("Student deleted successfully!");
    }
 
    public Student getStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }
 
    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }
 
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\n--- All Students ---");
        System.out.printf("%-5s %-20s %-5s %-8s %-5s\n", "ID", "Name", "Age", "Grade", "GPA");
        System.out.println("--------------------------------------------");
        for (Student student : students) {
            System.out.printf("%-5d %-20s %-5d %-8s %-5.2f\n",
                    student.getId(),
                    student.getName(),
                    student.getAge(),
                    student.getGrade(),
                    student.getGpa());
        }
    }
 
    @SuppressWarnings("unchecked")
    private void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            students = (List<Student>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading data: " + e.getMessage());
            students = new ArrayList<>();
        }
    }
 
    private boolean saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(students);
            return true;
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
            return false;
        }
    }
}