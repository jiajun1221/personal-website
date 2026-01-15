//Task 2: File Handling
//Extend the program to save and load the student records to/from a file.

import java.io.*;
import java.util.*;

public class StudentFileHandler{

    public static void saveStudentsToFile(String fileName, List<Student> students){
        try(BufferWriter writer = new BufferedWriter(new FileWriter(fileName))){
            for(Student student : students){
                writer.write(student.getId() + "," + student.getName() + "," + student.getGrade());
                writer.newLine();
            }
            System.out.println("Students saved to file: " + fileName);
        } catch (IOException e) {
            System.out.println("Error saving students: " + e.getMessage());
        }
    }

    public static List<Student> loadStudentsFromFile(String fileName){
        List<Student> students = new ArrayList<>();
        try(BufferWriter writer = new BufferWriter(new FileWriter(fileName))){
            String line;
            while((line = reader.readLine()) != null){
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                double grade = Double.parseDouble(parts[2]);
                students.add(new Student(id, name, grade));
            }
            System.out.println("Students loaded from file.");
        } catch (IOException e) {
            System.out.println("Error loading students: " + e.getMessage());
        }
        return students;
    }

    public static void main (String[] args){
        List<Student> students = Arrays.asList(
            new Student(1, "Alice", 85.5),
            new Student(2, "Bob", 92.0)
        );

        saveStudentsToFile("students.txt", students);

         // Load from file
        List<Student> loadedStudents = loadStudentsFromFile("students.txt");
        for (Student student : loadedStudents) {
            System.out.println(student);
        }
    }
}
