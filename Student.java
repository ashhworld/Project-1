import java.io.Serializable;

public class Student implements Serializable {
    private int id;
    private String name;
    private int age;
    private String grade;
    private double gpa;
    
    public Student() {
    }
    
    public Student(int id, String name, int age, String grade, double gpa) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.grade = grade;
        this.gpa = gpa;
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    public String getGrade() {
        return grade;
    }
    
    public void setGrade(String grade) {
        this.grade = grade;
    }
    
    public double getGpa() {
        return gpa;
    }
    
    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
    
    // public String toString() {
    //     return "ID: " + id + ", Name: " + name + ", Age: " + age + ", Grade: " + grade + ", GPA: " + gpa;
    // }

    public String toString() {
      return "Student{id=" + this.id + ", name='" + this.name + "', age=" + this.age + ", grade='" + this.grade + "', gpa=" + this.gpa + "}";
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         Student var2 = (Student)var1;
         return this.id == var2.id;
      } else {
         return false;
      }
   }

   public int hashCode() {
      return this.id;
   }
}
