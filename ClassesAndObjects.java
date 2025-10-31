// Q11 Program illustrating Classes and Objects.
public class ClassesAndObjects {
    public static void main(String[] args) {
        // Create objects of the Student class
        Student student1 = new Student("Aditya", 101);
        Student student2 = new Student("Himanshu", 102);
        
        // Display student information
        student1.display();
        student2.display();
    }
}

// Student class
class Student {
    String name;
    int rollNumber;
    
    // Constructor
    Student(String name, int rollNumber) {
        this.name = name;
        this.rollNumber = rollNumber;
    }
    
    // Method to display information
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println();
    }
}