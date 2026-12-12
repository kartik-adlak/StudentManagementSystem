package service;


import java.util.ArrayList;
import java.util.List;

import model.Student;

public class StudentService {

    // Student data store karne ke liye ArrayList
    private List<Student> students = new ArrayList<>();

    // Add Student
    public void addStudent(Student student) {

        for (Student s : students) {
            if (s.getId() == student.getId()) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        students.add(student);
        System.out.println("Student added successfully!");
    }

    // View All Students
    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        for (Student s : students) {
            System.out.println("--------------------");
            System.out.println(s);
        }
    }

    // Search Student
    public Student searchStudent(int id) {

        for (Student s : students) {

            if (s.getId() == id) {
                return s;
            }
        }

        return null;
    }

    // Update Student
    public boolean updateStudent(int id, String name,
                                 int age, String course,
                                 double marks, String phoneNumber) {

        Student student = searchStudent(id);

        if (student != null) {

            student.setName(name);
            student.setAge(age);
            student.setCourse(course);
            student.setMarks(marks);
            student.setPhoneNumber(phoneNumber);

            return true;
        }

        return false;
    }

    // Delete Student
    public boolean deleteStudent(int id) {

        Student student = searchStudent(id);

        if (student != null) {
            students.remove(student);
            return true;
        }

        return false;
    }
}

