//Task 1: Core Java and OOP
//Write a program to manage a Student record system. Each student will have:

//A name, ID, and grade.
//Methods to add and view students.

import java.io.*;
import java.util.*;

class Student(){
    private String name;
    private int id;
    private double grade;

    public Student(String name, int id, double grade){
        this.name = name;
        this.id = id;
        this.grade = grade;
    }

    public String name(){
        return name;
    }
    public int id(){
        return id;
    }
    public double grade(){
        return grade;
    }

    @Override //Override toString
    public String toString() { 
        return "ID: " + id + ", Name: " + name + ", Grade: " + grade;
    }

}

class StudentManager(){
    private List<Student> students = new ArrayList<>(); // Creates a resizable collection (list) to store multiple Student objects.

    public void addStudent(Student student){
        students.add(student);
    }

    public void displayStudents(Student student){
        System.out.println("Student List:")
        for (Student student: students){ // Creates and initializes a single instance of the StudentManager class to manage students.
            System.out.println(student)
        }
    }
}

public class StudentManagerApp(){
    public static void main(String[] arg){ 
        StudentManager manager = new StudentManager(); // get the object class with this
        manager.addStudent(new Student(1, "Alice", 85.5));
        manager.addStudent(new Student(2, "Bob", 92.0));

        manager.displayStudents();
    }
}

