package oops;
// Base class
class Person {
    String name;
    int age;

    // Constructor
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    String studentId;

    // Constructor
    Student(String name, int age, String studentId) {
        super(name, age);
        this.studentId = studentId;
    }

    void displayStudentInfo() {
        displayInfo();
        System.out.println("Student ID: " + studentId);
    }
}


class Marksheet extends Student {
    int[] marks;

    Marksheet(String name, int age, String studentId, int[] marks) {
        super(name, age, studentId);
        this.marks = marks;
    }

    void displayMarksheet() {
        displayStudentInfo();
        System.out.println("Marks:");

        int total = 0;
        for (int mark : marks) {
            System.out.print(mark + " ");
            total += mark;
        }
        System.out.println("\nTotal Marks: " + total);
        double percentage = (double) total / marks.length;
        System.out.printf("Percentage: %.2f%%\n", percentage);
    }
}


public class Parent{
    public static void main(String[] args) {
        // Sample data for the student
        String name = "Amzad khan";
        int age = 20;
        String studentId = "S12345";
        int[] marks = {85, 90, 78, 92, 88}; // Sample marks

        Marksheet marksheet = new Marksheet(name, age, studentId, marks);
        marksheet.displayMarksheet();
    }
}